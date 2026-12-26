package at.fafeichter.moneymanager.controller.turnovers;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;
import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.MonthSummaryDto;
import at.fafeichter.moneymanager.model.pdto.turnover.YearStatisticDto;
import at.fafeichter.moneymanager.service.turnovers.MapperService;
import at.fafeichter.moneymanager.service.turnovers.SearchService;
import at.fafeichter.moneymanager.validation.TurnoverId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.Year;
import java.util.List;

import static org.springframework.http.HttpStatus.OK;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@RestController("TurnoversSearchController")
@RequestMapping("/api/v1")
@Validated
public class SearchController {

	private final SearchService searchService;

	private final MapperService mapperService;

	private final Integer monthlyOutgoingsGoal;

	public SearchController(SearchService searchService, MapperService mapperService,
							@Value("${turnovers.outgoings.month.goal}") Integer monthlyOutgoingsGoal) {
		this.searchService = searchService;
		this.mapperService = mapperService;
		this.monthlyOutgoingsGoal = monthlyOutgoingsGoal;
	}

	/**
	 * Liefert alle Umsätze.
	 *
	 * @param type  Typ
	 * @param order Sortierung
	 * @return Liste von {@link ExistingTurnoverDto}'s
	 * @see TurnoverType
	 * @see TurnoverExtendedOrder
	 */
	@GetMapping(path = "/turnovers")
	public List<ExistingTurnoverDto> findAll(@RequestParam(required = false) TurnoverType type,
											 @RequestParam(required = false) TurnoverExtendedOrder order) {
		return mapperService.mapAll(searchService.findAll(type, order));
	}

	/**
	 * Liefert einen Umsatz mit einer bestimmten ID.
	 *
	 * @param id ID des Umsatzes
	 * @return {@link ResponseEntity}
	 */
	@GetMapping(path = "/turnovers/{id}")
	public ResponseEntity<ExistingTurnoverDto> findById(@PathVariable @TurnoverId Integer id) {
		return new ResponseEntity<>(mapperService.map(searchService.findById(id)), OK);
	}

	/**
	 * Liefert alle Umsätze eines Jahres.
	 *
	 * @param year  Jahr
	 * @param type  Typ
	 * @param order Sortierung
	 * @return Liste von {@link ExistingTurnoverDto}'s
	 * @see TurnoverType
	 * @see TurnoverExtendedOrder
	 */
	@GetMapping(path = "/turnovers/year")
	public List<ExistingTurnoverDto> findAllOfYear(@RequestParam Integer year,
												   @RequestParam(required = false) TurnoverType type,
												   @RequestParam(required = false) TurnoverExtendedOrder order) {
		return mapperService.mapAll(searchService.findAllOfYear(year, type, order));
	}

	/**
	 * Liefert alle Umsätze eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param type  Typ
	 * @param order Sortierung
	 * @return Liste von {@link ExistingTurnoverDto}'s
	 * @see TurnoverType
	 * @see TurnoverExtendedOrder
	 */
	@GetMapping(path = "/turnovers/month")
	public List<ExistingTurnoverDto> findAllOfMonth(@RequestParam Integer year,
													@RequestParam Month month,
													@RequestParam(required = false) TurnoverType type,
													@RequestParam(required = false) TurnoverExtendedOrder order) {
		return mapperService.mapAll(searchService.findAllOfMonth(year, month, type, order));
	}

	/**
	 * Liefert die Summe aller Umsätze eines Monats.
	 *
	 * @param month Monat
	 * @param year  Jahr
	 * @param type  optionaler Typ
	 * @return Summe aller Umsätze eines Monats
	 */
	@GetMapping(path = "/turnovers/month/sum")
	public Double findSumOfMonth(@RequestParam Month month, @RequestParam Year year, @RequestParam(required = false) TurnoverType type) {
		return searchService.findSumOfMonth(month, year, type);
	}

	/**
	 * Liefert eine Übersicht über die Einnahmen und Ausgaben eines Jahres gruppiert nach Monat.
	 *
	 * @param year Jahr
	 * @return Liste von {@link MonthSummaryDto}'s
	 */
	@GetMapping(path = "/turnovers/year/summary")
	public List<MonthSummaryDto> findYearSummary(@RequestParam Integer year) {
		return mapperService.mapAllMonthSummaries(searchService.findYearSummary(year));
	}

	/**
	 * Liefert die Statistik eines Jahres.
	 * <p>
	 * Anmerkung: Liefert {@code null}, falls es in dem angegebenen Jahr keine Umsätze gibt.
	 *
	 * @param year Jahr
	 * @return {@link YearStatisticDto}
	 */
	@GetMapping(path = "/turnovers/year/statistic")
	public YearStatisticDto findYearStatistic(@RequestParam Integer year) {
		return mapperService.mapYearStatistic(searchService.findYearStatistic(year, monthlyOutgoingsGoal), monthlyOutgoingsGoal);
	}

	/**
	 * Liefert alle Jahre, in denen es Umsätze gibt.
	 *
	 * @param order Sortierung
	 * @return Liste von Jahren (als {@link Integer}-Werte)
	 * @see TurnoverOrder
	 */
	@GetMapping(path = "/turnovers/years")
	public List<Integer> findAllYears(@RequestParam(required = false) TurnoverOrder order) {
		return searchService.findAllYears(order);
	}

	/**
	 * Liefert alle Monate eines Jahres, in denen es Umsätze gibt.
	 *
	 * @param year  Jahr
	 * @param order Sortierung
	 * @return Liste von Monaten (als {@link Integer}-Werte)
	 * @see TurnoverOrder
	 */
	@GetMapping(path = "/turnovers/months")
	public List<Integer> findAllMonthsOfYear(@RequestParam Integer year,
											 @RequestParam(required = false) TurnoverOrder order) {
		return searchService.findAllMonthsOfYear(year, order);
	}

	/**
	 * Liefert die Summe aller Umsätze eines Jahres.
	 *
	 * @param year Jahr
	 * @param type optionaler Typ
	 * @return Summe aller Umsätze eines Jahres
	 */
	@GetMapping(path = "/turnovers/year/sum")
	public Double findSumOfYear(@RequestParam Year year, @RequestParam(required = false) TurnoverType type) {
		return searchService.findSumOfYear(year, type);
	}

	/**
	 * Liefert die Summe aller Umsätze.
	 *
	 * @param type optionaler Typ
	 * @return Summe aller Umsätze
	 */
	@GetMapping(path = "/turnovers/sum")
	public Double findSumOfTotal(@RequestParam(required = false) TurnoverType type) {
		return searchService.findSumOfTotal(type);
	}

	/**
	 * Liefert das Datum des letzten Imports.
	 *
	 * @return Datum des letzten Imports
	 */
	@GetMapping(path = "/turnovers/dateOfLastImport")
	public LocalDateTime findDateOfLastImport() {
		return searchService.findDateOfLastImport();
	}
}