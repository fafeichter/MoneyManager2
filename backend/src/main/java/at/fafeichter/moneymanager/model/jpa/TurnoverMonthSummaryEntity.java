package at.fafeichter.moneymanager.model.jpa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TurnoverMonthSummaryEntity {

	private Integer month;
	private Double incoming;
	private Double outgoing;
}