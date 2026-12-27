import { Injectable } from '@angular/core';
import { api } from '../../environments/global/environment.api';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Turnover } from '../models/turnover';

@Injectable({
  providedIn: 'root',
})
export class ImportTodoService {
  private appUrl = environment.appUrl;

  constructor(private http: HttpClient) {}

  /**
   * Liefert alle Umsätze vom aktuellen Monat.
   */
  loadAllTurnoversOfCurrentMonth() {
    const now = new Date();
    const urlParams = { year: String(now.getFullYear()), month: String(now.getMonth() + 1) };

    return this.http.get<Turnover[]>(this.appUrl + api.getAllTurnoversOfMonth, {
      params: urlParams,
    });
  }
}
