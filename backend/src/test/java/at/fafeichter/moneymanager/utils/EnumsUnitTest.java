package at.fafeichter.moneymanager.utils;

import at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder;
import at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder.*;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.INCOMING;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.OUTGOING;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ExtendWith(SpringExtension.class)
@DisplayName("Enums")
public class EnumsUnitTest {

	@Test
	@DisplayName("Create Instance of Turnover-Type-Enum")
	public void testGetInstanceOfTurnoverTypeEnum() {
		assertThat(TurnoverType.getInstance("incoming")).isEqualTo(INCOMING);
		assertThat(TurnoverType.getInstance("outgoing")).isEqualTo(OUTGOING);
	}

	@Test
	@DisplayName("Create Instance of Turnover-Type-Enum by invalid Values")
	public void testGetInstanceOfTurnoverTypeEnumWithInvalidValues() {
		assertThat(TurnoverType.getInstance(null)).isNull();

		assertThat(TurnoverType.getInstance("")).isNull();

		assertThat(catchThrowable(() -> TurnoverType.getInstance("outgoings")))
			.isExactlyInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("Create Instance of Turnover-Order-Enum")
	public void testGetInstanceOfTurnoverOrderEnum() {
		assertThat(TurnoverOrder.getInstance("amount_desc")).isEqualTo(BY_AMOUNT_DESC);
		assertThat(TurnoverOrder.getInstance("amount_asc")).isEqualTo(BY_AMOUNT_ASC);

		assertThat(TurnoverOrder.getInstance("date_desc")).isEqualTo(BY_DATE_DESC);
		assertThat(TurnoverOrder.getInstance("date_asc")).isEqualTo(BY_DATE_ASC);

		assertThat(TurnoverOrder.getInstance("year_desc")).isEqualTo(BY_YEAR_DESC);
		assertThat(TurnoverOrder.getInstance("year_asc")).isEqualTo(BY_YEAR_ASC);

		assertThat(TurnoverOrder.getInstance("month_desc")).isEqualTo(BY_MONTH_DESC);
		assertThat(TurnoverOrder.getInstance("month_asc")).isEqualTo(BY_MONTH_ASC);
	}

	@Test
	@DisplayName("Create Instance of Turnover-Order-Enum by invalid Values")
	public void testGetInstanceOfTurnoverOrderEnumWithInvalidValues() {
		assertThat(TurnoverOrder.getInstance(null)).isNull();

		assertThat(TurnoverOrder.getInstance("")).isNull();

		assertThat(catchThrowable(() -> TurnoverType.getInstance("years_desc")))
			.isExactlyInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("Create Instance of Description-Field-Order-Enum")
	public void testGetInstanceOfDescriptionFieldOrderEnum() {
		assertThat(DescriptionFieldOrder.getInstance("value_desc")).isEqualTo(DescriptionFieldOrder.BY_VALUE_DESC);
		assertThat(DescriptionFieldOrder.getInstance("value_asc")).isEqualTo(DescriptionFieldOrder.BY_VALUE_ASC);
	}

	@Test
	@DisplayName("Create Instance of Description-Field-Order-Enum by invalid Values")
	public void testGetInstanceOfDescriptionFieldOrderEnumWithInvalidValues() {
		assertThat(DescriptionFieldOrder.getInstance(null)).isNull();

		assertThat(DescriptionFieldOrder.getInstance("")).isNull();

		assertThat(catchThrowable(() -> DescriptionFieldOrder.getInstance("values_desc")))
			.isExactlyInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("Create Instance of Import-Exception-Order-Enum")
	public void testGetInstanceOfImportExceptionOrderEnum() {
		assertThat(ImportExceptionOrder.getInstance("value_desc")).isEqualTo(ImportExceptionOrder.BY_VALUE_DESC);
		assertThat(ImportExceptionOrder.getInstance("value_asc")).isEqualTo(ImportExceptionOrder.BY_VALUE_ASC);
	}

	@Test
	@DisplayName("Create Instance of Import-Exception-Order-Enum by invalid Values")
	public void testGetInstanceOfImportExceptionOrderEnumWithInvalidValues() {
		assertThat(ImportExceptionOrder.getInstance(null)).isNull();

		assertThat(ImportExceptionOrder.getInstance("")).isNull();

		assertThat(catchThrowable(() -> ImportExceptionOrder.getInstance("values_desc")))
			.isExactlyInstanceOf(IllegalArgumentException.class);
	}
}