package at.fafeichter.moneymanager.model.pdto.importer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Currency;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ElbaTurnoverDto {

	private LocalDate date;
	private String description;
	private LocalDate valuta;
	private Double amount;
	private Currency currency;
	private LocalDateTime printDate;
}