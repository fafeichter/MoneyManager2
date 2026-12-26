package at.fafeichter.moneymanager.model.pdto.turnover;

import at.fafeichter.moneymanager.validation.NotZero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class NonExistingTurnoverDto {

	@NotNull
	private LocalDate date;

	@NotBlank
	@Size(max = 65535)
	private String description;

	@NotNull
	@NotZero
	private Double amount;
}