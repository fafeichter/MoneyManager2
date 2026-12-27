import { AfterViewInit, ChangeDetectionStrategy, Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-main',
  templateUrl: './main.component.html',
  styleUrls: ['main.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class MainComponent implements OnInit, AfterViewInit {
  constructor() {}

  ngOnInit(): void {}

  /**
   * TODO
   */
  ngAfterViewInit() {
    document.querySelector('body').removeAttribute('class');
    document.querySelector('body').classList.add('sidebar-mini', 'layout-fixed');
  }
}
