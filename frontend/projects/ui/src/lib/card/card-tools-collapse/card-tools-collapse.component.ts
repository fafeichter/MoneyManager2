import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-card-tools-collapse',
  templateUrl: './card-tools-collapse.component.html',
  styleUrls: ['./card-tools-collapse.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class CardToolsCollapseComponent implements OnInit {
  @Input()
  showIf: boolean;

  constructor() {}

  ngOnInit(): void {}
}