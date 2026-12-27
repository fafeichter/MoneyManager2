import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup, Validators } from '@angular/forms';
import { AuthService } from '../../auth/auth.service';
import { OidcSecurityService } from 'angular-auth-oidc-client';

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class NavbarComponent implements OnInit {
  searchForm: UntypedFormGroup;
  firstName: string;
  lastName: string;
  imageSrc = '/images/fabian.jpg';

  constructor(
    private formBuilder: UntypedFormBuilder,
    private oidcSecurityService: OidcSecurityService,
    private authenticationService: AuthService,
  ) {}

  ngOnInit(): void {
    this.searchForm = this.formBuilder.group({
      search: ['', Validators.required],
    });

    const user = this.authenticationService.currentUserValue;

    this.firstName = user.firstName;
    this.lastName = user.lastName;
  }

  /**
   * Loggt den gerade eingeloggten Benutzer aus und leitet den Benutzer auf die Login-Seite weiter.
   */
  logout() {
    this.oidcSecurityService.logoff().subscribe();
  }
}
