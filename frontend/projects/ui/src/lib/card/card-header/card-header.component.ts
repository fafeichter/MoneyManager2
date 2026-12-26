import {
  ChangeDetectionStrategy,
  Component,
  EventEmitter,
  Input,
  OnInit,
  Output,
} from '@angular/core';

@Component({
  selector: 'lib-card-header',
  templateUrl: './card-header.component.html',
  styleUrls: ['./card-header.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class CardHeaderComponent implements OnInit {
  @Input()
  showClose = false;

  @Input()
  showCollapse = false;

  @Input()
  showMaximize = false;

  @Input()
  background: string;

  @Output() maximizeClick: EventEmitter<boolean> = new EventEmitter<boolean>();

  private isMaximized = false;

  constructor() {}

  ngOnInit(): void {}

  maximize() {
    this.isMaximized = !this.isMaximized;

    this.maximizeClick.emit(this.isMaximized);
  }
}