import { ChangeDetectionStrategy, Component, HostBinding, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-info-box-text',
  templateUrl: './info-box-text.component.html',
  styleUrls: ['./info-box-text.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class InfoBoxTextComponent implements OnInit {
  @HostBinding('className')
  componentClass: string;

  @Input()
  text: string;

  constructor() {}

  ngOnInit(): void {
    this.componentClass = 'info-box-text';
  }
}
