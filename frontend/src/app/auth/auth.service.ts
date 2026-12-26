import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { User } from '../models/user';
import { OidcSecurityService } from 'angular-auth-oidc-client';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private currentUserSubject: BehaviorSubject<User> = new BehaviorSubject<User | null>(null);

  constructor(private oidcSecurityService: OidcSecurityService) {
    this.oidcSecurityService.checkAuth().subscribe(({ isAuthenticated, userData }) => {
      if (isAuthenticated) {
        const user = new User();
        user.firstName = userData.given_name;
        user.lastName = userData.family_name;
        user.username = userData.preferred_username;

        this.currentUserSubject.next(user);
      } else {
        this.currentUserSubject.next(null);
      }
    });
  }

  /**
   * Liefert die Details des eingeloggten Benutzers.
   */
  public get currentUserValue(): User {
    return this.currentUserSubject.value;
  }
}
