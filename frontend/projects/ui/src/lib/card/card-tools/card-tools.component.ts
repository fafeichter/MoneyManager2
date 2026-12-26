import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  Input,
  OnInit,
  Renderer2,
} from '@angular/core';

@Component({
  selector: 'lib-card-tools',
  templateUrl: './card-tools.component.html',
  styleUrls: ['./card-tools.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class CardToolsComponent implements OnInit {
  @Input()
  showIf: boolean;

  constructor(
    private el: ElementRef,
    private r: Renderer2,
  ) {}

  ngOnInit(): void {
    this.r.addClass(this.el.nativeElement, 'card-tools');
  }
}