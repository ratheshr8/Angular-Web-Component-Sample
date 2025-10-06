import 'zone.js';
import { importProvidersFrom, Injector } from '@angular/core';
import { BrowserModule, createApplication } from '@angular/platform-browser';
import { createCustomElement } from '@angular/elements';
import { NgGridElementComponent } from './ng-grid-element.component';

(async () => {
  const app = await createApplication({
    providers: [importProvidersFrom(BrowserModule)]
  });
  const injector: Injector = app.injector;
  const element = createCustomElement(NgGridElementComponent, { injector });
  if (!customElements.get('ng-grid-element')) {
    customElements.define('ng-grid-element', element);
  }
})();


