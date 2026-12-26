import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';

@Component({
  selector: 'lib-small-box-content',
  templateUrl: './small-box-content.component.html',
  styleUrls: ['./small-box-content.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class SmallBoxContentComponent implements OnInit {
  constructor() {}

  ngOnInit(): void {}
}
