import { Component, Input, Output, EventEmitter, signal, WritableSignal, computed, OnInit, OnChanges, SimpleChanges, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';

export type GridColumn = { field: string; header?: string };

@Component({
  selector: 'ng-grid-element',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div style="font-family: system-ui, Arial, sans-serif; font-size: 14px;">
      <div>Debug: columns={{ columns.length }}, data={{ data.length }}, pagedRows={{ pagedRows().length }}</div>
      
      <!-- Sample Controls Section -->
      <div style="background:#f8f9fa; padding:12px; border-radius:6px; margin-bottom:12px; border:1px solid #e9ecef;">
        <h4 style="margin:0 0 8px 0; color:#495057;">Sample Controls</h4>
        <div style="display:flex; gap:8px; align-items:center; flex-wrap:wrap;">
          <input 
            type="text" 
            placeholder="Search..." 
            [value]="searchText()" 
            (input)="onSearchChange($event)"
            style="padding:6px 8px; border:1px solid #ced4da; border-radius:4px; font-size:14px;"
          />
          <button 
            (click)="onAddRow()" 
            style="padding:6px 12px; background:#007bff; color:white; border:none; border-radius:4px; cursor:pointer; font-size:14px;"
          >
            Add Row
          </button>
          <button 
            (click)="onClearSelection()" 
            style="padding:6px 12px; background:#6c757d; color:white; border:none; border-radius:4px; cursor:pointer; font-size:14px;"
          >
            Clear Selection
          </button>
          <button 
            (click)="onExportData()" 
            style="padding:6px 12px; background:#28a745; color:white; border:none; border-radius:4px; cursor:pointer; font-size:14px;"
          >
            Export CSV
          </button>
        </div>
        <div style="margin-top:8px; font-size:12px; color:#6c757d;">
          Selected: {{ selectedRows().size }} rows | Total: {{ data.length }} rows
        </div>
      </div>

      <div style="display:flex; gap:8px; align-items:center; margin-bottom:8px;">
        <label>Rows per page:
          <select [value]="pageSize()" (change)="onPageSizeChange($event)">
            <option *ngFor="let size of pageSizeOptions" [value]="size">{{ size }}</option>
          </select>
        </label>
        <span style="margin-left:auto">Page {{ pageIndex() + 1 }} / {{ totalPages() }}</span>
        <button (click)="prevPage()" [disabled]="pageIndex() === 0">Prev</button>
        <button (click)="nextPage()" [disabled]="pageIndex() + 1 >= totalPages()">Next</button>
      </div>

      <div style="overflow:auto; border:1px solid #e0e0e0; border-radius:6px;">
        <table style="width:100%; border-collapse:collapse;">
          <thead style="background:#fafafa;">
            <tr>
              <th *ngIf="selectable" style="text-align:left; padding:8px; width:36px;">
                <input type="checkbox" *ngIf="multiSelect" [checked]="allCurrentPageSelected()" (change)="toggleSelectAll($event)" />
              </th>
              <th *ngFor="let col of columns" (click)="toggleSort(col.field)" style="text-align:left; padding:8px; border-bottom:1px solid #eee; cursor:pointer; user-select:none;">
                {{ col.header || col.field }}
                <span *ngIf="sortField() === col.field">{{ sortDir() === 'asc' ? '▲' : '▼' }}</span>
              </th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let row of pagedRows()" (click)="onRowClick(row)" style="border-bottom:1px solid #f0f0f0;">
              <td *ngIf="selectable" style="padding:6px 8px;">
                <input type="checkbox" [checked]="isSelected(row)" (click)="$event.stopPropagation()" (change)="toggleRow(row, $event)" />
              </td>
              <td *ngFor="let col of columns" style="padding:6px 8px;">{{ row[col.field] }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `
})
export class NgGridElementComponent implements OnInit, OnChanges {
  @Input() columns: GridColumn[] = [];
  @Input() data: any[] = [];
  @Input() selectable: boolean = true;
  @Input() multiSelect: boolean = true;

  constructor(private cdr: ChangeDetectorRef) {}

  @Output() selectionChange = new EventEmitter<any[]>();
  @Output() rowClick = new EventEmitter<any>();

  readonly pageSizeOptions = [5, 10, 20, 50];

  readonly rows: WritableSignal<any[]> = signal([]);
  readonly pageIndex: WritableSignal<number> = signal(0);
  readonly pageSize: WritableSignal<number> = signal(10);
  readonly sortField: WritableSignal<string | null> = signal(null);
  readonly sortDir: WritableSignal<'asc' | 'desc'> = signal('asc');
  readonly selectedRows: WritableSignal<Set<any>> = signal(new Set<any>());
  readonly searchText: WritableSignal<string> = signal('');

  ngOnInit() {
    console.log('ngOnInit called');
    this.updateRows();
  }

  ngOnChanges(changes: SimpleChanges) {
    console.log('ngOnChanges called with:', changes);
    if (changes['data']) {
      this.updateRows();
    }
    if (changes['columns']) {
      console.log('Columns changed to:', this.columns);
      this.cdr.detectChanges();
    }
  }

  private updateRows() {
    console.log('updateRows called with data:', this.data);
    this.rows.set(Array.isArray(this.data) ? this.data : []);
    this.pageIndex.set(0);
    console.log('rows signal updated to:', this.rows());
    this.cdr.detectChanges();
  }

  readonly sortedRows = computed(() => {
    const data = this.rows();
    const field = this.sortField();
    const dir = this.sortDir();
    if (!field) return data;
    const copy = [...data];
    copy.sort((a, b) => {
      const av = a?.[field];
      const bv = b?.[field];
      if (av == null && bv == null) return 0;
      if (av == null) return dir === 'asc' ? -1 : 1;
      if (bv == null) return dir === 'asc' ? 1 : -1;
      if (av < bv) return dir === 'asc' ? -1 : 1;
      if (av > bv) return dir === 'asc' ? 1 : -1;
      return 0;
    });
    return copy;
  });

  readonly totalPages = computed(() => {
    const total = this.sortedRows().length;
    const size = this.pageSize();
    return Math.max(1, Math.ceil(total / size));
  });

  readonly pagedRows = computed(() => {
    const start = this.pageIndex() * this.pageSize();
    const end = start + this.pageSize();
    const result = this.sortedRows().slice(start, end);
    console.log('pagedRows computed:', result);
    return result;
  });

  onPageSizeChange(event: Event) {
    const value = Number((event.target as HTMLSelectElement).value);
    this.pageSize.set(value);
    this.pageIndex.set(0);
  }

  prevPage() {
    if (this.pageIndex() > 0) this.pageIndex.set(this.pageIndex() - 1);
  }

  nextPage() {
    if (this.pageIndex() + 1 < this.totalPages()) this.pageIndex.set(this.pageIndex() + 1);
  }

  toggleSort(field: string) {
    if (this.sortField() === field) {
      this.sortDir.set(this.sortDir() === 'asc' ? 'desc' : 'asc');
    } else {
      this.sortField.set(field);
      this.sortDir.set('asc');
    }
    this.pageIndex.set(0);
  }

  isSelected(row: any): boolean {
    return this.selectedRows().has(row);
  }

  toggleRow(row: any, event: Event) {
    const checked = (event.target as HTMLInputElement).checked;
    const set = new Set(this.selectedRows());
    if (this.multiSelect) {
      if (checked) set.add(row); else set.delete(row);
    } else {
      set.clear();
      if (checked) set.add(row);
    }
    this.selectedRows.set(set);
    this.selectionChange.emit(Array.from(set));
  }

  toggleSelectAll(event: Event) {
    const checked = (event.target as HTMLInputElement).checked;
    const page = this.pagedRows();
    const set = new Set(this.selectedRows());
    for (const row of page) {
      if (checked) set.add(row); else set.delete(row);
    }
    this.selectedRows.set(set);
    this.selectionChange.emit(Array.from(set));
  }

  allCurrentPageSelected(): boolean {
    const page = this.pagedRows();
    if (page.length === 0) return false;
    for (const row of page) if (!this.selectedRows().has(row)) return false;
    return true;
  }

  onRowClick(row: any) {
    this.rowClick.emit(row);
  }

  onSearchChange(event: Event) {
    const value = (event.target as HTMLInputElement).value;
    this.searchText.set(value);
    console.log('Search text changed to:', value);
  }

  onAddRow() {
    const newId = Math.max(...this.data.map((row: any) => row.id || 0)) + 1;
    const newRow = {
      id: newId,
      name: `New User ${newId}`,
      age: Math.floor(Math.random() * 40) + 20
    };
    this.data = [...this.data, newRow];
    this.updateRows();
    this.cdr.detectChanges();
    console.log('Added new row:', newRow);
  }

  onClearSelection() {
    this.selectedRows.set(new Set());
    this.selectionChange.emit([]);
    console.log('Selection cleared');
  }

  onExportData() {
    const csvContent = this.generateCSV();
    const blob = new Blob([csvContent], { type: 'text/csv' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'grid-data.csv';
    a.click();
    window.URL.revokeObjectURL(url);
    console.log('Data exported to CSV');
  }

  private generateCSV(): string {
    if (this.data.length === 0) return '';
    
    const headers = this.columns.map(col => col.header || col.field);
    const csvRows = [headers.join(',')];
    
    this.data.forEach(row => {
      const values = this.columns.map(col => {
        const value = row[col.field];
        return typeof value === 'string' ? `"${value}"` : value;
      });
      csvRows.push(values.join(','));
    });
    
    return csvRows.join('\n');
  }
}


