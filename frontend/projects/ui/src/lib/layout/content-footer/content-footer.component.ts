import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';

@Component({
  selector: 'lib-content-footer',
  templateUrl: './content-footer.component.html',
  styleUrls: ['./content-footer.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class ContentFooterComponent implements OnInit {
  constructor() {}

  ngOnInit(): void {}
}