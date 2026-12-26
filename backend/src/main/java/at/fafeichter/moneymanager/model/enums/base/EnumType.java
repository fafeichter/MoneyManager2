package at.fafeichter.moneymanager.model.enums.base;

import lombok.NonNull;
import org.springframework.util.StringUtils;

import java.util.Arrays;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public interface EnumType {

	/**
	 * Liefert eine Instanz eines Enums.
	 *
	 * @param values Werte des Enums
	 * @param value  Name des Wertes
	 * @param <T>    Typ des Enums
	 * @return Instanz eines Enums
	 */
	static <T extends EnumType> T getInstance(@NonNull T[] values, String value) {
		return StringUtils.hasText(value) ? Arrays.stream(values)
			.filter(type -> type.getValue().equals(value))
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException(String.format("Ungültiger Wert: %s.", value))) : null;
	}

	/**
	 * Liefert den <code>value</code> eines Wertes.
	 *
	 * @return <code>value</code> eines Wertes
	 */
	String getValue();
}