import { Directive, TemplateRef } from '@angular/core';

@Directive({
  selector: '[cell]',
  standalone: false,
})
export class TableCellTemplateDirective {
  constructor(public template: TemplateRef<any>) {}
}