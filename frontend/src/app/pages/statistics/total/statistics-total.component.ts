import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit } from '@angular/core';
import moment from 'moment';
import * as Highcharts from 'highcharts';
import 'highcharts/modules/no-data-to-display';
import { TurnoversService } from '../../../services/turnovers.service';
import { forkJoin, of, switchMap } from 'rxjs';
import { Router } from '@angular/router';
import { NULL_VALUE_PLACEHOLDER } from '../../../../environments/global/environment.formatting';

const green = '#50B432';
const red = '#ED561B';
const gray = '#666666';

const chartHeight = 300;

const incomingsId = 'incomings';
const outgoingsId = 'outgoings';

@Component({
  selector: 'app-statistics-total',
  templateUrl: './statistics-total.component.html',
  styleUrls: ['./statistics-total.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsTotalComponent implements OnInit {
  from: string;
  to: string;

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

            this.router.navigate([url], { queryParams: { category: 'total', type } });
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
    series: [{}],
  };

  constructor(
    public router: Router,
    private turnoversService: TurnoversService,
    private cdr: ChangeDetectorRef,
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
  }

  createChartInstance(chart: Highcharts.Chart) {
    this.chart = chart;

    this.initOrUpdateChartData();

    // next lines are a hack to prevent wrong sizing of the chart ;)
    window.dispatchEvent(new Event('resize'));
    document.getElementById('cardBody').classList.remove('invisible');
  }

  initOrUpdateChartData() {
    this.chart.showLoading();

    forkJoin({
      incomings: this.turnoversService.loadTurnoversTotalSum(true),
      outgoings: this.turnoversService.loadTurnoversTotalSum(false),
      years: this.turnoversService.loadAllYears(),
    })
      .pipe(
        switchMap(({ incomings, outgoings, years }) => {
          // 1. Update UI and Chart immediately
          this.difference = outgoings + incomings;
          this.updateChartData(incomings, outgoings);
          this.cdr.detectChanges();
          this.initOrRepositionRendererText();

          // 2. Identify first/last years for the next call
          const firstYear = years[0];
          const lastYear = years[years.length - 1];

          return forkJoin({
            firstMonths: this.turnoversService.loadAllMonthsOfYear(firstYear),
            lastMonths: this.turnoversService.loadAllMonthsOfYear(lastYear),
            firstYear: of(firstYear),
            lastYear: of(lastYear),
          });
        }),
      )
      .subscribe(({ firstMonths, lastMonths, firstYear, lastYear }) => {
        // 3. Format the date range
        this.from = moment(`${firstMonths[0]}/${firstYear}`, 'M/YYYY').format('MMM YYYY');
        this.to = moment(`${lastMonths[lastMonths.length - 1]}/${lastYear}`, 'M/YYYY').format(
          'MMM YYYY',
        );
        this.cdr.detectChanges();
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

  private updateChartData(incomings: number, outgoings: number) {
    const data = [
      {
        id: incomingsId,
        name: 'Incomings',
        y: incomings,
        url: '/statistics/total/details',
      },
      {
        id: outgoingsId,
        name: 'Outgoings',
        y: -outgoings,
        url: '/statistics/total/details',
      },
    ];

    this.chart.hideLoading();

    this.chart.update({
      series: [
        {
          data,
        },
      ],
    });
  }
}
