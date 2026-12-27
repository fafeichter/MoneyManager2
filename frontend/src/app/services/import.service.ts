import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { api } from '../../environments/global/environment.api';
import { ImportSummary } from '../models/import-summary';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ImportService {
  private appUrl = environment.appUrl;

  constructor(private http: HttpClient) {}

  /**
   * Importiert die Umsätze aus ELBA.
   *
   * @param csvData CSV-Daten als {@link string}
   */
  import(csvData: string | ArrayBuffer): Observable<ImportSummary> {
    const headers = new HttpHeaders({
      'Content-Type': 'text/csv',
    });

    return this.http.post<ImportSummary>(this.appUrl + api.postImport, csvData, { headers });
  }
}
