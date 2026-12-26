import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-description-text',
  templateUrl: './description-text.component.html',
  styleUrls: ['./description-text.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DescriptionTextComponent implements OnInit {
  @Input()
  classes: string;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(this.el.nativeElement, 'description-text');
  }
}