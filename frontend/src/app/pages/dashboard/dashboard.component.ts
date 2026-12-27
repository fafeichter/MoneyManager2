import {
  ChangeDetectionStrategy,
  ChangeDetectorRef,
  Component,
  OnInit,
  ViewChild,
} from '@angular/core';
import { StatisticsMonthChartComponent } from '../statistics/month/chart/statistics-month-chart.component';
import moment from 'moment';
import { TurnoversService } from '../../services/turnovers.service';
import { NULL_VALUE_PLACEHOLDER } from '../../../environments/global/environment.formatting';

@Component({
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DashboardComponent implements OnInit {
  @ViewChild(StatisticsMonthChartComponent, { static: false })
  statisticsMonthChartComponent: StatisticsMonthChartComponent;

  nullValuePlaceholder = NULL_VALUE_PLACEHOLDER;

  now: Date;
  startOfMonth: Date;
  endOfMonth: Date;
  currentDayPercent: number;
  outgoingsSumOfCurrentMonth: number;

  constructor(
    private turnoversService: TurnoversService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit(): void {
    this.initOrUpdateTimeData();
    this.initOrUpdateTimeData();
    this.cdr.detectChanges();

    const now = moment();
    this.turnoversService
      .loadTurnoversMonthSum(false, now.month() + 1, now.year())
      .subscribe((sum) => {
        this.outgoingsSumOfCurrentMonth = sum;
        this.cdr.detectChanges();
      });
  }

  onChartReady(): void {
    this.statisticsMonthChartComponent.initOrUpdateChartData(moment());
  }

  private initOrUpdateTimeData() {
    const now = moment();
    const startOfMonth = now.clone().startOf('month');
    const endOfMonth = now.clone().endOf('month');

    this.now = now.toDate();
    this.startOfMonth = startOfMonth.toDate();
    this.endOfMonth = endOfMonth.toDate();

    this.currentDayPercent = (now.date() / now.daysInMonth()) * 100;
  }
}
