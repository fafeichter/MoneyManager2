package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder;

import java.beans.PropertyEditorSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class DescriptionFieldOrderConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link DescriptionFieldOrder}.
	 *
	 * @param text <code>value</code> des Enums
	 * @throws IllegalArgumentException falls keine {@link DescriptionFieldOrder} mit diesem <code>value</code> gefunden werden kann
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(DescriptionFieldOrder.getInstance(text));
	}
}