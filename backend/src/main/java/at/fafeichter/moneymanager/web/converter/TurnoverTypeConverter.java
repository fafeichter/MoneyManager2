package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;

import java.beans.PropertyEditorSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class TurnoverTypeConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link TurnoverType}.
	 *
	 * @param text <code>value</code> des Enums
	 * @throws IllegalArgumentException falls kein {@link TurnoverType} mit diesem <code>value</code> gefunden werden kann
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(TurnoverType.getInstance(text));
	}
}