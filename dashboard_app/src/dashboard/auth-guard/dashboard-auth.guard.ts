import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { catchError, map, of } from 'rxjs';
import { DashboardAuthService, VerifiedUser } from '../../services/dashboard-auth.service';

export const dashboardAuthGuard: CanActivateFn = (route) => {
  const http = inject(HttpClient);
  const router = inject(Router);
  const authService = inject(DashboardAuthService);

  const code = route.queryParamMap.get('code');

  // Block direct visits to /dashboard with no launch code
  if (!code) {
    return router.createUrlTree(['/unauthorized']);
  }

  return http
    .post<VerifiedUser>('http://localhost:8080/api/main-app/verify-code', { code })
    .pipe(
      map((user) => {
        authService.currentUser = user;
        return true; // Allow /dashboard to render
      }),
      catchError(() => {
        authService.currentUser = null;
        return of(router.createUrlTree(['/unauthorized']));
      })
    );
};