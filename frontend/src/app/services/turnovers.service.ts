import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Turnover } from '../models/turnover';
import { api } from '../../environments/global/environment.api';
import { TurnoverMonthSummary } from '../models/turnover_month_summary';
import { DescriptionField } from '../models/description-field';
import { DescriptionFieldService } from './description-field.service';

@Injectable({
  providedIn: 'root'
})
export class TurnoversService {
  private appUrl = environment.appUrl;

  constructor(
    private http: HttpClient,
    private descriptionFieldService: DescriptionFieldService
  ) {}

  /**
   * Liefert alle Umsätze eines Monats.
   */
  loadTurnoversOfMonth(
    year: number = new Date().getFullYear(),
    month: number = new Date().getMonth() + 1,
    type: string = ''
  ): Observable<Turnover[]> {
    const params = new HttpParams()
      .set('year', String(year))
      .set('month', String(month))
      .set('type', type);

    return this.http.get<Turnover[]>(this.appUrl + api.getAllTurnoversOfMonth, { params });
  }

  /**
   * Liefert alle Umsätze eines Jahres.
   */
  loadTurnoversOfYear(
    year: number = new Date().getFullYear(),
    type: string = '',
    order: string = ''
  ): Observable<Turnover[]> {
    const params = new HttpParams().set('year', String(year)).set('type', type).set('order', order);

    return this.http.get<Turnover[]>(this.appUrl + api.getAllTurnoversOfYear, { params });
  }

  /**
   * Liefert alle Umsätze.
   */
  loadAllTurnovers(type: string = '', order: string = ''): Observable<Turnover[]> {
    const params = new HttpParams().set('type', type).set('order', order);

    return this.http.get<Turnover[]>(this.appUrl + api.getAllTurnovers, { params });
  }

  createDescriptionGroups(turnover: Turnover, descriptionFields: DescriptionField[]) {
    const groups: Map<string, string[]> = new Map<string, string[]>();

    const regex = this.descriptionFieldService.createRegexForGroupingTurnoverDescription(
      turnover,
      descriptionFields
    );
    const descriptions = turnover.description.split(regex);

    if (descriptions.length === 1) {
      descriptionFields.forEach((descriptionField) => {
        if (descriptions[0].startsWith(descriptionField.value + ': ')) {
          descriptions[0] = descriptions[0].replace(descriptionField.value + ': ', '');
        }
      });
      groups.set(descriptions[0], null);
    } else {
      descriptions.forEach((description) => {
        let key: string;
        const value: string[] = [];

        descriptionFields.forEach((descriptionField) => {
          if (description.startsWith(descriptionField.value + ': ')) {
            if (key === undefined) {
              key = descriptionField.value;
            }
            const descriptionWithoutField = description.split(descriptionField.value + ': ')[1];
            value.push(descriptionWithoutField.replace(' IBAN', '').trim());
          }
        });

        if (value.length === 0) {
          value.push(description.replace(' IBAN', '').trim());
        }

        if (key === undefined) {
          key = '';
        }

        if (groups.get(key) === undefined) {
          // if (key !== 'Zahlungsempfänger' && key !== 'Empfänger') {
          // groups.set(key, groups.get(key).concat(value));
          // }
          // }  else {
          groups.set(key, value);
        }
      });
    }

    // if (groups.get('Zahlungsempfänger') !== undefined) {
    //   const tmp: Map<string, string[]> = new Map<string, string[]>();
    //
    //   tmp.set('Zahlungsempfänger', groups.get('Zahlungsempfänger'));
    //
    //   for (const [key, value] of groups) {
    //     if (key !== 'Zahlungsempfänger') {
    //       tmp.set(key, value);
    //     }
    //   }
    //
    //   groups = tmp;
    // }

    return groups;
  }

  loadTurnoversMonthSum(
    incoming: boolean = true,
    month: number = new Date().getMonth(),
    year: number = new Date().getFullYear()
  ): Observable<number> {
    const params = new HttpParams()
      .set('month', String(month))
      .set('year', String(year))
      .set('type', incoming ? 'incoming' : 'outgoing');

    return this.http.get<number>(this.appUrl + api.getTurnoverMonthSum, { params });
  }

  loadTurnoversYearSummary(
    year: number = new Date().getFullYear()
  ): Observable<TurnoverMonthSummary[]> {
    const params = new HttpParams().set('year', String(year));

    return this.http.get<TurnoverMonthSummary[]>(this.appUrl + api.getTurnoverYearSummary, {
      params
    });
  }

  loadTurnoversYearSum(
    incoming: boolean = true,
    year: number = new Date().getFullYear()
  ): Observable<number> {
    const params = new HttpParams()
      .set('year', String(year))
      .set('type', incoming ? 'incoming' : 'outgoing');

    return this.http.get<number>(this.appUrl + api.getTurnoverYearSum, { params });
  }

  loadTurnoversTotalSum(incoming: boolean = true): Observable<number> {
    const params = new HttpParams().set('type', incoming ? 'incoming' : 'outgoing');

    return this.http.get<number>(this.appUrl + api.getTurnoverTotalSum, { params });
  }

  loadAllYears(): Observable<number[]> {
    const params = new HttpParams().set('order', 'year_asc');

    return this.http.get<number[]>(this.appUrl + api.getAllYears, { params });
  }

  loadAllMonthsOfYear(year: number): Observable<number[]> {
    const params = new HttpParams().set('year', String(year)).set('order', 'month_asc');

    return this.http.get<number[]>(this.appUrl + api.getAllMonthsOfYear, { params });
  }

  loadDateOfLastImport(): Observable<Date> {
    return this.http.get<Date>(this.appUrl + api.getDateOfLastImport);
  }
}
