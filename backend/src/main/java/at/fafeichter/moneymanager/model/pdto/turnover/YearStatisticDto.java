package at.fafeichter.moneymanager.model.pdto.turnover;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class YearStatisticDto {

	protected Double avgOutgoingsPerMonth;
	protected Double avgOutgoingsPercentageDiffToMonthlyGoal;
	protected Double avgCountOutgoingsPerMonth;
	protected Double avgIncomingsPerMonth;
	protected Integer countTurnovers;
	protected Double avgProfitPerMonth;
	protected Integer monthlyOutgoingsGoal;
}