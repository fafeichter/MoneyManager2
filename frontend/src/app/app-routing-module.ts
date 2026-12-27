import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { MainComponent } from './layout/main/main.component';
import { AutoLoginPartialRoutesGuard } from 'angular-auth-oidc-client';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { StatisticsMonthComponent } from './pages/statistics/month/index/statistics-month.component';
import { StatisticsDetailsComponent } from './pages/statistics/details/statistics-details.component';
import { StatisticsYearComponent } from './pages/statistics/year/statistics-year.component';
import { StatisticsTotalComponent } from './pages/statistics/total/statistics-total.component';
import { TurnoversComponent } from './pages/turnovers/turnovers.component';
import { ImportComponent } from './pages/import/import.component';
import { ImportExceptionsComponent } from './pages/import-exceptions/import-exceptions.component';
import { DescriptionFieldsComponent } from './pages/description-fields/description-fields.component';

const routes: Routes = [
  {
    path: '',
    component: MainComponent,
    canActivate: [AutoLoginPartialRoutesGuard],
    children: [
      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full',
      },
      {
        path: 'dashboard',
        component: DashboardComponent,
        data: {
          title: 'Dashboard',
        },
      },
      {
        path: 'statistics',
        redirectTo: 'statistics/month',
        pathMatch: 'full',
      },
      {
        path: 'statistics',
        data: {
          title: 'Statistics',
        },
        children: [
          {
            path: 'month',
            data: {
              title: 'Month',
            },
            children: [
              {
                path: '',
                component: StatisticsMonthComponent,
                data: {
                  childRoot: true,
                },
              },
              {
                path: 'details',
                component: StatisticsDetailsComponent,
                data: {
                  title: 'Details',
                },
              },
            ],
          },
          {
            path: 'year',
            data: {
              title: 'Year',
            },
            children: [
              {
                path: '',
                component: StatisticsYearComponent,
                data: {
                  childRoot: true,
                },
              },
              {
                path: 'details',
                component: StatisticsDetailsComponent,
                data: {
                  title: 'Details',
                },
              },
            ],
          },
          {
            path: 'total',
            data: {
              title: 'Total',
            },
            children: [
              {
                path: '',
                component: StatisticsTotalComponent,
                data: {
                  childRoot: true,
                },
              },
              {
                path: 'details',
                component: StatisticsDetailsComponent,
                data: {
                  title: 'Details',
                },
              },
            ],
          },
        ],
      },
      {
        path: 'turnovers',
        component: TurnoversComponent,
        data: {
          title: 'Turnovers',
        },
      },
      {
        path: 'import',
        component: ImportComponent,
        data: {
          title: 'Import',
        },
      },
      {
        path: 'importExceptions',
        component: ImportExceptionsComponent,
        data: {
          title: 'Import Exceptions',
        },
      },
      {
        path: 'descriptionFields',
        component: DescriptionFieldsComponent,
        data: {
          title: 'Description Fields',
        },
      },
    ],
    data: {
      title: 'Home',
    },
  },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
