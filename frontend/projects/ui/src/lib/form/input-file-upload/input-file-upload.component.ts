import { ChangeDetectionStrategy, Component, Input, OnInit } from '@angular/core';
import { UntypedFormGroup } from '@angular/forms';

@Component({
  selector: 'lib-input-file-upload',
  templateUrl: './input-file-upload.component.html',
  styleUrls: ['./input-file-upload.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class InputFileUploadComponent implements OnInit {
  @Input()
  fieldName: string;

  @Input()
  hasError: boolean;

  fileUploadInitialized: boolean;

  @Input()
  formGroup: UntypedFormGroup;

  constructor() {}

  ngOnInit(): void {}

  /**
   * Verarbeitet die Auswahl einer Datei im Formular.
   *
   * @param event entsprechendes Event
   */
  onFileChanged(event): any {
    this.fileUploadInitialized = true;
  }
}