package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder;

import java.beans.PropertyEditorSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class TurnoverOrderConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link TurnoverOrder}.
	 *
	 * @param text <code>value</code> des Enums
	 * @throws IllegalArgumentException falls keine {@link TurnoverOrder} mit diesem <code>value</code> gefunden werden kann
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(TurnoverOrder.getInstance(text));
	}
}