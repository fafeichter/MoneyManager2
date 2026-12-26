package at.fafeichter.moneymanager.model.enums.description_fields;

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
public enum DescriptionFieldOrder implements EnumType {

	BY_VALUE_DESC("value_desc", Sort.by("value").descending()),
	BY_VALUE_ASC("value_asc", Sort.by("value").ascending());

	private final String value;
	private final Sort sort;

	/**
	 * Liefert eine Instanz des Enums.
	 *
	 * @param value Name des Enums
	 * @return Instanz des Enums
	 */
	public static DescriptionFieldOrder getInstance(String value) {
		return EnumType.getInstance(values(), value);
	}

	@Override
	public String toString() {
		return getValue();
	}
}