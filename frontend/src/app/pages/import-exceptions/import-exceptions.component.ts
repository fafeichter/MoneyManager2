import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { DateFormatting } from '../../../environments/global/environment.formatting';
import { ImportException } from '../../models/import-exception';
import { ImportExceptionService } from '../../services/import-exception.service';
import { Header } from '../../../../projects/ui/src/lib/table/table-header/table-header.component';

@Component({
  selector: 'app-import-exceptions',
  templateUrl: './import-exceptions.component.html',
  styleUrls: ['./import-exceptions.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class ImportExceptionsComponent implements OnInit {
  public importExceptions: ImportException[] = [];
  public dateFormatting = DateFormatting;

  headers: Header[];

  loading = false;

  constructor(
    private importExceptionService: ImportExceptionService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit() {
    this.loading = true;

    this.importExceptionService.loadAllImportExceptions().subscribe((result) => {
      this.importExceptions = result;

      this.loading = false;
      this.cdr.detectChanges();

      // @ts-ignore
      if (!this.initialized && !$.fn.DataTable.isDataTable('#table')) {
        this.initDataTable();
      }

      if (this.importExceptions.length === 0) {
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
