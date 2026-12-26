import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-description-percentage',
  templateUrl: './description-percentage.component.html',
  styleUrls: ['./description-percentage.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DescriptionPercentageComponent implements OnInit {
  @Input()
  classes: string;

  constructor() {}

  ngOnInit(): void {}
}