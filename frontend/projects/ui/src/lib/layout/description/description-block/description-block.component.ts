import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-description-block',
  templateUrl: './description-block.component.html',
  styleUrls: ['./description-block.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DescriptionBlockComponent implements OnInit {
  @Input()
  classes: string;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(this.el.nativeElement, 'description-block');
  }
}