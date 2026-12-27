import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { api } from '../../environments/global/environment.api';
import { DescriptionField } from '../models/description-field';
import { Turnover } from '../models/turnover';

@Injectable({
  providedIn: 'root',
})
export class DescriptionFieldService {
  private appUrl = environment.appUrl;

  constructor(private http: HttpClient) {}

  /**
   * Liefert alle Beschreibung-Felder.
   */
  loadAllDescriptionFields(): Observable<DescriptionField[]> {
    return this.http.get<DescriptionField[]>(this.appUrl + api.getAllDescriptionFields);
  }

  createRegexForGroupingTurnoverDescription(
    turnover: Turnover,
    descriptionFields: DescriptionField[],
  ): RegExp {
    const descriptionFieldsWithoutObsolete = this.removeOverriddenDescriptionFields(
      turnover,
      descriptionFields,
    );

    let regex = '(?=';
    descriptionFieldsWithoutObsolete.forEach((descriptionField) => {
      regex += descriptionField.value + '|';
    });

    regex = regex.substring(0, regex.length - 1) + ')';

    return new RegExp(regex);
  }

  private removeOverriddenDescriptionFields(
    turnover: Turnover,
    descriptionFields: DescriptionField[],
  ): DescriptionField[] {
    let descriptionFieldsAdapted = [...descriptionFields];

    descriptionFields.forEach((descriptionField) => {
      if (descriptionField.overrides && turnover.description.includes(descriptionField.value)) {
        descriptionFieldsAdapted = descriptionFieldsAdapted.filter((descriptionFieldTmp) => {
          return descriptionFieldTmp.id !== descriptionField.overrides;
        });
      }
    });

    return descriptionFieldsAdapted;
  }
}
