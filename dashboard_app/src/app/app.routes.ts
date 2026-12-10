import { Routes } from '@angular/router';
import { Reports } from '../reports/reports';
import { Dashboard } from '../dashboard/component/dashboard';
import { dashboardAuthGuard } from '../dashboard/auth-guard/dashboard-auth.guard';
import { Unauthorized } from '../unauthorized/unauthorized';

export const routes: Routes = [
  { path: 'reports', component: Reports },
 {
    path: 'dashboard',
    component: Dashboard,
    canActivate: [dashboardAuthGuard]
  },
  { path: 'unauthorized', component: Unauthorized },
  { path: '', redirectTo: 'unauthorized', pathMatch: 'full' },
  { path: '**', redirectTo: 'unauthorized' }
  
];