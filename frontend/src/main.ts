import 'zone.js';
import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

fetch('/api/auth/aparencia').then(r => r.ok ? r.json() : Promise.reject()).then(d => { document.documentElement.dataset['theme'] = d.temaSistema === 'DARK' ? 'DARK' : 'LIGHT'; }).catch(() => { document.documentElement.dataset['theme'] = 'LIGHT'; }).then(() => bootstrapApplication(App, appConfig))
  .catch((err) => console.error(err));
