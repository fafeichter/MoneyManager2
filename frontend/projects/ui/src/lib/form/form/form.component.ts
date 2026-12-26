import {
  ChangeDetectionStrategy,
  Component,
  EventEmitter,
  Input,
  OnInit,
  Output,
} from '@angular/core';
import { UntypedFormGroup } from '@angular/forms';
import { Data } from '@angular/router';

@Component({
  selector: 'lib-form',
  templateUrl: './form.component.html',
  styleUrls: ['./form.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class FormComponent implements OnInit {
  @Input()
  formGroup: UntypedFormGroup;

  @Input()
  classes: string;

  @Output()
  submitEvent = new EventEmitter<Data>();

  constructor() {}

  ngOnInit(): void {}
}