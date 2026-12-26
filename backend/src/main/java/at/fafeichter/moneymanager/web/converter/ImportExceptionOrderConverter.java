package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder;

import java.beans.PropertyEditorSupport;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class ImportExceptionOrderConverter extends PropertyEditorSupport {

	/**
	 * Erstellt eine Instanz von {@link ImportExceptionOrder}.
	 *
	 * @param text <code>value</code> des Enums
	 * @throws IllegalArgumentException falls keine {@link ImportExceptionOrder} mit diesem <code>value</code> gefunden werden kann
	 */
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(ImportExceptionOrder.getInstance(text));
	}
}