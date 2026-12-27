import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import moment from 'moment';
import Highcharts from 'highcharts';
import 'highcharts/modules/no-data-to-display';
import { TurnoversService } from '../../../services/turnovers.service';
import { BehaviorSubject, combineLatest, forkJoin } from 'rxjs';
import { ActivatedRoute, Router } from '@angular/router';
import { NULL_VALUE_PLACEHOLDER } from '../../../../environments/global/environment.formatting';
import { filter } from 'rxjs/operators';

const green = '#50B432';
const red = '#ED561B';
const gray = '#666666';

const chartHeight = 300;

const incomingsId = 'incomings';
const outgoingsId = 'outgoings';

@Component({
  selector: 'app-statistics-year',
  templateUrl: './statistics-year.component.html',
  styleUrls: ['./statistics-year.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsYearComponent implements OnInit {
  options = {
    inline: true,
    viewMode: 'years',
    format: 'YYYY',
    showTodayButton: true,
    useCurrent: true,
    icons: {
      today: 'fas fa-crosshairs',
    },
  };

  difference: number;

  rendererRect = null;
  rendererText = null;

  chart: Highcharts.Chart;
  chartOptions: Highcharts.Options = {
    chart: {
      type: 'pie',
      height: chartHeight,
    },
    accessibility: {
      enabled: false,
    },

    title: {
      text: 'Distribution of Incomings/Outgoing',
    },
    subtitle: {
      text: '(in percentage)',
    },
    colors: [green, red],
    plotOptions: {
      series: {
        dataLabels: {
          enabled: true,
          formatter() {
            const isIncoming = this.options.id === incomingsId;
            const incomingCssClass = isIncoming ? 'green' : 'red';
            const value = this.y;
            const formattedValue =
              value > 1000 ? Highcharts.numberFormat(value / 1000, 1) + 'K' : value;

            return (
              '' +
              '<span class="' +
              incomingCssClass +
              '">' +
              (isIncoming ? '+' : '-') +
              formattedValue +
              ' €' +
              '</span>'
            );
          },
          useHTML: true,
          style: {
            fontSize: '12px',
            fontWeight: '',
          },
        },
      },
      pie: {
        showInLegend: true,
        cursor: 'pointer',
        dataLabels: {
          enabled: true,
        },
        colors: [green, red],
        events: {
          click: (event) => {
            // @ts-ignore
            const url = event.point.options.url;
            const type = event.point.options.id === incomingsId ? 'incoming' : 'outgoing';
            // @ts-ignore
            const year = event.point.options.year;

            this.router.navigate([url], { queryParams: { category: 'year', type, year } });
          },
        },
      },
    },
    credits: {
      enabled: false,
    },
    tooltip: {
      headerFormat: '{point.percentage:,.2f} %',
      style: {
        fontSize: '11px',
        fontWeight: 'bold',
      },
      pointFormat: '',
      shared: true,
      useHTML: true,
    },
  };
  // Holds the selected date
  year$ = new BehaviorSubject<number | null>(null);
  // Holds the chart instance once it's created
  private chartInstance$ = new BehaviorSubject<Highcharts.Chart | null>(null);

  constructor(
    public router: Router,
    private route: ActivatedRoute,
    private turnoversService: TurnoversService,
  ) {
    Highcharts.setOptions({
      lang: {
        decimalPoint: '.',
        thousandsSep: ',',
      },
    });
  }

  ngOnInit(): void {
    document.getElementById('nav-item-statistics').classList.add('menu-open');

    if (!this.route.snapshot.queryParams.year) {
      this.router.navigate(['.'], {
        queryParamsHandling: 'merge',
        relativeTo: this.route,
        queryParams: { year: moment().year() },
      });
    }

    this.route.queryParams.subscribe((params) => {
      this.year$.next(params.year);
    });

    // Reactive chart update
    combineLatest([this.chartInstance$, this.year$])
      .pipe(filter(([chart, year]) => !!chart && !!year))
      .subscribe(([chart, year]) => {
        this.addOrReplaceUrlParams(year);
        this.initOrUpdateChartData(year);
      });
  }

  createChartInstance(chart: Highcharts.Chart) {
    this.chart = chart;
    this.chartInstance$.next(chart);

    // next lines are a hack to prevent wrong sizing of the chart ;)
    window.dispatchEvent(new Event('resize'));
    document.getElementById('cardBody').classList.remove('invisible');
  }

  onDateChange(newDate) {
    this.year$.next(newDate.date.year());
  }

  initOrUpdateChartData(year: number) {
    this.chart.showLoading();

    forkJoin([
      this.turnoversService.loadTurnoversYearSum(true, year),
      this.turnoversService.loadTurnoversYearSum(false, year),
    ]).subscribe((responseList) => {
      const hasYearTurnovers = responseList[0] !== null || responseList[1] !== null;
      let data = [];

      if (hasYearTurnovers) {
        data = [
          {
            id: incomingsId,
            name: 'Incomings',
            y: responseList[0],
            url: '/statistics/year/details',
            year: year,
          },
          {
            id: outgoingsId,
            name: 'Outgoings',
            y: -responseList[1],
            url: '/statistics/year/details',
            year: year,
          },
        ];
      }

      this.chart.hideLoading();

      this.chart.update(
        {
          series: [
            {
              type: 'pie',
              data,
            },
          ],
        },
        true,
        true,
      );

      this.loadDifference(year);
    });
  }

  initOrRepositionRendererText() {
    const cardWidth = document.getElementById('cardBody').clientWidth;
    const isMobileDevice = cardWidth <= 550;

    if ((isMobileDevice && this.rendererRect !== null) || this.rendererRect !== null) {
      this.rendererRect.destroy();
      this.rendererRect = null;
    }
    if ((isMobileDevice && this.rendererText !== null) || this.rendererText !== null) {
      this.rendererText.destroy();
      this.rendererText = null;
    }

    if (!isMobileDevice) {
      const isDifferencePositive = this.difference > 0;
      const x = cardWidth * 0.7;
      let text;

      if (this.difference !== undefined) {
        let formattedDifference;

        if (Math.abs(this.difference) > 1000) {
          formattedDifference = Highcharts.numberFormat(this.difference / 1000, 1) + 'K';
        } else {
          formattedDifference = Highcharts.numberFormat(this.difference, 2);
        }

        text = (isDifferencePositive ? '+' : '') + formattedDifference + ' €';
      } else {
        text = NULL_VALUE_PLACEHOLDER;
      }

      this.rendererText = this.chart.renderer.text(text, x, 25).css({
        fontSize: '18px',
        color: this.difference !== undefined ? (isDifferencePositive ? green : red) : gray,
        border: '1px',
      });

      const bbox = this.rendererText.add().getBBox();

      this.rendererRect = this.chart.renderer
        .rect(x - 5, bbox.y - 5, bbox.width + 10, bbox.height + 5, 5)
        .attr({
          stroke: 'gray',
          'stroke-width': 0.5,
        });

      this.rendererRect.add();
    }
  }

  private addOrReplaceUrlParams(year: any) {
    this.router.navigate(['.'], {
      queryParamsHandling: 'merge',
      relativeTo: this.route,
      queryParams: { year },
    });
  }

  private loadDifference(year: number) {
    forkJoin([
      this.turnoversService.loadTurnoversYearSum(true, year),
      this.turnoversService.loadTurnoversYearSum(false, year),
    ]).subscribe((responseList) => {
      const hasYearTurnovers = responseList[0] !== null || responseList[1] !== null;

      if (hasYearTurnovers) {
        this.difference = responseList[1] + responseList[0];
      } else {
        this.difference = undefined;
      }

      this.initOrRepositionRendererText();
    });
  }
}
