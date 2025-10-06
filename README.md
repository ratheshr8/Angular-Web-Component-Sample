ng-grid-element

A lightweight Angular Elements web component providing a data grid with sorting, paging, and row selection. Built as a single-file custom element that you can embed in plain HTML (including Java server-side rendered apps) and other Angular/SPA frameworks.

Features
- Sorting by clicking column headers
- Pagination with configurable page size
- Single or multi-row selection with events
- No external CSS framework required
- Distributed as a single JS bundle

Build

```bash
npm install
npm run start
npm run build:wc
```

After build you will get: dist/ng-grid-element/main.js

Usage in plain HTML / Java SSR (Spring, JSP, Thymeleaf)

```html
<script src="/static/main.js"></script>
<ng-grid-element id="myGrid"></ng-grid-element>
<script>
  const grid = document.getElementById('myGrid');
  grid.columns = [
    { field: 'id', header: 'ID' },
    { field: 'name', header: 'Name' },
    { field: 'age', header: 'Age' }
  ];
  grid.data = [
    { id: 1, name: 'Alice', age: 30 },
    { id: 2, name: 'Bob', age: 25 },
    { id: 3, name: 'Carol', age: 34 }
  ];
  grid.addEventListener('selectionChange', (e) => console.log(e.detail));
  grid.addEventListener('rowClick', (e) => console.log(e.detail));
;</script>
```

Usage in another Angular app

```html
<script src="/assets/vendor/ng-grid-element/main.js"></script>
<ng-grid-element #grid></ng-grid-element>
```

Then configure via ElementRef in the host component.

API
- columns: { field: string; header?: string }[]
- data: any[]
- selectable: boolean
- multiSelect: boolean
- Events: selectionChange(detail: any[]), rowClick(detail: any)


