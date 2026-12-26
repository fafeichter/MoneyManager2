import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-submit-button',
  templateUrl: './submit-button.component.html',
  styleUrls: ['./submit-button.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class SubmitButtonComponent implements OnInit {
  @Input()
  loading: boolean;

  @Input()
  disabled: boolean;

  @Input()
  type: string;

  @Input()
  classes: string;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(this.el.nativeElement, 'd-flex');
  }
}