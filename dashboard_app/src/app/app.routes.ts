import { Routes } from '@angular/router';
import { Reports } from '../reports/reports';

export const routes: Routes = [
  { path: 'reports', component: Reports },
  { path: '', redirectTo: 'reports', pathMatch: 'full' }
];