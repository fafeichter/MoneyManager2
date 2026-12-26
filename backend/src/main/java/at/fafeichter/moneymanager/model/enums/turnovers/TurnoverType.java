package at.fafeichter.moneymanager.model.enums.turnovers;

import at.fafeichter.moneymanager.model.enums.base.EnumType;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@AllArgsConstructor
public enum TurnoverType implements EnumType {

	INCOMING("incoming"),
	OUTGOING("outgoing");

	private final String value;

	/**
	 * Liefert eine Instanz des Enums.
	 *
	 * @param value Name des Enums
	 * @return Instanz des Enums
	 */
	public static TurnoverType getInstance(String value) {
		return EnumType.getInstance(values(), value);
	}

	@Override
	public String toString() {
		return getValue();
	}
}