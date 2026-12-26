package at.fafeichter.moneymanager.web.converter;

import java.beans.PropertyEditorSupport;
import java.time.Month;

public class MonthConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link Month}.
	 *
	 * @param text Index eines {@link Month}'s
	 * @throws IllegalArgumentException falls es kein {@link Month} mit diesem Index gibt
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		try {
			setValue(Month.of(Integer.parseInt(text)));
		} catch (Exception e) {
			throw new IllegalArgumentException(String.format("Ungültiger Wert: %s", text), e);
		}
	}
}