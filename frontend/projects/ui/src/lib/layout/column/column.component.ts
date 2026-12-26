import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-column',
  templateUrl: './column.component.html',
  styleUrls: ['./column.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class ColumnComponent implements OnInit {
  @Input()
  width = 12;

  @Input()
  device: string;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(
      this.el.nativeElement,
      'col-' + (this.device != null ? this.device + '-' : '') + this.width,
    );
  }
}