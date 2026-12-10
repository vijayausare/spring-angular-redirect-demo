import { TestBed } from '@angular/core/testing';
import { DashboardAuth } from './dashboard-auth';

describe('DashboardAuth', () => {
  let service: DashboardAuth;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DashboardAuth);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
