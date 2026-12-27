import { AfterViewChecked, ChangeDetectionStrategy, Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './app.scss',
})
export class App implements AfterViewChecked {
  ngAfterViewChecked(): void {
    // @ts-ignore
    $('[data-toggle="tooltip"]').tooltip();
  }
}
