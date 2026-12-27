import {
  ChangeDetectionStrategy,
  ChangeDetectorRef,
  Component,
  EventEmitter,
  Input,
  OnInit,
  Output,
} from '@angular/core';
import { TurnoversService } from '../../../../services/turnovers.service';
import * as Highcharts from 'highcharts';
import { forkJoin } from 'rxjs';
import { Router } from '@angular/router';
import 'highcharts/modules/no-data-to-display';
import { NULL_VALUE_PLACEHOLDER } from '../../../../../environments/global/environment.formatting';
import { StatisticsService } from '../../../../services/statistics.service';
import { YearStatistic } from '../../../../models/year-statistic';
import { DecimalPipe } from '@angular/common';
import $ from 'jquery';
import { DateService } from '../../../../services/date.service';
import moment from 'moment';

const green = '#50B432';
const red = '#ED561B';
const gray = '#666666';
const black = '#000000';

const chartHeight = 520;

const incomingsId = 'incomings';
const outgoingsId = 'outgoings';

@Component({
  selector: 'app-statistics-month-chart',
  templateUrl: './statistics-month-chart.component.html',
  styleUrls: ['./statistics-month-chart.component.scss'],
  providers: [DecimalPipe],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsMonthChartComponent implements OnInit {
  @Input()
  showRendererText = true;

  @Input()
  showCredits = false;

  @Input()
  showFooter = true;

  @Output()
  chartReady = new EventEmitter<void>();

  date: moment.Moment;
  year: string;

  statistic: YearStatistic = null;

  avgOutgoingsPerMonthHoverText = null;
  avgIncomingsPerMonthHoverText = null;

  nullValuePlaceholder = NULL_VALUE_PLACEHOLDER;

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

  chart: Highcharts.Chart;

  rendererRect = null;
  rendererText = null;

  chartOptions: Highcharts.Options = {
    chart: {
      height: chartHeight,
      type: 'column',
    },
    accessibility: {
      enabled: false,
    },
    title: {
      text: 'Incomings/Outgoings',
    },
    subtitle: {
      text: '(grouped by months)',
    },
    credits: {
      text: '',
      href: '/import',
    },
    colors: [green, red],
    tooltip: {
      shared: true,
      formatter() {
        const showIncoming = this.points[0].series.options.id === incomingsId;
        const showOutgoing =
          this.points[0].series.options.id === outgoingsId ||
          (this.points[1] !== undefined && this.points[1].series.options.id === outgoingsId);
        const showBoth = showIncoming && showOutgoing;

        const incoming = this.points[0].y;
        const outgoing = this.points[showBoth ? 1 : 0].y;
        const hasMonthTurnovers = incoming !== 0 || outgoing !== 0;

        let tooltip = '<table style="font-size: 12px;white-space: pre">';

        if (showIncoming) {
          let text;

          if (hasMonthTurnovers) {
            text = '+' + Highcharts.numberFormat(Math.abs(incoming), 2) + ' €';
          } else {
            text = NULL_VALUE_PLACEHOLDER;
          }

          tooltip +=
            '<tr>' +
            '<td>' +
            this.points[0].series.name +
            ' </td>' +
            '<td class="green" style="text-align:right">' +
            text +
            '</td>' +
            '</tr>';
        }

        if (showOutgoing) {
          const labelCssClass = showBoth ? 'pb-2' : '';
          const valueCssClass = labelCssClass + ' red';
          let text;

          if (hasMonthTurnovers) {
            text = '-' + Highcharts.numberFormat(Math.abs(outgoing), 2) + ' €';
          } else {
            text = NULL_VALUE_PLACEHOLDER;
          }

          tooltip +=
            '<tr>' +
            '<td class="' +
            labelCssClass +
            '">' +
            this.points[showBoth ? 1 : 0].series.name +
            ' </td>' +
            '<td class="' +
            valueCssClass +
            '" style="text-align:right">' +
            text +
            '</td>' +
            '</tr>';
        }
        if (showBoth) {
          const difference = incoming - outgoing;
          const isDifferencePositive = difference >= 0;
          let text;

          if (hasMonthTurnovers) {
            text =
              (isDifferencePositive ? '+' : '-') +
              Highcharts.numberFormat(Math.abs(difference), 2) +
              ' €';
          } else {
            text = NULL_VALUE_PLACEHOLDER;
          }

          tooltip +=
            '<tr class="bt-1">' +
            '<td></td>' +
            '<td class="pt-2" style="text-align:right">' +
            '<b class="' +
            (hasMonthTurnovers ? (isDifferencePositive ? 'green' : 'red') : 'gray') +
            '">' +
            text +
            '</b>' +
            '</td>' +
            '</tr>';

          tooltip += '</table>';
        }

        return tooltip;
      },
      borderColor: black,
      useHTML: true,
      style: {
        fontSize: '12px',
        whiteSpace: 'pre',
      },
    },
    xAxis: {
      categories: [
        'Jan',
        'Feb',
        'Mar',
        'Apr',
        'May',
        'Jun',
        'Jul',
        'Aug',
        'Sep',
        'Oct',
        'Nov',
        'Dec',
      ],
      crosshair: true,
    },
    yAxis: {
      title: {
        text: 'Sales in €',
      },
      plotLines: [
        {
          value: 900,
          color: 'grey',
          dashStyle: 'Dot',
          width: 2,
        },
      ],
    },
    plotOptions: {
      column: {
        pointPadding: 0.2,
        borderWidth: 0,
        cursor: 'pointer',
        point: {
          events: {
            click: (event) => {
              // @ts-ignore
              const url = event.point.options.url;
              const type = event.point.series.options.id === incomingsId ? 'incoming' : 'outgoing';
              const month = event.point.x + 1;
              // @ts-ignore
              const year = event.point.options.year;

              this.router.navigate([url], {
                queryParams: { category: 'month', type, year, month },
              });
            },
          },
        },
      },
    },
  };

  constructor(
    public router: Router,
    private turnoversService: TurnoversService,
    private statisticsService: StatisticsService,
    private dateService: DateService,
    private decimalPipe: DecimalPipe,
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
    setTimeout(() => {
      // this is a hack :)
      document.getElementById('nav-item-statistics').classList.add('menu-open');
    }, 50);

    this.date = moment();
    this.year = this.date.format('YYYY');

    this.initOrUpdateFooter();
  }

  initOrUpdateChartData(date: moment.Moment) {
    this.date = date;
    this.year = this.date.format('YYYY');

    this.initOrUpdateFooter();

    this.chart.showLoading();

    const year = this.date.year();

    this.turnoversService.loadTurnoversYearSummary(year).subscribe((result) => {
      const months = [];
      const incomings = [];
      const outgoings = [];

      if (result.length) {
        this.initChartDataArray(incomings, outgoings);

        result.forEach((summary) => {
          months.push(summary.month);

          incomings[summary.month - 1] = {
            y: summary.incoming,
            url: '/statistics/month/details',
            year,
          };

          outgoings[summary.month - 1] = {
            y: -summary.outgoing,
            url: '/statistics/month/details',
            year,
          };
        });
      }

      this.chart.hideLoading();

      this.chart.update(
        {
          series: [
            {
              id: incomingsId,
              name: 'Incomings',
              data: incomings,
              type: 'column',
            },
            {
              id: outgoingsId,
              name: 'Outgoings',
              data: outgoings,
              type: 'column',
            },
          ],
        },
        true,
        true,
      );

      if (this.showRendererText) {
        this.loadDifference();
      }
    });
  }

  createChartInstance(chart: Highcharts.Chart) {
    this.chart = chart;

    // Notify parent that chart is ready
    this.chartReady.emit();

    if (this.showCredits) {
      this.turnoversService.loadDateOfLastImport().subscribe((dateOfLastImport) => {
        const prettyDate = this.dateService.prettyDate(new Date(dateOfLastImport));

        this.chart.credits.attr('enabled', 'true');
        this.chart.credits.attr('text', 'Last Import: ' + prettyDate);
      });
    }

    // next lines are a hack to prevent wrong sizing of the chart ;)
    window.dispatchEvent(new Event('resize'));
    document.getElementById('cardBody').classList.remove('invisible');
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

  updateAvgOutgoingsPerMonthHoverText() {
    let hoverText: string;

    if (this.statistic !== null) {
      hoverText =
        (this.statistic.avgOutgoingsPercentageDiffToMonthlyGoal >= 0 ? '+' : '') +
        (this.statistic.avgOutgoingsPercentageDiffToMonthlyGoal > 1000
          ? Highcharts.numberFormat(this.statistic.avgOutgoingsPercentageDiffToMonthlyGoal, 2)
          : this.statistic.avgOutgoingsPercentageDiffToMonthlyGoal) +
        ' % over ' +
        this.decimalPipe.transform(this.statistic.monthlyOutgoingsGoal) +
        '€';
    } else {
      hoverText = NULL_VALUE_PLACEHOLDER;
    }

    this.avgOutgoingsPerMonthHoverText = hoverText;

    $('#avgOutgoingsPerMonth')
      // @ts-ignore
      .tooltip('hide')
      .attr('data-original-title', this.avgOutgoingsPerMonthHoverText);
  }

  updateAvgIncomingsPerMonthHoverText() {
    let hoverText: string;

    if (this.statistic !== null) {
      hoverText =
        (this.statistic.avgProfitPerMonth >= 0 ? '+' : '') +
        (this.statistic.avgProfitPerMonth > 1000
          ? Highcharts.numberFormat(this.statistic.avgProfitPerMonth, 2)
          : this.statistic.avgProfitPerMonth) +
        ' € profit ';
    } else {
      hoverText = NULL_VALUE_PLACEHOLDER;
    }

    this.avgIncomingsPerMonthHoverText = hoverText;

    $('#avgIncomingsPerMonth')
      // @ts-ignore
      .tooltip('hide')
      .attr('data-original-title', this.avgIncomingsPerMonthHoverText);
  }

  private initOrUpdateFooter() {
    if (this.showFooter) {
      this.statisticsService.loadYearStatistic(Number(this.year)).subscribe((result) => {
        this.statistic = result;
        this.updateAvgOutgoingsPerMonthHoverText();
        this.updateAvgIncomingsPerMonthHoverText();
        this.cdr.detectChanges();
      });
    }
  }

  private loadDifference() {
    forkJoin([
      this.turnoversService.loadTurnoversYearSum(true, this.date.year()),
      this.turnoversService.loadTurnoversYearSum(false, this.date.year()),
    ]).subscribe((responseList) => {
      const hasYearTurnovers = responseList[0] !== null || responseList[1] !== null;

      if (hasYearTurnovers) {
        this.difference = responseList[1] + responseList[0];
      } else {
        this.difference = undefined;
      }

      if (this.showRendererText) {
        this.initOrRepositionRendererText();
      }
    });
  }

  private initChartDataArray(incomings: any[], outgoings: any[]) {
    Array.from(Array(12)).forEach(() => {
      incomings.push(0);
      outgoings.push(0);
    });
  }
}
