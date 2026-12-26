import {
  ChangeDetectionStrategy,
  Component,
  ContentChildren,
  EventEmitter,
  Output,
  QueryList
} from '@angular/core';
import { TableComponent } from '../table/table-component';
import { TableHeaderTemplateDirective } from '../template/table-header-template.directive';

@Component({
  // tslint:disable-next-line:component-selector
  selector: '[libTableBody]',
  templateUrl: './table-body.component.html',
  styleUrls: ['./table-body.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class TableBodyComponent {
  @Output() rowClick: EventEmitter<MouseEvent> = new EventEmitter<MouseEvent>();

  @ContentChildren(TableHeaderTemplateDirective) templates: QueryList<TableHeaderTemplateDirective>;

  constructor(public table: TableComponent) {}
}
