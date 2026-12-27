import { ChangeDetectionStrategy, Component, EventEmitter, OnInit, Output } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import moment from 'moment';

@Component({
  selector: 'app-statistics-month-picker',
  templateUrl: './statistics-month-picker.component.html',
  styleUrls: ['./statistics-month-picker.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class StatisticsMonthPickerComponent implements OnInit {
  date: moment.Moment;

  @Output()
  monthChanged: EventEmitter<moment.Moment> = new EventEmitter<moment.Moment>();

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

  constructor(
    public router: Router,
    private route: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    if (this.route.snapshot.queryParams.year) {
      this.route.queryParams.subscribe((params) => {
        this.date = moment(params.year, 'YYYY');
      });
    } else {
      this.date = moment();
    }

    //this.emitMonthChangedEvent();
  }

  emitMonthChangedEvent() {
    this.monthChanged.emit(this.date);
  }
}
