import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { AuthConfigModule } from './auth/auth-config.module';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { FooterComponent } from './layout/footer/footer.component';
import { SidebarComponent } from './layout/sidebar/sidebar.component';
import { NavbarComponent } from './layout/navbar/navbar.component';
import { MainComponent } from './layout/main/main.component';
import { DescriptionFieldsComponent } from './pages/description-fields/description-fields.component';
import { ImportExceptionsComponent } from './pages/import-exceptions/import-exceptions.component';
import { ImportComponent } from './pages/import/import.component';
import { ContentHeaderComponent } from './layout/content-header/content-header.component';
import { TurnoversComponent } from './pages/turnovers/turnovers.component';
import { StatisticsMonthComponent } from './pages/statistics/month/index/statistics-month.component';
import { StatisticsMonthChartComponent } from './pages/statistics/month/chart/statistics-month-chart.component';
import { StatisticsMonthPickerComponent } from './pages/statistics/month/month-picker/statistics-month-picker.component';
import { StatisticsYearComponent } from './pages/statistics/year/statistics-year.component';
import { StatisticsTotalComponent } from './pages/statistics/total/statistics-total.component';
import { StatisticsDetailsComponent } from './pages/statistics/details/statistics-details.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { UiModule } from '../../projects/ui/src/lib/ui.module';
import {
  HighchartsChartComponent,
  provideHighcharts,
  providePartialHighcharts,
} from 'highcharts-angular';

@NgModule({
  declarations: [
    App,
    DashboardComponent,
    FooterComponent,
    SidebarComponent,
    NavbarComponent,
    MainComponent,
    DescriptionFieldsComponent,
    ImportExceptionsComponent,
    ImportComponent,
    ContentHeaderComponent,
    TurnoversComponent,
    StatisticsMonthComponent,
    StatisticsMonthChartComponent,
    StatisticsMonthPickerComponent,
    StatisticsYearComponent,
    StatisticsTotalComponent,
    StatisticsDetailsComponent,
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    AuthConfigModule,
    ReactiveFormsModule,
    FormsModule,
    UiModule,
    HighchartsChartComponent,
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideHighcharts(),
    providePartialHighcharts({
      modules: () => [import('highcharts/esm/modules/no-data-to-display')],
    }),
  ],
  bootstrap: [App],
})
export class AppModule {}
