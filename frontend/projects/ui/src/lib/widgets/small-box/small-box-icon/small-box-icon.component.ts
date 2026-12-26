import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-small-box-icon',
  templateUrl: './small-box-icon.component.html',
  styleUrls: ['./small-box-icon.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class SmallBoxIconComponent implements OnInit {
  @Input()
  icon: string;

  constructor() {}

  ngOnInit(): void {}
}
