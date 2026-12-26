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
public enum TurnoverExtendedOrder implements EnumType {

	BY_AMOUNT_DESC_AND_ID_DESC("amount_desc", Sort.by("amount").descending().and(Sort.by("id").descending())),
	BY_AMOUNT_ASC_AND_ID_ASC("amount_asc", Sort.by("amount").ascending().and(Sort.by("id").ascending())),

	BY_DATE_DESC_AND_ID_DESC("date_desc", Sort.by("date").descending().and(Sort.by("id").descending())),
	BY_DATE_ASC_AND_ID_ASC("date_asc", Sort.by("date").ascending().and(Sort.by("id").ascending())),

	BY_YEAR_DESC_AND_ID_DESC("year_desc", Sort.by("year").descending().and(Sort.by("id").descending())),
	BY_YEAR_ASC_AND_ID_ASC("year_asc", Sort.by("year").ascending().and(Sort.by("id").ascending())),

	BY_MONTH_DESC_AND_ID_DESC("month_desc", Sort.by("month").descending().and(Sort.by("id").descending())),
	BY_MONTH_ASC_AND_ID_ASC("month_asc", Sort.by("month").ascending().and(Sort.by("id").ascending()));

	private final String value;
	private final Sort sort;

	/**
	 * Liefert eine Instanz des Enums.
	 *
	 * @param value Name des Enums
	 * @return Instanz des Enums
	 */
	public static TurnoverExtendedOrder getInstance(String value) {
		return EnumType.getInstance(values(), value);
	}

	@Override
	public String toString() {
		return getValue();
	}
}