import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-badge',
  templateUrl: './badge.component.html',
  styleUrls: ['./badge.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class BadgeComponent implements OnInit {
  @Input()
  type: string;

  @Input()
  classes: string;

  @Input()
  background: string;

  @Input()
  border: string;

  constructor() {}

  ngOnInit(): void {}
}