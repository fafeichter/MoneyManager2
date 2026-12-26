import {
  AfterContentInit,
  ChangeDetectionStrategy,
  ChangeDetectorRef,
  Component,
  ContentChildren,
  EventEmitter,
  Input,
  NgZone,
  OnInit,
  Output,
  QueryList,
  TemplateRef,
} from '@angular/core';

import { Header } from '../table-header/table-header.component';
import { TableCellTemplateDirective } from '../template/table-cell-template.directive';
import { TableHeaderTemplateDirective } from '../template/table-header-template.directive';

@Component({
  selector: 'lib-table',
  templateUrl: './table.component.html',
  styleUrls: ['./table.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class TableComponent implements OnInit, AfterContentInit {
  @Output() rowClick: EventEmitter<MouseEvent> = new EventEmitter<MouseEvent>();

  @ContentChildren(TableHeaderTemplateDirective, { descendants: true })
  header: QueryList<TableHeaderTemplateDirective>;
  @ContentChildren(TableCellTemplateDirective, { descendants: true })
  cells: QueryList<TableCellTemplateDirective>;

  classes: any = [];
  @Input()
  isDataTable = false;

  @Input()
  hover = true;

  @Input()
  striped = false;

  @Input()
  id = 'table';

  constructor(
    public zone: NgZone,
    public cd: ChangeDetectorRef,
  ) {}

  private _headerTemplates: TemplateRef<any>[] = [];

  get headerTemplates(): TemplateRef<any>[] {
    return this._headerTemplates;
  }

  set headerTemplates(value: TemplateRef<any>[]) {
    this._headerTemplates = value;
  }

  private _dataTemplates: TemplateRef<any>[] = [];

  get dataTemplates(): TemplateRef<any>[] {
    return this._dataTemplates;
  }

  set dataTemplates(value: TemplateRef<any>[]) {
    this._dataTemplates = value;
  }

  _headers: Header[];

  @Input() get headers(): any[] {
    return this._headers;
  }

  set headers(cols: any[]) {
    this._headers = cols;
  }

  _data: any[] = [];

  @Input() get data(): any[] {
    return this._data;
  }

  set data(val: any[]) {
    this._data = val;
  }

  @Input() rowTrackBy = (index, item) => {
    return item;
  };

  ngOnInit(): void {
    this.classes = {
      table: true,
      'table-hover': this.hover,
      'table-striped': this.striped,
      dataTable: this.isDataTable,
    };
  }

  ngAfterContentInit() {
    this.header.forEach((item) => {
      this._headerTemplates.push(item.template);
    });

    this.cells.forEach((item) => {
      this._dataTemplates.push(item.template);
    });
  }
}