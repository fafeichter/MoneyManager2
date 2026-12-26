import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-card-tools-maximize',
  templateUrl: './card-tools-maximize.component.html',
  styleUrls: ['./card-tools-maximize.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class CardToolsMaximizeComponent implements OnInit {
  @Input()
  showIf: boolean;

  constructor() {}

  ngOnInit(): void {}
}