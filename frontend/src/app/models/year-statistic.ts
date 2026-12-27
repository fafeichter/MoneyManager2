export class YearStatistic {
  avgOutgoingsPerMonth: number;
  avgOutgoingsPercentageDiffToMonthlyGoal: number;
  avgCountOutgoingsPerMonth: number;
  avgIncomingsPerMonth: number;
  countTurnovers: number;
  avgProfitPerMonth: number;
  monthlyOutgoingsGoal: number;

  constructor(
    avgOutgoingsPerMonth: number,
    avgOutgoingsPercentageDiffToMonthlyGoal: number,
    avgCountOutgoingsPerMonth: number,
    avgIncomingsPerMonth: number,
    countTurnovers: number,
    avgProfitPerMonth: number,
    monthlyOutgoingsGoal: number,
  ) {
    this.avgOutgoingsPerMonth = avgOutgoingsPerMonth;
    this.avgOutgoingsPercentageDiffToMonthlyGoal = avgOutgoingsPercentageDiffToMonthlyGoal;
    this.avgCountOutgoingsPerMonth = avgCountOutgoingsPerMonth;
    this.avgIncomingsPerMonth = avgIncomingsPerMonth;
    this.countTurnovers = countTurnovers;
    this.avgProfitPerMonth = avgProfitPerMonth;
    this.monthlyOutgoingsGoal = monthlyOutgoingsGoal;
  }
}
