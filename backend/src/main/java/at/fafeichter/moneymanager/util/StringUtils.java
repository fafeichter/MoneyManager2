package at.fafeichter.moneymanager.util;

public class StringUtils {

	private static final String NON_ASCII_CHARACTERS_REGEX = "[^\\x00-\\x7F]";

	/**
	 * Entfernt alle Nicht-ASCII-Zeichen aus einem {@link String}.
	 *
	 * @param value Zeichenkette, aus dem die Nicht-ASCII-Zeichen entfernt werden sollen
	 * @return Zeichenkette ohne Nicht-ASCII-Zeichen
	 */
	public static String replaceNonAsciiCharacters(String value) {
		return value.replaceAll(NON_ASCII_CHARACTERS_REGEX, "");
	}
}