package at.fafeichter.moneymanager.turnovers.base;

import at.fafeichter.moneymanager.model.pdto.description_field.ExistingDescriptionFieldDto;
import at.fafeichter.moneymanager.test.base.AbstractIntegrationTest;

import java.text.Collator;
import java.util.Comparator;

import static java.util.Locale.GERMAN;

public class AbstractBaseDescriptionFieldsIntegrationTest extends AbstractIntegrationTest {

	protected static final Comparator<ExistingDescriptionFieldDto> VALUE_DESC = (o1, o2) ->
		Collator.getInstance(GERMAN).reversed().compare(o1.getValue(), o2.getValue());
	protected static final Comparator<ExistingDescriptionFieldDto> VALUE_ASC = (o1, o2) ->
		Collator.getInstance(GERMAN).compare(o1.getValue(), o2.getValue());
}