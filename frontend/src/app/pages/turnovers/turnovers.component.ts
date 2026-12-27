import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { TurnoversService } from '../../services/turnovers.service';
import { Header } from '../../../../projects/ui/src/lib/table/table-header/table-header.component';
import { DescriptionFieldService } from '../../services/description-field.service';
import { forkJoin } from 'rxjs';
import { TurnoverExtended } from '../../models/turnover_extended';
import { ActivatedRoute, Router } from '@angular/router';
import { DateFormatting } from '../../../environments/global/environment.formatting';
import moment from 'moment';

@Component({
  selector: 'app-turnovers',
  templateUrl: './turnovers.component.html',
  styleUrls: ['./turnovers.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class TurnoversComponent implements OnInit {
  public dateFormatting = DateFormatting;
  public turnovers: TurnoverExtended[] = [];
  headers: Header[];

  date: moment.Moment;
  year: number;
  month: string;

  options = {
    inline: true,
    viewMode: 'months',
    format: 'YYYY-MM',
    showTodayButton: true,
    useCurrent: true,
    icons: {
      today: 'fas fa-crosshairs',
    },
  };

  initialized = false;
  loading = false;

  constructor(
    private router: Router,
    private route: ActivatedRoute,
    private turnoversService: TurnoversService,
    private descriptionFieldService: DescriptionFieldService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit() {
    this.loading = false;

    if (this.route.snapshot.queryParams.month && this.route.snapshot.queryParams.year) {
      this.route.queryParams.subscribe((params) => {
        this.date = moment(params.year + params.month, 'YYYYM');
      });
    } else {
      this.date = moment();
    }

    this.headers = [
      { classes: ['w-85'] },
      { classes: ['w-5', 'text-sm-center'] },
      { classes: ['w-10', 'text-sm-right'] },
    ];
  }

  initTurnoversOfMonth() {
    this.turnovers = [];
    this.loading = true;

    this.year = this.date.year();
    const month = this.date.month() + 1;
    this.month = this.date.format('MMMM');

    this.router.navigate(['.'], {
      relativeTo: this.route,
      queryParams: { month, year: this.year },
    });

    this.initTurnovers(this.year, month);
  }

  collapseDescription($event: MouseEvent) {
    // @ts-ignore
    $('.collapse.show').collapse('hide');

    const element = $($event.target);

    if (element.prop('tagName') !== 'A') {
      // @ts-ignore
      element.closest('tr').find('.collapse').collapse('toggle');
    }
  }

  asIsOrder(a, b) {
    return 1;
  }

  private initTurnovers(year?: number, month?: number) {
    forkJoin([
      year && month
        ? this.turnoversService.loadTurnoversOfMonth(year, month)
        : this.turnoversService.loadTurnoversOfMonth(),
      this.descriptionFieldService.loadAllDescriptionFields(),
    ]).subscribe((responseList) => {
      responseList[0].forEach((turnover) => {
        this.turnovers.push(
          new TurnoverExtended(
            turnover.id,
            turnover.description,
            turnover.date,
            turnover.amount,
            this.turnoversService.createDescriptionGroups(turnover, responseList[1]),
          ),
        );
      });

      this.loading = false;

      this.cdr.detectChanges();

      // @ts-ignore
      if (!this.initialized && !$.fn.DataTable.isDataTable('#table')) {
        this.initDataTable();
      }

      if (this.turnovers.length === 0) {
        // @ts-ignore
        $('#table').DataTable().clear().draw();
      }
    });
  }

  private initDataTable() {
    // @ts-ignore
    $('#table').DataTable({
      paging: false,
      searching: false,
      info: false,
      ordering: false,
    });
    this.initialized = true;
  }
}
