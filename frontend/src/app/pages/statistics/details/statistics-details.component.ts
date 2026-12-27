import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import moment from 'moment';
import { ActivatedRoute, Router } from '@angular/router';
import * as Highcharts from 'highcharts';
import 'highcharts/modules/no-data-to-display';
import { TurnoversService } from '../../../services/turnovers.service';
import { DescriptionFieldService } from '../../../services/description-field.service';
import { forkJoin } from 'rxjs';
import { NULL_VALUE_PLACEHOLDER } from '../../../../environments/global/environment.formatting';

const green = '#50B432';
const red = '#ED561B';
const gray = '#666666';

@Component({
  selector: 'app-statistics-details',
  templateUrl: './statistics-details.component.html',
  styleUrls: ['./statistics-details.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsDetailsComponent implements OnInit {
  type: string;
  category: string;
  month: moment.Moment;
  year: number;

  chart: Highcharts.Chart;

  rendererRect = null;
  rendererText = null;

  difference: number;

  chartOptions: Highcharts.Options = {
    chart: {
      type: 'bar',
    },
    accessibility: {
      enabled: false,
    },

    subtitle: {
      text: '(sorted by their value in descending order)',
    },
    xAxis: {
      labels: {
        enabled: false,
      },
    },
    yAxis: {
      min: 0,
      title: {
        align: 'high',
      },
      labels: {
        overflow: 'justify',
      },
    },
    tooltip: {
      headerFormat: '{point.key}',
      pointFormat: '{point.y:,.2f} €',
      shared: true,
      useHTML: true,
    },
    plotOptions: {
      bar: {
        dataLabels: {
          enabled: true,
        },
        events: {
          click: (event) => {
            // @ts-ignore
            const url = event.point.options.url;
            // @ts-ignore
            const month = event.point.options.month;
            // @ts-ignore
            const year = event.point.options.year;

            this.router.navigate([url], { queryParams: { month, year } });
          },
        },
      },
      series: {
        cursor: 'pointer',
        dataLabels: {
          enabled: true,
          format: '{point.y:,.2f} €',
          style: {
            fontWeight: 'normal',
          },
        },
        turboThreshold: 0,
      },
    },
    series: [{}],
  };

  constructor(
    public router: Router,
    private route: ActivatedRoute,
    private turnoversService: TurnoversService,
    private descriptionFieldService: DescriptionFieldService,
  ) {
    Highcharts.setOptions({
      lang: {
        decimalPoint: '.',
        thousandsSep: ',',
      },
      credits: {
        enabled: false,
      },
    });
  }

  ngOnInit(): void {
    document.getElementById('nav-item-statistics').classList.add('menu-open');

    this.route.queryParams.subscribe((params) => {
      this.category = params.category;
      this.type = params.type;
      this.month = params.month !== undefined ? moment().month(params.month - 1) : undefined;
      this.year = params.year;
    });
  }

  createChartInstance(chart: Highcharts.Chart) {
    this.chart = chart;

    this.initOrUpdateChartData();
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

    if (!isMobileDevice && this.difference !== undefined) {
      const isDifferencePositive = this.difference > 0;
      const x = cardWidth * 0.7;
      const formattedDifference = Highcharts.numberFormat(this.difference, 2);
      const text =
        this.difference !== null
          ? (isDifferencePositive ? '+' : '') + formattedDifference + ' €'
          : NULL_VALUE_PLACEHOLDER;

      this.rendererText = this.chart.renderer.text(text, x, 25).css({
        fontSize: '18px',
        color: this.difference !== null ? (isDifferencePositive ? green : red) : gray,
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

  private initOrUpdateChartData() {
    const isIncoming = this.type === 'incoming';

    this.chart.update({
      title: {
        text: isIncoming ? 'Incomings' : 'Outgoings',
      },
      colors: [isIncoming ? green : red],
      yAxis: {
        title: {
          text: (isIncoming ? 'Incomings' : 'Outgoings') + ' in €',
        },
      },
    });

    this.chart.showLoading();

    forkJoin([
      this.category === 'month'
        ? this.turnoversService.loadTurnoversOfMonth(this.year, this.month.month() + 1, this.type)
        : this.category === 'year'
          ? this.turnoversService.loadTurnoversOfYear(
              this.year,
              this.type,
              this.type === 'incoming' ? 'amount_desc' : 'amount_asc',
            )
          : this.turnoversService.loadAllTurnovers(
              this.type,
              this.type === 'incoming' ? 'amount_desc' : 'amount_asc',
            ),
      this.descriptionFieldService.loadAllDescriptionFields(),
    ]).subscribe((responseList) => {
      const categories = [];
      const data = [];

      const turnovers = responseList[0];

      turnovers.forEach((turnover) => {
        let category = '';
        const descriptionGroups = this.turnoversService.createDescriptionGroups(
          turnover,
          responseList[1],
        );

        const keys = Array.from(descriptionGroups.keys());
        category +=
          '<strong>' +
          (keys[0] === ''
            ? descriptionGroups.get('').join(' ')
            : descriptionGroups.get(keys[0]) === null
              ? keys[0]
              : descriptionGroups.get(keys[0]).join(' ')) +
          '</strong>';

        keys.forEach((key, index) => {
          if (index !== 0) {
            category += '<br>';
            category += key + ': ' + descriptionGroups.get(key).join(' ');
          }
        });

        category += '<div class="bt-1 pt-2 mt-2"></div>';
        categories.push(category);

        const date = moment(turnover.date, 'YYYY-MM-DD');

        const series = {
          y: turnover.amount * (isIncoming ? 1 : -1),
          url: 'turnovers',
          year: date.format('YYYY'),
          month: date.format('M'),
        };

        data.push(series);
      });

      const calculatedHeight = turnovers.length * 35;
      this.chart.update({
        chart: {
          height: (calculatedHeight < 170 ? 170 : calculatedHeight) + 'px',
        },
        xAxis: {
          categories,
        },
      });

      this.chart.hideLoading();

      this.chart.update({
        series: [
          {
            showInLegend: false,
            type: 'bar',
            data,
          },
        ],
      });

      this.loadDifference();

      // next lines are a hack to prevent wrong sizing of the chart ;)
      window.dispatchEvent(new Event('resize'));
    });
  }

  private loadDifference() {
    let response;
    const incoming = this.type === 'incoming';

    if (this.category === 'month') {
      response = this.turnoversService.loadTurnoversMonthSum(
        incoming,
        this.month.month() + 1,
        this.year,
      );
    } else if (this.category === 'year') {
      response = this.turnoversService.loadTurnoversYearSum(incoming, this.year);
    } else {
      response = this.turnoversService.loadTurnoversTotalSum(incoming);
    }

    response.subscribe((rsp) => {
      this.difference = rsp;

      this.initOrRepositionRendererText();
    });
  }
}
