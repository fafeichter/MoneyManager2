package at.fafeichter.moneymanager.turnovers.base;

import at.fafeichter.moneymanager.model.pdto.description_field.ExistingDescriptionFieldDto;
import at.fafeichter.moneymanager.test.base.AbstractIntegrationTest;

import java.text.Collator;
import java.util.Comparator;

import static java.util.Locale.GERMAN;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class AbstractBaseDescriptionFieldsIntegrationTest extends AbstractIntegrationTest {

	protected static final Comparator<ExistingDescriptionFieldDto> VALUE_DESC = (left, right) ->
		Collator.getInstance(GERMAN).reversed().compare(left.getValue(), right.getValue());
	protected static final Comparator<ExistingDescriptionFieldDto> VALUE_ASC = (left, right) ->
		Collator.getInstance(GERMAN).compare(left.getValue(), right.getValue());
}