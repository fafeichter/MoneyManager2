import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class DateService {
  prettyDate(date: Date): string {
    const diff: number = (new Date().getTime() - date.getTime()) / 1000;
    const dayDiff: number = Math.floor(diff / 86400);

    return diff < 60
      ? 'just now'
      : diff < 120
        ? '1 minute ago'
        : diff < 3600
          ? Math.floor(diff / 60) + ' minutes ago'
          : diff < 7200
            ? '1 hour ago'
            : diff < 86400
              ? Math.floor(diff / 3600) + ' hours ago'
              : dayDiff === 1
                ? 'Yesterday'
                : dayDiff < 7
                  ? dayDiff + ' days ago'
                  : Math.ceil(dayDiff / 7) + ' weeks ago';
  }
}
