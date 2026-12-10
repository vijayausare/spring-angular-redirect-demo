import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { DashboardAuthService } from '../../services/dashboard-auth.service';

@Component({
  imports: [],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard implements OnInit {
  authService = inject(DashboardAuthService)
  private route = inject(ActivatedRoute);
  code: string | null = null;

  ngOnInit() {
    this.code = this.route.snapshot.queryParamMap.get('code');
  }
}
