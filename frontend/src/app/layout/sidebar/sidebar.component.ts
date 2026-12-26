import {
  ChangeDetectionStrategy,
  Component,
  ElementRef,
  OnDestroy,
  OnInit,
  ViewChild
} from '@angular/core';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import { url } from '../../../environments/global/environment.url';
import { ImportTodoService } from '../../services/import-todo.service';
import { interval, Subscription } from 'rxjs';

@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class SidebarComponent implements OnInit, OnDestroy {
  elbaGiroAccountUrl = url.elbaGiroAccountUrl;
  phpMyAdminUrl = environment.phpMyAdminUrl;
  imageLogoSrc = '/img/logo.png';

  @ViewChild('statistics') statisticsTreeView: ElementRef;

  showImportTodo: boolean = false;
  todoSubscription: Subscription;

  private readonly checkTodoInterval = 10000; // milliseconds

  constructor(
    private router: Router,
    private importTodoService: ImportTodoService
  ) {}

  private static closeNavbar() {
    document.querySelector('body').classList.remove('sidebar-open');
  }

  ngOnInit() {
    this.checkForTodos();

    this.todoSubscription = interval(this.checkTodoInterval).subscribe(() => this.checkForTodos());
  }

  ngOnDestroy() {
    this.todoSubscription.unsubscribe();
  }

  /**
   * Schließt die Navigationsleiste.
   */
  handleClickOnNavItem() {
    SidebarComponent.closeNavbar();

    if (this.statisticsTreeView.nativeElement.classList.contains('menu-open')) {
      (
        document.querySelectorAll(
          'li.nav-item.has-treeview.menu-open > a'
        ) as NodeListOf<HTMLElement>
      ).forEach((element) => element.click());
    }
  }

  handleClickOnTreeViewNavItem() {
    document.querySelector('body').classList.remove('sidebar-open');
  }

  redirectToMonthStatistics() {
    if (
      !this.statisticsTreeView.nativeElement.classList.contains('menu-open') &&
      this.router.url.indexOf('statistics') === -1
    ) {
      this.router.navigate(['statistics/month']);
    }
  }

  /**
   * Prüft, ob es Aufgaben gibt.
   */
  private checkForTodos() {
    return this.checkForImportTodos();
  }

  /**
   * Prüft, ob es eine Aufgabe zum Importieren der Umsätze aus ELBA gibt.
   */
  private checkForImportTodos() {
    return this.importTodoService.loadAllTurnoversOfCurrentMonth().subscribe((turnovers) => {
      this.showImportTodo = turnovers.length === 0;
    });
  }
}
