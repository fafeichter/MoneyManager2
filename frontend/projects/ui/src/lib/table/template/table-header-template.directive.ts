import { Directive, TemplateRef } from '@angular/core';

@Directive({
  // tslint:disable-next-line:directive-selector
  selector: '[header]',
  standalone: false
})
export class TableHeaderTemplateDirective {
  constructor(public template: TemplateRef<any>) {}
}
