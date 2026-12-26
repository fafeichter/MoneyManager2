import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-card',
  templateUrl: './card.component.html',
  styleUrls: ['./card.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class CardComponent implements OnInit {
  @Input()
  loading: boolean;

  @Input()
  background: string;

  @Input()
  color: string;

  @Input()
  outline: boolean;

  constructor() {}

  ngOnInit(): void {}
}
