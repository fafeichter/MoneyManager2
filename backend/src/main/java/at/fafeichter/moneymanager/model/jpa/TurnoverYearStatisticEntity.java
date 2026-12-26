package at.fafeichter.moneymanager.model.jpa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TurnoverYearStatisticEntity {

	private Double avgOutgoingsPerMonth;
	private Double avgOutgoingsPercentageDiffToMonthlyGoal;
	private Double avgCountOutgoingsPerMonth;
	private Double avgIncomingsPerMonth;
	private Integer countTurnovers;
	private Double avgProfitPerMonth;
}