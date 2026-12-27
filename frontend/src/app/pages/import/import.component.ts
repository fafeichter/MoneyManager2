import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup } from '@angular/forms';
import { ImportService } from '../../services/import.service';
import { ImportSummary } from '../../models/import-summary';
import FileUtils from '../../utils/file.utils';
import BsCustomFileInput from '../../libraries/bs-custom-file-input.library';

@Component({
  selector: 'app-import',
  templateUrl: './import.component.html',
  styleUrls: ['./import.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class ImportComponent implements OnInit {
  formGroup: UntypedFormGroup;
  loading = false;
  fileUploadInitialized: boolean;

  importSummary: ImportSummary;

  private selectedFile: File;

  constructor(
    private formBuilder: UntypedFormBuilder,
    private importService: ImportService,
  ) {}

  // convenience getter for easy access to form fields
  get form() {
    return this.formGroup.controls;
  }

  ngOnInit(): void {
    this.formGroup = this.formBuilder.group({
      csv: [''],
    });

    this.fileUploadInitialized = false;

    BsCustomFileInput.init();
  }

  /**
   * Verarbeitet die Auswahl einer Datei im Formular.
   *
   * @param event entsprechendes Event
   */
  onFileChanged(event): any {
    this.selectedFile = event.target.files[0];

    if (this.selectedFile) {
      this.fileUploadInitialized = true;

      if (!FileUtils.isFileOfType(this.selectedFile, '.csv')) {
        this.form.csv.setErrors({ type: true });
      }

      if (this.selectedFile.size === 0) {
        this.form.csv.setErrors({ size: true });
      }
    } else {
      this.form.csv.setErrors({ size: true });
    }
  }

  /**
   * Verarbeitet das Formular zum Importieren der Umsätze aus ELBA.
   */
  onSubmit() {
    this.loading = true;

    if (this.formGroup.errors) {
      this.loading = false;

      return;
    }

    const fileReader = new FileReader();
    fileReader.readAsText(this.selectedFile);

    fileReader.onload = () => {
      this.importService.import(fileReader.result).subscribe(
        (importSummary) => {
          this.importSummary = importSummary;

          this.loading = false;

          this.resetForm();
        },
        (err) => {
          this.loading = false;

          alert(err); // todo: in interceptor verschieben
        },
      );
    };
  }

  /**
   * Setzt das Formular zurück.
   */
  private resetForm() {
    $('form').trigger('reset');
    this.fileUploadInitialized = false;
  }
}
