import { Directive, TemplateRef } from '@angular/core';

@Directive({
  // tslint:disable-next-line:directive-selector
  selector: '[cell]',
  standalone: false
})
export class TableCellTemplateDirective {
  constructor(public template: TemplateRef<any>) {}
}
