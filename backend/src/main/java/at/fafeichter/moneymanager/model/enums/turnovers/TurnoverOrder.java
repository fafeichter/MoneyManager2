package at.fafeichter.moneymanager.model.enums.turnovers;

import at.fafeichter.moneymanager.model.enums.base.EnumType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Sort;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@AllArgsConstructor
public enum TurnoverOrder implements EnumType {

	BY_AMOUNT_DESC("amount_desc", Sort.by("amount").descending()),
	BY_AMOUNT_ASC("amount_asc", Sort.by("amount").ascending()),

	BY_DATE_DESC("date_desc", Sort.by("date").descending()),
	BY_DATE_ASC("date_asc", Sort.by("date").ascending()),

	BY_YEAR_DESC("year_desc", Sort.by("year").descending()),
	BY_YEAR_ASC("year_asc", Sort.by("year").ascending()),

	BY_MONTH_DESC("month_desc", Sort.by("month").descending()),
	BY_MONTH_ASC("month_asc", Sort.by("month").ascending());

	private final String value;
	private final Sort sort;

	/**
	 * Liefert eine Instanz des Enums.
	 *
	 * @param value Name des Enums
	 * @return Instanz des Enums
	 */
	public static TurnoverOrder getInstance(String value) {
		return EnumType.getInstance(values(), value);
	}

	@Override
	public String toString() {
		return getValue();
	}
}