import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { DescriptionField } from '../../models/description-field';
import { DescriptionFieldService } from '../../services/description-field.service';
import { DateFormatting } from '../../../environments/global/environment.formatting';
import { Header } from '../../../../projects/ui/src/lib/table/table-header/table-header.component';

@Component({
  selector: 'app-description-fields',
  templateUrl: './description-fields.component.html',
  styleUrls: ['./description-fields.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DescriptionFieldsComponent implements OnInit {
  descriptionFields: DescriptionField[] = [];
  dateFormatting = DateFormatting;

  headers: Header[];

  loading = false;

  constructor(
    private descriptionFieldService: DescriptionFieldService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit() {
    this.loading = true;

    this.descriptionFieldService.loadAllDescriptionFields().subscribe((result) => {
      this.descriptionFields = result;

      this.loading = false;

      this.cdr.detectChanges();

      // @ts-ignore
      if (!this.initialized && !$.fn.DataTable.isDataTable('#table')) {
        this.initDataTable();
      }

      if (this.descriptionFields.length === 0) {
        // @ts-ignore
        $('#table').DataTable().clear().draw();
      }
    });

    this.headers = [
      { classes: ['sorting_desc'] },
      { classes: ['sorting'] },
      { classes: ['sorting'] },
    ];
  }

  private initDataTable() {
    // @ts-ignore
    $('#table').DataTable({
      paging: false,
      searching: false,
      info: false,
    });
  }
}
