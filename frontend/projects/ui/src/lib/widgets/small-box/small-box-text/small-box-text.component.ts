import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'lib-small-box-text',
  templateUrl: './small-box-text.component.html',
  styleUrls: ['./small-box-text.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class SmallBoxTextComponent implements OnInit {
  @Input()
  text: string;

  constructor() {}

  ngOnInit(): void {}
}