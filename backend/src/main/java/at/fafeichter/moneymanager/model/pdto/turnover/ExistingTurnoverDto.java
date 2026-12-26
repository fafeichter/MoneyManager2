package at.fafeichter.moneymanager.model.pdto.turnover;

import at.fafeichter.moneymanager.validation.TurnoverId;
import jakarta.validation.constraints.NotNull;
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
public class ExistingTurnoverDto extends NonExistingTurnoverDto {

	@NotNull
	@TurnoverId
	private Integer id;
}