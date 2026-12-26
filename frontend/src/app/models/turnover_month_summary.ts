export class TurnoverMonthSummary {
  month: number;
  incoming: number;
  outgoing: number;

  constructor(month: number, incoming: number, outgoing: number) {
    this.month = month;
    this.incoming = incoming;
    this.outgoing = outgoing;
  }
}
