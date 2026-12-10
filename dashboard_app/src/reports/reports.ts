import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  imports: [],
  selector: 'app-reports',
  styleUrl: './reports.css',
  templateUrl: './reports.html',
  standalone: true
})
export class Reports implements OnInit {
  private route = inject(ActivatedRoute);
  source = '';

  ngOnInit() {
    this.source = this.route.snapshot.queryParamMap.get('source') ?? 'direct';
  }
}