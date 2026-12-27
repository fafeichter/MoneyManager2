import { Turnover } from './turnover';

export class TurnoverExtended extends Turnover {
  descriptionGroups: Map<string, string[]>;

  constructor(
    id: number,
    description: string,
    date: Date,
    amount: number,
    descriptionGroups: Map<string, string[]>,
  ) {
    super(id, description, date, amount);
    this.descriptionGroups = descriptionGroups;
  }
}
