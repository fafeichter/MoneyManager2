package at.fafeichter.moneymanager.model.pdto.turnover;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class MonthSummaryDto {

	private Integer month;
	private Double incoming;
	private Double outgoing;
}