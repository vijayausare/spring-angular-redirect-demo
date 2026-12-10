import { Component } from '@angular/core';

@Component({
  selector: 'app-unauthorized',
  standalone: true,
  template: `
    <h1>403 — Access Denied</h1>
    <p>You must launch this dashboard from Main App with a valid session.</p>
  `
})
export class Unauthorized {}