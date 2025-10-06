Host App

This is a simple Angular application that demonstrates using the `ng-grid-element` web component.

Run

```bash
cd host-app
npm install
npm start
```

The `index.html` includes:

```html
<script src="/assets/vendor/ng-grid-element/main.js"></script>
```

Replace the placeholder bundle by copying your built file from the component project:

```bash
# From project root after building the component project
mkdir -p host-app/src/assets/vendor/ng-grid-element
copy dist/ng-grid-element/main.js host-app/src/assets/vendor/ng-grid-element/main.js
```

Then reload the host app.


