import { ChangeDetectionStrategy, Component, HostBinding, OnInit } from '@angular/core';

@Component({
  selector: 'lib-info-box-number',
  templateUrl: './info-box-number.component.html',
  styleUrls: ['./info-box-number.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class InfoBoxNumberComponent implements OnInit {
  @HostBinding('className')
  componentClass: string;

  constructor() {}

  ngOnInit(): void {
    this.componentClass = 'info-box-number';
  }
}