package at.fafeichter.moneymanager.model.pdto.turnover;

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
@Accessors(chain = true)
public class MonthSummaryDto {

	private Integer month;
	private Double incoming;
	private Double outgoing;
}