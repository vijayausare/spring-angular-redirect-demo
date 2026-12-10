import { Injectable } from '@angular/core';

export interface VerifiedUser {
  username: string;
  role: string;
}

@Injectable({ providedIn: 'root' })
export class DashboardAuthService {
  currentUser: VerifiedUser | null = null;
}