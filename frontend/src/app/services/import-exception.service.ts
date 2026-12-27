import { Injectable } from '@angular/core';
import { api } from '../../environments/global/environment.api';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ImportException } from '../models/import-exception';

@Injectable({
  providedIn: 'root',
})
export class ImportExceptionService {
  private appUrl = environment.appUrl;

  constructor(private http: HttpClient) {}

  /**
   * Liefert alle Import-Ausnahmen.
   */
  loadAllImportExceptions(): Observable<ImportException[]> {
    return this.http.get<ImportException[]>(this.appUrl + api.getAllImportExceptions);
  }
}
