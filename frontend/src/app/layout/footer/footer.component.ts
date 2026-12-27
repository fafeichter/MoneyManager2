import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { buildInfo } from '../../../environments/global/build.info';
import { environment } from '../../../environments/environment';
import { url } from '../../../environments/global/environment.url';
import { DateFormatting } from '../../../environments/global/environment.formatting';

@Component({
  selector: 'app-footer',
  templateUrl: './footer.component.html',
  changeDetection: ChangeDetectionStrategy.Eager,
  standalone: false,
})
export class FooterComponent implements OnInit {
  production: boolean;

  dateFormatting = DateFormatting;

  buildDate: Date;
  branchName: string;
  branchUrl: string;
  tagName: string;

  constructor() {}

  ngOnInit() {
    this.production = environment.production;

    this.buildDate = new Date(buildInfo.date);
    this.branchName = buildInfo.branch;
    this.branchUrl = url.githubBranchBaseUrl + buildInfo.branch;
  }
}
