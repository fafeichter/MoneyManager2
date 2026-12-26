package at.fafeichter.moneymanager.turnovers.integration.turnovers;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;
import at.fafeichter.moneymanager.model.pdto.error.ErrorDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorsDto;
import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.MonthSummaryDto;
import at.fafeichter.moneymanager.model.pdto.turnover.YearStatisticDto;
import at.fafeichter.moneymanager.service.turnovers.SearchService;
import at.fafeichter.moneymanager.test.TestTenant;
import at.fafeichter.moneymanager.test.base.AuthenticationMethod;
import at.fafeichter.moneymanager.turnovers.base.AbstractBaseTurnoversIntegrationTest;
import lombok.NonNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import tools.jackson.core.type.TypeReference;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.Comparator;
import java.util.List;

import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder.*;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder.BY_MONTH_ASC;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder.BY_YEAR_ASC;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.INCOMING;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.OUTGOING;
import static at.fafeichter.moneymanager.util.CollectionConversationUtils.extractField;
import static java.time.Month.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@Sql({"/sql/truncate-tables.sql", "/sql/insert-turnovers.sql"})
@DisplayName("Turnovers Search REST API")
public class SearchRestApiIntegrationTest extends AbstractBaseTurnoversIntegrationTest {

	@Autowired
	private SearchService searchService;

	@Test
	@DisplayName("Find Turnover by ID")
	public void testFindById() throws Exception {
		Integer id = searchService.findAll(null, null).getFirst().getId();

		ExistingTurnoverDto turnover = performGetRequest(
			String.format("/api/v1/turnovers/%d", id),
			OK,
			new TypeReference<>() {
			}
		);

		isIdEqualTo(turnover, id);
	}

	@Test
	@DisplayName("Find Turnover by ID from other Tenant")
	public void testFindByIdFromOtherTenant() throws Exception {
		switchTenant(TestTenant.OTHER);
		Integer id = searchService.findAll(null, null).getFirst().getId();

		ExistingTurnoverDto turnover = performGetRequest(
			String.format("/api/v1/turnovers/%d", id),
			OK,
			new TypeReference<>() {
			}
		);

		isIdEqualTo(turnover, id);
	}

	@Test
	@DisplayName("Find Turnover by ID from other Tenant")
	public void testFindByIdFromOtherTenantUnauthorized() throws Exception {
		Integer id = searchService.findAll(null, null).getFirst().getId();
		switchTenant(TestTenant.OTHER);

		ErrorsDto errors = performGetRequest(
			String.format("/api/v1/turnovers/%d", id),
			NOT_FOUND,
			new TypeReference<>() {
			}
		);

		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		assertThat(fieldErrors).hasSize(errors.getSize());

		List<String> fields = extractField(fieldErrors, ErrorDto::getField);
		List<String> messages = extractField(fieldErrors, ErrorDto::getMessage);

		assertThat(fields).containsExactlyInAnyOrder("id");
		assertThat(messages).containsExactlyInAnyOrder(
			String.format("turnover #%d was not found", id)
		);
	}

	@Test
	@DisplayName("Find Turnover by ID without Jwt")
	public void testFindByIdNoJwt() throws Exception {
		Integer id = searchService.findAll(null, null).getFirst().getId();

		performGetRequest(
			String.format("/api/v1/turnovers/%d", id),
			AuthenticationMethod.NO_AUTH,
			UNAUTHORIZED,
			new TypeReference<Void>() {
			}
		);
	}

	@Test
	@DisplayName("Find all Turnovers")
	public void testFindAll() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			"/api/v1/turnovers",
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 14);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Turnovers Unauthorized")
	public void testFindAllUnauthorized() throws Exception {
		switchTenant(TestTenant.NONE);
		performGetRequest(
			"/api/v1/turnovers",
			UNAUTHORIZED,
			new TypeReference<Void>() {
			}
		);
	}

	@Test
	@DisplayName("Find all Turnovers order by Amount DESC")
	public void testFindAllOrderByAmountDesc() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers?order=%s", BY_AMOUNT_DESC_AND_ID_DESC),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 14);
		isInOrder(turnovers, AMOUNT_DESC_AND_ID_DESC);
	}

	@Test
	@DisplayName("Find all Incomings")
	public void testFindAllIncomings() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers?type=%s", INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 7);
		isInOrder(turnovers, DATE_DESC);
		isTypeEqualTo(turnovers, INCOMING);
	}

	@Test
	@DisplayName("Find all Incomings order by Amount ASC")
	public void testFindAllIncomingsOrderByAmountAsc() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers?type=%s&order=%s", INCOMING, BY_AMOUNT_ASC_AND_ID_ASC),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 7);
		isInOrder(turnovers, AMOUNT_ASC_AND_ID_ASC);
		isTypeEqualTo(turnovers, INCOMING);
	}

	@Test
	@DisplayName("Find all Outgoings")
	public void testFindAllOutgoings() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers?type=%s", OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 7);
		isInOrder(turnovers, DATE_DESC);
		isTypeEqualTo(turnovers, OUTGOING);
	}

	@Test
	@DisplayName("Find all Turnovers of Year")
	public void testFindAllOfYear() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/year?year=%d", TWO_K_18),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 4);
		isYearEqualTo(turnovers, TWO_K_18);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Incomings of Year")
	public void testFindAllIncomingsOfYear() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/year?year=%d&type=%s", TWO_K_19, INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 3);
		isYearEqualTo(turnovers, TWO_K_19);
		isTypeEqualTo(turnovers, INCOMING);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Incomings of Year order by Amount DESC")
	public void testFindAllIncomingsOfYearOrderByAmountDesc() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/year?year=%d&type=%s&order=%s",
				TWO_K_19,
				INCOMING,
				BY_AMOUNT_DESC_AND_ID_DESC),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 3);
		isYearEqualTo(turnovers, TWO_K_19);
		isTypeEqualTo(turnovers, INCOMING);
		isInOrder(turnovers, AMOUNT_DESC_AND_ID_DESC);
	}

	@Test
	@DisplayName("Find all Incomings of Year order by Amount ASC")
	public void testFindAllIncomingsOfYearOrderByAmountAsc() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/year?year=%d&type=%s&order=%s",
				TWO_K_19,
				INCOMING,
				BY_AMOUNT_ASC_AND_ID_ASC),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 3);
		isYearEqualTo(turnovers, TWO_K_19);
		isTypeEqualTo(turnovers, INCOMING);
		isInOrder(turnovers, AMOUNT_ASC_AND_ID_ASC);
	}

	@Test
	@DisplayName("Find all Outgoings of Year")
	public void testFindAllOutgoingsOfYear() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/year?year=%d&type=%s", TWO_K_19, OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 2);
		isYearEqualTo(turnovers, TWO_K_19);
		isTypeEqualTo(turnovers, OUTGOING);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Turnovers of Month")
	public void testFindAllOfMonth() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/month?year=%d&month=%d", TWO_K_18, NOVEMBER.getValue()),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 4);
		isYearAndMonthEqualTo(turnovers, 2018, NOVEMBER);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Incomings of Month")
	public void testFindAllIncomingsOfMonth() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/month?year=%d&month=%d&type=%s",
				TWO_K_19,
				DECEMBER.getValue(),
				INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 2);
		isYearAndMonthEqualTo(turnovers, 2019, DECEMBER);
		isInOrder(turnovers, DATE_DESC);
	}

	@Test
	@DisplayName("Find all Outgoings of Month")
	public void testFindAllOutgoingsOfMonth() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/month?year=%d&month=%d&type=%s",
				TWO_K_19,
				DECEMBER.getValue(),
				OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 2);
		isYearAndMonthEqualTo(turnovers, 2019, DECEMBER);
		isInOrder(turnovers, AMOUNT_ASC);
	}

	@Test
	@DisplayName("Find all Outgoings of Month order by Date ASC")
	public void testFindAllOutgoingsOfMonthOrderByDateAsc() throws Exception {
		List<ExistingTurnoverDto> turnovers = performGetRequest(
			String.format("/api/v1/turnovers/month?year=%d&month=%d&type=%s&order=%s",
				TWO_K_19,
				DECEMBER.getValue(),
				OUTGOING,
				BY_DATE_DESC_AND_ID_DESC),
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(turnovers, 2);
		isYearAndMonthEqualTo(turnovers, 2019, DECEMBER);
		isInOrder(turnovers, DATE_DESC_AND_ID_DESC);
	}

	@Test
	@DisplayName("Find Sum of Month")
	public void testFindSumOfOfMonth() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/month/sum?month=%d&year=%d",
				DECEMBER.getValue(),
				TWO_K_19),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(-322.98);

		performGetRequest(
			String.format("/api/v1/turnovers/month/sum?month=%d&year=%d",
				MARCH.getValue(),
				TWO_K_19),
			OK,
			null
		);
	}

	@Test
	@DisplayName("Find Sum of Incomings of Month")
	public void testFindSumOfIncomingsOfMonth() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/month/sum?month=%d&year=%d&type=%s",
				DECEMBER.getValue(),
				TWO_K_19,
				INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(20.2);
	}

	@Test
	@DisplayName("Find Sum of Outgoings of Month")
	public void testFindSumOfOutgoingsOfMonth() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/month/sum?month=%d&year=%d&type=%s",
				DECEMBER.getValue(),
				TWO_K_19,
				OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(-343.18);
	}

	@Test
	@DisplayName("Find all Years")
	public void testFindAllYears() throws Exception {
		List<Integer> years = performGetRequest(
			"/api/v1/turnovers/years",
			OK,
			new TypeReference<>() {
			}
		);

		isListSizeEqualTo(years, 6);
		isDuplicateFree(years);
		isInOrder(years, Comparator.reverseOrder());
	}

	@Test
	@DisplayName("Find all Years order by Year ASC")
	public void testFindAllYearsOrderByYearAsc() throws Exception {
		List<Integer> years = performGetRequest(
			String.format("/api/v1/turnovers/years?order=%s", BY_YEAR_ASC),
			OK,
			new TypeReference<>() {
			}
		);

		isListSizeEqualTo(years, 6);
		isDuplicateFree(years);
		isInOrder(years, Comparator.naturalOrder());
	}

	@Test
	@DisplayName("Find all Months of Year")
	public void testFindAllMonthsOfYear() throws Exception {
		List<Integer> months = performGetRequest(
			String.format("/api/v1/turnovers/months?year=%d", TWO_K_19),
			OK,
			new TypeReference<>() {
			}
		);

		isListSizeEqualTo(months, 2);
		isDuplicateFree(months);
		isInOrder(months, Comparator.reverseOrder());
	}

	@Test
	@DisplayName("Find all Months of Year order by Month ASC")
	public void testFindAllMonthsOfYearOrderByMonthAsc() throws Exception {
		List<Integer> months = performGetRequest(
			String.format("/api/v1/turnovers/months?year=%d&order=%s",
				TWO_K_19,
				BY_MONTH_ASC),
			OK,
			new TypeReference<>() {
			}
		);

		isListSizeEqualTo(months, 2);
		isDuplicateFree(months);
		isInOrder(months, Comparator.naturalOrder());
	}

	@Test
	@DisplayName("Find Summary of Year")
	public void testFindYearSummary() throws Exception {
		List<MonthSummaryDto> summary = performGetRequest(
			String.format("/api/v1/turnovers/year/summary?year=%d",
				TWO_K_19),
			OK,
			new TypeReference<>() {
			}
		);

		isListSizeEqualTo(summary, 2);
		isYearSummaryInOrder(summary, MONTH_ASC);

		MonthSummaryDto january = summary.getFirst();
		assertThat(january.getMonth()).isEqualTo(JANUARY.getValue());
		assertThat(january.getIncoming()).isEqualTo(1851.27);
		assertThat(january.getOutgoing()).isEqualTo(0.0);

		MonthSummaryDto december = summary.get(1);
		assertThat(december.getMonth()).isEqualTo(DECEMBER.getValue());
		assertThat(december.getIncoming()).isEqualTo(20.2);
		assertThat(december.getOutgoing()).isEqualTo(-343.18);
	}

	@Test
	@DisplayName("Find Statistic of Year with Profit")
	public void testFindYearStatisticWithProfit() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_19),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(statistic).isNotNull();
		assertThat(statistic.getAvgOutgoingsPerMonth()).isEqualTo(-171.59);
		assertThat(statistic.getAvgOutgoingsPercentageDiffToMonthlyGoal()).isEqualTo(-80.93);
		assertThat(statistic.getAvgCountOutgoingsPerMonth()).isEqualTo(1.0);
		assertThat(statistic.getAvgIncomingsPerMonth()).isEqualTo(935.74);
		assertThat(statistic.getCountTurnovers()).isEqualTo(5);
		assertThat(statistic.getAvgProfitPerMonth()).isEqualTo(764.15);
		assertThat(statistic.getMonthlyOutgoingsGoal()).isEqualTo(900);
	}

	@Test
	@DisplayName("Find Statistic of Year with no Profit")
	public void testFindYearStatisticWithNoProfit() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_18),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(statistic).isNotNull();
		assertThat(statistic.getAvgOutgoingsPerMonth()).isEqualTo(-3482.5);
		assertThat(statistic.getAvgOutgoingsPercentageDiffToMonthlyGoal()).isEqualTo(286.94);
		assertThat(statistic.getAvgCountOutgoingsPerMonth()).isEqualTo(2.0);
		assertThat(statistic.getAvgIncomingsPerMonth()).isEqualTo(214.99);
		assertThat(statistic.getCountTurnovers()).isEqualTo(4);
		assertThat(statistic.getAvgProfitPerMonth()).isEqualTo(-3267.51);
		assertThat(statistic.getMonthlyOutgoingsGoal()).isEqualTo(900);
	}

	@Test
	@DisplayName("Find Statistic of Year with no Incomings")
	public void testFindYearStatisticWithNoIncomings() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_20),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(statistic).isNotNull();
		assertThat(statistic.getAvgOutgoingsPerMonth()).isEqualTo(-900.01);
		assertThat(statistic.getAvgOutgoingsPercentageDiffToMonthlyGoal()).isEqualTo(0.0);
		assertThat(statistic.getAvgCountOutgoingsPerMonth()).isEqualTo(1.0);
		assertThat(statistic.getAvgIncomingsPerMonth()).isEqualTo(0.0);
		assertThat(statistic.getCountTurnovers()).isEqualTo(1);
		assertThat(statistic.getAvgProfitPerMonth()).isEqualTo(-900.01);
		assertThat(statistic.getMonthlyOutgoingsGoal()).isEqualTo(900);
	}

	@Test
	@DisplayName("Find Statistic of Year with no Outgoings")
	public void testFindYearStatisticWithNoOutgoings() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_21),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(statistic).isNotNull();
		assertThat(statistic.getAvgOutgoingsPerMonth()).isEqualTo(0.0);
		assertThat(statistic.getAvgOutgoingsPercentageDiffToMonthlyGoal()).isEqualTo(-100.0);
		assertThat(statistic.getAvgCountOutgoingsPerMonth()).isEqualTo(0.0);
		assertThat(statistic.getAvgIncomingsPerMonth()).isEqualTo(1073.23);
		assertThat(statistic.getCountTurnovers()).isEqualTo(1);
		assertThat(statistic.getAvgProfitPerMonth()).isEqualTo(1073.23);
		assertThat(statistic.getMonthlyOutgoingsGoal()).isEqualTo(900);
	}

	@Test
	@DisplayName("Find Statistic of Year with no Turnovers")
	public void testFindYearStatisticOfYearWithNoTurnovers() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_99),
			OK,
			null
		);

		assertThat(statistic).isNull();
	}

	@Test
	@DisplayName("Find Statistic of Year with perfect Balance in percentage Difference to Goal and Profit")
	public void testFindYearStatisticWithPerfectBalanceInDiffToGoalAndProfit() throws Exception {
		YearStatisticDto statistic = performGetRequest(
			String.format("/api/v1/turnovers/year/statistic?year=%d",
				TWO_K_22),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(statistic).isNotNull();
		assertThat(statistic.getAvgOutgoingsPerMonth()).isEqualTo(-900.0);
		assertThat(statistic.getAvgOutgoingsPercentageDiffToMonthlyGoal()).isEqualTo(0.0);
		assertThat(statistic.getAvgCountOutgoingsPerMonth()).isEqualTo(1.0);
		assertThat(statistic.getAvgIncomingsPerMonth()).isEqualTo(900.0);
		assertThat(statistic.getCountTurnovers()).isEqualTo(2);
		assertThat(statistic.getAvgProfitPerMonth()).isEqualTo(0.0);
		assertThat(statistic.getMonthlyOutgoingsGoal()).isEqualTo(900);
	}

	@Test
	@DisplayName("Find Sum of Year")
	public void testFindSumOfYear() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/year/sum?year=%d",
				TWO_K_19),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(1528.29);
	}

	@Test
	@DisplayName("Find Sum of Incomings of Year")
	public void testFindSumOfIncomingsOfYear() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/year/sum?year=%d&type=%s",
				TWO_K_19,
				INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(1871.47);
	}

	@Test
	@DisplayName("Find Sum of Outgoings of Year")
	public void testFindSumOfOutgoingsOfYear() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/year/sum?year=%d&type=%s",
				TWO_K_19,
				OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(-343.18);
	}

	@Test
	@DisplayName("Find total Sum")
	public void testFindTotalSum() throws Exception {
		Double sum = performGetRequest(
			"/api/v1/turnovers/sum",
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(-1568.1);
	}

	@Test
	@DisplayName("Find total Sum of Incomings")
	public void testFindTotalSumOfIncomings() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/sum?type=%s", INCOMING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(4059.69);
	}

	@Test
	@DisplayName("Find total Sum of Outgoings")
	public void testFindTotalSumOfOutgoings() throws Exception {
		Double sum = performGetRequest(
			String.format("/api/v1/turnovers/sum?type=%s", OUTGOING),
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(sum).isEqualTo(-5627.79);
	}

	@Test
	@DisplayName("Find Date of last Import")
	public void testFindDateOfLastImport() throws Exception {
		LocalDateTime dateOfLastImport = performGetRequest(
			"/api/v1/turnovers/dateOfLastImport",
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(dateOfLastImport).isEqualTo(LocalDateTime.of(2021, 1, 1, 22, 1, 6));
	}

	/**
	 * Prüft, ob das Jahr der angegebenen Umsätze dem angegebenen Jahr entspricht.
	 *
	 * @param turnovers Umsätze
	 * @param year      Jahr
	 */
	private void isYearEqualTo(@NonNull List<ExistingTurnoverDto> turnovers, @NonNull Integer year) {
		turnovers.forEach(turnover -> assertThat(turnover.getDate().getYear()).isEqualTo(year));
	}

	/**
	 * Prüft, ob das Jahr und Monat der angegebenen Umsätze dem angegebenen Jahr und Monat entspricht.
	 *
	 * @param turnovers Umsätze
	 * @param year      Jahr
	 * @param month     Monat
	 */
	private void isYearAndMonthEqualTo(@NonNull List<ExistingTurnoverDto> turnovers, @NonNull Integer year, @NonNull Month month) {
		turnovers.forEach(turnover -> {
			assertThat(turnover.getDate().getYear()).isEqualTo(year);
			assertThat(turnover.getDate().getMonth()).isEqualTo(month);
		});
	}

	/**
	 * Prüft, ob der Typ der angegebenen Umsätze dem angegebenen {@link TurnoverType} entspricht.
	 *
	 * @param turnovers Umsätze
	 * @param type      Typ
	 */
	private void isTypeEqualTo(@NonNull List<ExistingTurnoverDto> turnovers, @NonNull TurnoverType type) {
		turnovers.forEach(turnover -> {
			if (INCOMING.equals(type)) {
				assertThat(turnover.getAmount()).isGreaterThan(0);
			} else if (OUTGOING.equals(type)) {
				assertThat(turnover.getAmount()).isLessThan(0);
			}
		});
	}


	/**
	 * Prüft, ob die Reihenfolge der angegebenen Übersicht über die Einnahmen und Ausgaben eines Jahres der angegebenen
	 * Reihenfolge entspricht.
	 *
	 * @param yearSummary Übersicht über die Einnahmen und Ausgaben eines Jahres
	 * @param comparator  Vergleichs-Funktion
	 */
	private void isYearSummaryInOrder(@NonNull List<MonthSummaryDto> yearSummary,
									  @NonNull Comparator<MonthSummaryDto> comparator) {
		assertThat(yearSummary).isSortedAccordingTo(comparator);
	}
}