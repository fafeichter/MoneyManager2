import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  EventEmitter,
  forwardRef,
  Inject,
  InjectionToken,
  Input,
  OnChanges,
  OnDestroy,
  OnInit,
  Optional,
  Output,
  SimpleChanges,
} from '@angular/core';
import {
  ControlValueAccessor,
  NG_VALIDATORS,
  NG_VALUE_ACCESSOR,
  UntypedFormControl,
} from '@angular/forms';
import 'pc-bootstrap4-datetimepicker';
import {
  ChangeEventObject,
  Datetimepicker,
  ErrorEventObject,
  HideEventObject,
  OptionsBase,
  SetOptions,
  UpdateEventObject,
} from 'pc-bootstrap4-datetimepicker';
import $ from 'jquery';
import { faCalendarAlt } from '@fortawesome/free-solid-svg-icons';

export const VALUE_ACCESSOR: any = {
  provide: NG_VALUE_ACCESSOR,
  useExisting: forwardRef(() => DateTimePickerComponent),
  multi: true,
};

export const VALIDATOR: any = {
  provide: NG_VALIDATORS,
  useExisting: forwardRef(() => DateTimePickerComponent),
  multi: true,
};

@Component({
  selector: 'lib-datetimepicker',
  templateUrl: './datetimepicker.component.html',
  styleUrls: ['./datetimepicker.component.scss'],
  providers: [VALUE_ACCESSOR, VALIDATOR],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class DateTimePickerComponent implements OnInit, OnChanges, OnDestroy, ControlValueAccessor {
  @Input() options: SetOptions;
  @Input() mode: 'input-group' | 'input' | 'inline';
  @Input() groupIcon = faCalendarAlt;
  @Input() readOnly = false;
  @Input() placeholder = '';

  @Output() dpChange: EventEmitter<ChangeEventObject> = new EventEmitter<ChangeEventObject>();
  @Output() dpError: EventEmitter<ErrorEventObject> = new EventEmitter<ErrorEventObject>();
  @Output() dpHide: EventEmitter<HideEventObject> = new EventEmitter<HideEventObject>();
  @Output() dpShow: EventEmitter<any> = new EventEmitter<any>();
  @Output() dpUpdate: EventEmitter<UpdateEventObject> = new EventEmitter<UpdateEventObject>();

  private parseError: boolean;

  private dpElement: any;
  private dpObject: Datetimepicker;

  private validModes: string[] = ['input-group', 'input', 'inline'];

  constructor(
    private el: ElementRef,
    @Optional()
    @Inject(new InjectionToken<OptionsBase>('Manually constructed OptionsBase'))
    private defaults: OptionsBase,
  ) {}

  ngOnInit() {
    if (this.validModes.indexOf(this.mode) === -1) {
      const modes = this.validModes.map((mode) => `"${mode}"`).join(', ');

      throw new Error(`${this.mode} is not valid mode, use one of following: ${modes}`);
    }

    this.initDatetimepicker();
  }

  ngOnChanges(changes: SimpleChanges) {
    if (this.dpObject && changes && changes.options) {
      this.dpObject.options(this.options);
    }
  }

  ngOnDestroy() {
    this.dpObject.destroy();
  }

  // this is the initial value set to the component
  writeValue(obj: any) {
    if (obj) {
      this.dpObject.date(obj);
    }
  }

  // registers 'fn' that will be fired when changes are made
  // this is how we emit the changes back to the form
  registerOnChange(fn: any) {
    this.propagateChange = fn;
  }

  // validates the form, returns null when valid else the validation object
  // in this case we're checking if the date parsing has passed or failed
  validate(c: UntypedFormControl) {
    return !this.parseError
      ? null
      : {
          dateParseError: {
            valid: false,
          },
        };
  }

  registerOnTouched(fn: any): void {}

  showWidget() {
    this.dpElement.data('DateTimePicker').show();
  }

  private onChange(date) {
    // update the form
    this.propagateChange(date);
  }

  // the method set in registerOnChange to emit changes back to the form
  private propagateChange = (_: any) => {};

  private initDatetimepicker() {
    for (const mode of this.validModes) {
      if (mode !== this.mode) {
        $(this.el.nativeElement.querySelector(`#datetimepicker-${mode}`)).remove();
      }
    }

    this.dpElement = $(this.el.nativeElement.querySelector(`#datetimepicker-${this.mode}`));

    const options = Object.assign({}, this.defaults, this.options);
    options.inline = this.mode === 'inline';

    this.dpElement.datetimepicker(options);
    this.dpObject = this.dpElement.data('DateTimePicker');

    this.bindEvents();
  }

  private bindEvents() {
    this.dpElement.on('dp.hide', (e: HideEventObject) => {
      this.dpHide.emit(e);
    });

    this.dpElement.on('dp.show', () => {
      this.dpShow.emit();
    });

    this.dpElement.on('dp.change', (e: ChangeEventObject) => {
      this.parseError = false;

      this.onChange(e.date || null);

      this.dpChange.emit(e);
    });

    this.dpElement.on('dp.error', (e: ErrorEventObject) => {
      this.parseError = true;
      this.onChange(null);
      this.dpError.emit(e);
    });

    this.dpElement.on('dp.update', (e: UpdateEventObject) => {
      //this.dpUpdate.emit(e);
    });
  }
}