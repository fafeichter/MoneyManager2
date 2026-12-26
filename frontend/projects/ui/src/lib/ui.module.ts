import { NgModule } from '@angular/core';
import { CardBodyComponent } from './card/card-body/card-body.component';
import { CardComponent } from './card/card/card.component';
import { CardFooterComponent } from './card/card-footer/card-footer.component';
import { CardHeaderComponent } from './card/card-header/card-header.component';
import { SubmitButtonComponent } from './form/submit-button/submit-button.component';
import { CommonModule } from '@angular/common';
import { InputFileUploadComponent } from './form/input-file-upload/input-file-upload.component';
import { ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { ContentComponent } from './layout/content/content.component';
import { RowComponent } from './layout/row/row.component';
import { ColumnComponent } from './layout/column/column.component';
import { AlertComponent } from './alert/alert.component';
import { FormGroupComponent } from './form/form-group/form-group.component';
import { FormFieldErrorComponent } from './form/field-error/form-field-error.component';
import { FormFieldErrorsComponent } from './form/field-errors/form-field-errors.component';
import { FormComponent } from './form/form/form.component';
import { CardTitleComponent } from './card/card-title/card-title.component';
import { CardToolsComponent } from './card/card-tools/card-tools.component';
import { CardToolsCloseComponent } from './card/card-tools-close/card-tools-close.component';
import { CardToolsCollapseComponent } from './card/card-tools-collapse/card-tools-collapse.component';
import { ContentHeaderComponent } from './layout/content-header/content-header.component';
import { ContentFooterComponent } from './layout/content-footer/content-footer.component';
import { CardToolsMaximizeComponent } from './card/card-tools-maximize/card-tools-maximize.component';
import { TableBodyComponent } from './table/table-body/table-body.component';
import { TableHeaderComponent } from './table/table-header/table-header.component';
import { TableComponent } from './table/table/table-component';
import { TableHeaderTemplateDirective } from './table/template/table-header-template.directive';
import { TableCellTemplateDirective } from './table/template/table-cell-template.directive';
import { BadgeComponent } from './badge/badge.component';
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { DateTimePickerComponent } from './datetimepicker/datetimepicker.component';
import { InfoBoxComponent } from './widgets/info-box/info-box/info-box.component';
import { InfoBoxIconComponent } from './widgets/info-box/info-box-icon/info-box-icon.component';
import { InfoBoxContentComponent } from './widgets/info-box/info-box-content/info-box-content.component';
import { InfoBoxTextComponent } from './widgets/info-box/info-box-text/info-box-text.component';
import { InfoBoxNumberComponent } from './widgets/info-box/info-box-number/info-box-number.component';
import { SmallBoxComponent } from './widgets/small-box/small-box/small-box.component';
import { SmallBoxContentComponent } from './widgets/small-box/small-box-content/small-box-content.component';
import { SmallBoxIconComponent } from './widgets/small-box/small-box-icon/small-box-icon.component';
import { SmallBoxTextComponent } from './widgets/small-box/small-box-text/small-box-text.component';
import { SmallBoxNumberComponent } from './widgets/small-box/small-box-number/small-box-number.component';
import { DescriptionBlockComponent } from './layout/description/description-block/description-block.component';
import { DescriptionHeaderComponent } from './layout/description/description-header/description-header.component';
import { DescriptionTextComponent } from './layout/description/description-text/description-text.component';
import { DescriptionPercentageComponent } from './layout/description/description-percentage/description-percentage.component';

@NgModule({
  declarations: [
    CardBodyComponent,
    CardComponent,
    CardFooterComponent,
    CardHeaderComponent,
    SubmitButtonComponent,
    InputFileUploadComponent,
    ContentComponent,
    RowComponent,
    ColumnComponent,
    AlertComponent,
    FormGroupComponent,
    FormFieldErrorsComponent,
    FormFieldErrorComponent,
    FormComponent,
    CardTitleComponent,
    CardToolsComponent,
    CardToolsCloseComponent,
    CardToolsCollapseComponent,
    ContentHeaderComponent,
    ContentFooterComponent,
    CardToolsMaximizeComponent,
    TableBodyComponent,
    TableHeaderComponent,
    TableComponent,
    TableHeaderTemplateDirective,
    TableCellTemplateDirective,
    BadgeComponent,
    DateTimePickerComponent,
    InfoBoxComponent,
    InfoBoxIconComponent,
    InfoBoxContentComponent,
    InfoBoxTextComponent,
    InfoBoxNumberComponent,
    SmallBoxComponent,
    SmallBoxContentComponent,
    SmallBoxIconComponent,
    SmallBoxTextComponent,
    SmallBoxNumberComponent,
    DescriptionBlockComponent,
    DescriptionHeaderComponent,
    DescriptionTextComponent,
    DescriptionPercentageComponent,
  ],
  imports: [CommonModule, ReactiveFormsModule, RouterModule, FontAwesomeModule],
  exports: [
    CardFooterComponent,
    CardHeaderComponent,
    CardComponent,
    CardBodyComponent,
    SubmitButtonComponent,
    InputFileUploadComponent,
    ContentComponent,
    RowComponent,
    ColumnComponent,
    AlertComponent,
    FormGroupComponent,
    FormFieldErrorsComponent,
    FormFieldErrorComponent,
    FormComponent,
    CardTitleComponent,
    ContentHeaderComponent,
    ContentFooterComponent,
    TableComponent,
    TableBodyComponent,
    TableHeaderComponent,
    TableHeaderTemplateDirective,
    BadgeComponent,
    TableCellTemplateDirective,
    FontAwesomeModule,
    DateTimePickerComponent,
    InfoBoxComponent,
    InfoBoxIconComponent,
    InfoBoxContentComponent,
    InfoBoxTextComponent,
    InfoBoxNumberComponent,
    SmallBoxComponent,
    SmallBoxContentComponent,
    SmallBoxIconComponent,
    SmallBoxTextComponent,
    SmallBoxNumberComponent,
    DescriptionBlockComponent,
    DescriptionHeaderComponent,
    DescriptionTextComponent,
    DescriptionPercentageComponent,
  ],
})
export class UiModule {}