import { Directive, TemplateRef } from '@angular/core';

@Directive({
  selector: '[header]',
  standalone: false,
})
export class TableHeaderTemplateDirective {
  constructor(public template: TemplateRef<any>) {}
}