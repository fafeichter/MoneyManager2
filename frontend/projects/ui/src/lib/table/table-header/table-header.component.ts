import { ChangeDetectionStrategy, Component } from '@angular/core';
import { TableComponent } from '../table/table-component';

@Component({
  selector: '[libTableHeader]',
  templateUrl: './table-header.component.html',
  styleUrls: ['./table-header.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class TableHeaderComponent {
  constructor(public table: TableComponent) {}
}

export interface Header {
  classes: string[];
}