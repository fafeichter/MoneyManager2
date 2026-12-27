import { AfterViewInit, ChangeDetectionStrategy, Component, ViewChild } from '@angular/core';
import { StatisticsMonthChartComponent } from '../chart/statistics-month-chart.component';
import { ActivatedRoute, Router } from '@angular/router';
import moment from 'moment';
import { combineLatest, ReplaySubject } from 'rxjs';
import { take } from 'rxjs/operators';

@Component({
  selector: 'app-statistics-month',
  templateUrl: './statistics-month.component.html',
  styleUrls: ['./statistics-month.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsMonthComponent implements AfterViewInit {
  @ViewChild(StatisticsMonthChartComponent, { static: false })
  statisticsMonthChartComponent: StatisticsMonthChartComponent;

  // These "remember" if the event happened
  private viewInit$ = new ReplaySubject<void>(1);
  private chartReady$ = new ReplaySubject<void>(1);

  // A single signal that says: "We are good to go!"
  private isReady$ = combineLatest([this.viewInit$, this.chartReady$]);

  constructor(
    private router: Router,
    private route: ActivatedRoute,
  ) {}

  ngAfterViewInit(): void {
    this.viewInit$.next();
  }

  onChartReady() {
    this.chartReady$.next();
  }

  yearChanged($event: any) {
    const year = $event.year();
    this.addOrReplaceUrlParams(year);

    // Wait for readiness, then update the chart
    this.isReady$.pipe(take(1)).subscribe(() => {
      this.statisticsMonthChartComponent.initOrUpdateChartData(moment().year(year));
    });
  }

  addOrReplaceUrlParams(year: number) {
    this.router.navigate(['.'], {
      queryParamsHandling: 'merge',
      relativeTo: this.route,
      queryParams: { year: year },
    });
  }

  initOrRepositionRendererText() {
    this.statisticsMonthChartComponent?.initOrRepositionRendererText();
  }
}
