package at.fafeichter.moneymanager.turnovers.base;

import at.fafeichter.moneymanager.model.pdto.import_exception.ExistingImportExceptionDto;
import at.fafeichter.moneymanager.test.base.AbstractIntegrationTest;

import java.text.Collator;
import java.util.Comparator;

import static java.util.Locale.GERMAN;

public class AbstractBaseImportExceptionIntegrationTest extends AbstractIntegrationTest {

	protected static final Comparator<ExistingImportExceptionDto> VALUE_DESC = (o1, o2) ->
		Collator.getInstance(GERMAN).reversed().compare(o1.getValue(), o2.getValue());
	protected static final Comparator<ExistingImportExceptionDto> VALUE_ASC = (o1, o2) ->
		Collator.getInstance(GERMAN).compare(o1.getValue(), o2.getValue());
}