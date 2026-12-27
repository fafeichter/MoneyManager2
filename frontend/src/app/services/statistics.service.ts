import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { HttpClient, HttpParams } from '@angular/common/http';
import { api } from '../../environments/global/environment.api';
import { YearStatistic } from '../models/year-statistic';

@Injectable({
  providedIn: 'root',
})
export class StatisticsService {
  private appUrl = environment.appUrl;

  constructor(private http: HttpClient) {}

  loadYearStatistic(year: number = new Date().getFullYear()): Observable<YearStatistic> {
    const params = new HttpParams().set('year', String(year));

    return this.http.get<YearStatistic>(this.appUrl + api.getYearStatistic, { params });
  }
}
