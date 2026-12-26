import { ChangeDetectionStrategy, Component, HostBinding, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-info-box-icon',
  templateUrl: './info-box-icon.component.html',
  styleUrls: ['./info-box-icon.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class InfoBoxIconComponent implements OnInit {
  @HostBinding('className')
  componentClass: string;

  @Input()
  icon: string;

  @Input()
  background: string;

  constructor() {}

  ngOnInit(): void {
    this.componentClass = 'info-box-icon' + ' bg-' + this.background;
  }
}
