package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder;

import java.beans.PropertyEditorSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class TurnoverExtendedOrderConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link TurnoverExtendedOrder}.
	 *
	 * @param text <code>value</code> des Enums
	 * @throws IllegalArgumentException falls keine {@link TurnoverExtendedOrderConverter} mit diesem <code>value</code> gefunden werden kann
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(TurnoverExtendedOrder.getInstance(text));
	}
}