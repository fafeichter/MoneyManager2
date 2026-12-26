import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-description-header',
  templateUrl: './description-header.component.html',
  styleUrls: ['./description-header.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DescriptionHeaderComponent implements OnInit {
  @Input()
  classes: string;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(this.el.nativeElement, 'description-header');
  }
}