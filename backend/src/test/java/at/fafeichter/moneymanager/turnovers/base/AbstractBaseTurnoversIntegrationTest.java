package at.fafeichter.moneymanager.turnovers.base;

import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.MonthSummaryDto;
import at.fafeichter.moneymanager.test.base.AbstractIntegrationTest;

import java.util.Comparator;

import static java.util.Comparator.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class AbstractBaseTurnoversIntegrationTest extends AbstractIntegrationTest {

	protected static final Integer TWO_K_18 = 2018;
	protected static final Integer TWO_K_19 = 2019;
	protected static final Integer TWO_K_20 = 2020;
	protected static final Integer TWO_K_21 = 2021;
	protected static final Integer TWO_K_22 = 2022;
	protected static final int TWO_K_99 = 2099;

	// -------------------
	// Single-property comparators
	// -------------------
	protected static final Comparator<ExistingTurnoverDto> DATE_DESC =
		comparing(ExistingTurnoverDto::getDate, nullsFirst(reverseOrder()));

	protected static final Comparator<ExistingTurnoverDto> AMOUNT_DESC =
		comparing(ExistingTurnoverDto::getAmount, nullsFirst(reverseOrder()));

	protected static final Comparator<ExistingTurnoverDto> AMOUNT_ASC =
		comparing(ExistingTurnoverDto::getAmount, nullsFirst(naturalOrder()));

	protected static final Comparator<MonthSummaryDto> MONTH_ASC =
		comparing(MonthSummaryDto::getMonth, nullsFirst(naturalOrder()));

	// -------------------
	// Multi-property comparators
	// -------------------
	protected static final Comparator<ExistingTurnoverDto> DATE_DESC_AND_ID_DESC =
		DATE_DESC.thenComparing(ExistingTurnoverDto::getId, nullsFirst(reverseOrder()));

	protected static final Comparator<ExistingTurnoverDto> AMOUNT_DESC_AND_ID_DESC =
		AMOUNT_DESC.thenComparing(ExistingTurnoverDto::getId, nullsFirst(reverseOrder()));

	protected static final Comparator<ExistingTurnoverDto> AMOUNT_ASC_AND_ID_ASC =
		AMOUNT_ASC.thenComparing(ExistingTurnoverDto::getId, nullsFirst(naturalOrder()));
}