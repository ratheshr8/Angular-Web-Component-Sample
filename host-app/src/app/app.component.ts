import { Component, ElementRef, ViewChild, CUSTOM_ELEMENTS_SCHEMA } from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <h1 style="font-family: system-ui, Arial, sans-serif;">ng-grid-element demo</h1>
    <ng-grid-element #grid></ng-grid-element>
  `,
  schemas: [CUSTOM_ELEMENTS_SCHEMA]
})
export class AppComponent {
  @ViewChild('grid', { static: true }) gridEl!: ElementRef<any>;

  ngAfterViewInit() {
    const grid = this.gridEl.nativeElement as HTMLElement & any;
    console.log('Grid element:', grid);
    console.log('Custom element defined:', customElements.get('ng-grid-element'));
    
    const configure = () => {
      console.log('Configuring grid...');
      grid.columns = [
        { field: 'id', header: 'ID' },
        { field: 'name', header: 'Name' },
        { field: 'age', header: 'Age' }
      ];
      grid.data = [
        { id: 1, name: 'Alice', age: 30 },
        { id: 2, name: 'Bob', age: 25 },
        { id: 3, name: 'Carol', age: 34 },
        { id: 4, name: 'David', age: 28 },
        { id: 5, name: 'Eva', age: 32 },
        { id: 6, name: 'Frank', age: 29 },
        { id: 7, name: 'Grace', age: 27 },
        { id: 8, name: 'Henry', age: 31 },
        { id: 9, name: 'Ivy', age: 26 },
        { id: 10, name: 'Jack', age: 33 },
        { id: 11, name: 'Kate', age: 24 },
        { id: 12, name: 'Liam', age: 35 },
        { id: 13, name: 'Mia', age: 23 },
        { id: 14, name: 'Noah', age: 36 },
        { id: 15, name: 'Olivia', age: 22 },
        { id: 16, name: 'Paul', age: 37 },
        { id: 17, name: 'Quinn', age: 21 },
        { id: 18, name: 'Ryan', age: 38 },
        { id: 19, name: 'Sophia', age: 20 },
        { id: 20, name: 'Tyler', age: 39 }
      ];
      console.log('Grid columns set:', grid.columns);
      console.log('Grid data set:', grid.data);
      grid.addEventListener('selectionChange', (e: any) => console.log('Selected:', e.detail));
      grid.addEventListener('rowClick', (e: any) => console.log('Clicked:', e.detail));
    };
    
    if (customElements.get('ng-grid-element')) {
      configure();
    } else {
      console.log('Waiting for ng-grid-element to be defined...');
      customElements.whenDefined('ng-grid-element').then(() => {
        console.log('ng-grid-element defined, configuring...');
        configure();
      });
    }
  }
}


