import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-small-box-number',
  templateUrl: './small-box-number.component.html',
  styleUrls: ['./small-box-number.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class SmallBoxNumberComponent implements OnInit {
  @Input()
  classes: string;

  constructor() {}

  ngOnInit(): void {}
}