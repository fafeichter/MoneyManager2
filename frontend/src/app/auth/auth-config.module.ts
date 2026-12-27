import { NgModule } from '@angular/core';
import {
  AbstractSecurityStorage,
  AuthInterceptor,
  AuthModule,
  DefaultLocalStorageService,
  provideAuth,
  withAppInitializerAuthCheck,
} from 'angular-auth-oidc-client';
import { environment } from '../../environments/environment';
import {
  HTTP_INTERCEPTORS,
  provideHttpClient,
  withInterceptorsFromDi,
  withXhr,
} from '@angular/common/http';

@NgModule({
  providers: [
    provideAuth(
      {
        config: {
          authority: `${environment.iamUrl}/realms/money-manager`,
          redirectUrl: window.location.origin,
          postLogoutRedirectUri: window.location.origin,
          clientId: 'money-manager-angular',
          scope: 'openid profile email',
          responseType: 'code',
          silentRenew: true,
          useRefreshToken: true,
          renewTimeBeforeTokenExpiresInSeconds: 30,
          autoUserInfo: true,
          secureRoutes: [`${environment.appUrl}/api/`],
        },
      },
      withAppInitializerAuthCheck(),
    ),
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true },
    provideHttpClient(withXhr(), withInterceptorsFromDi()),
    { provide: AbstractSecurityStorage, useClass: DefaultLocalStorageService },
  ],
  exports: [AuthModule],
})
export class AuthConfigModule {}
