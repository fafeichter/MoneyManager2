import { ChangeDetectionStrategy, ChangeDetectorRef, Component } from '@angular/core';
import { ActivatedRoute, NavigationEnd, Params, PRIMARY_OUTLET, Router } from '@angular/router';
import { filter } from 'rxjs/operators';

interface IBreadcrumb {
  label: string;
  params?: Params;
  url: string;
}

@Component({
  selector: 'app-content-header',
  templateUrl: './content-header.component.html',
  styleUrls: ['./content-header.component.scss'],
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false
})
export class ContentHeaderComponent {
  public breadcrumbs: IBreadcrumb[] = [];
  public title: string;

  constructor(
    private activatedRoute: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {
    // subscribe to the NavigationEnd event
    this.router.events.pipe(filter((event) => event instanceof NavigationEnd)).subscribe(() => {
      // set breadcrumbs
      const root: ActivatedRoute = this.activatedRoute.root;
      this.breadcrumbs = this.getBreadcrumbs(root);
      if (this.breadcrumbs.length > 0) {
        this.title = this.breadcrumbs[this.breadcrumbs.length - 1].label;
      }
      this.cdr.detectChanges();
    });
  }

  private getBreadcrumbs(
    route: ActivatedRoute,
    url: string = '',
    breadcrumbs: IBreadcrumb[] = []
  ): IBreadcrumb[] {
    const ROUTE_DATA_BREADCRUMB = 'title';
    const ROUTE_DATA_CHILD_ROOT = 'childRoot';

    // get the child routes
    const children: ActivatedRoute[] = route.children;

    // return if there are no more children
    if (children.length === 0) {
      return breadcrumbs;
    }

    // iterate over each children
    for (const child of children) {
      // verify primary route
      if (child.outlet !== PRIMARY_OUTLET) {
        continue;
      }

      // verify the custom data property "breadcrumb" is specified on the route
      if (
        !child.snapshot.data.hasOwnProperty(ROUTE_DATA_BREADCRUMB) ||
        child.snapshot.data.hasOwnProperty(ROUTE_DATA_CHILD_ROOT)
      ) {
        return breadcrumbs;
      }

      // get the route's URL segment
      const routeURL: string = child.snapshot.url.map((segment) => segment.path).join('/');

      if (route.parent !== null) {
        url += `/`;
      }

      // append route URL to URL
      url += routeURL;

      const label = child.snapshot.data[ROUTE_DATA_BREADCRUMB];

      if (label !== '') {
        // add breadcrumb
        const breadcrumb: IBreadcrumb = {
          label,
          params: child.snapshot.params,
          url: url === '' ? '/' : url
        };
        breadcrumbs.push(breadcrumb);
      }

      // recursive
      return this.getBreadcrumbs(child, url, breadcrumbs);
    }

    // we should never get here, but just in case
    return breadcrumbs;
  }
}
