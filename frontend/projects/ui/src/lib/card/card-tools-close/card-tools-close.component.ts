import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-card-tools-close',
  templateUrl: './card-tools-close.component.html',
  styleUrls: ['./card-tools-close.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class CardToolsCloseComponent implements OnInit {
  @Input()
  showIf: boolean;

  constructor() {}

  ngOnInit(): void {}
}