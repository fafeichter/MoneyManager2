import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';

@Component({
  selector: 'lib-info-box-content',
  templateUrl: './info-box-content.component.html',
  styleUrls: ['./info-box-content.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class InfoBoxContentComponent implements OnInit {
  constructor() {}

  ngOnInit(): void {}
}