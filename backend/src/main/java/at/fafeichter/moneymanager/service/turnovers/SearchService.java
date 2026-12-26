package at.fafeichter.moneymanager.service.turnovers;

import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverMonthSummaryEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverYearStatisticEntity;
import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import at.fafeichter.moneymanager.repository.TurnoverRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.Year;
import java.util.List;

import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder.*;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder.BY_MONTH_DESC;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder.BY_YEAR_DESC;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.INCOMING;
import static at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType.OUTGOING;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("TurnoversSearchService")
@RequiredArgsConstructor
public class SearchService {

	private final TurnoverRepository turnoverRepository;
	private final TenantContextAware tenantContext;

	/**
	 * Liefert alle Umsätze.
	 *
	 * @param type  Typ (optional)
	 * @param order Sortierung (optional)
	 * @return alle Umsätze
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAll(TurnoverType type, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_DATE_DESC_AND_ID_DESC.getSort();

		List<TurnoverEntity> all = null;

		if (type == null) {
			all = turnoverRepository.findAll(appliedOrder);
		} else {
			if (INCOMING.equals(type)) {
				all = turnoverRepository.findAllIncomings(appliedOrder);
			} else if (OUTGOING.equals(type)) {
				all = turnoverRepository.findAllOutgoings(appliedOrder);
			}
		}

		return all;
	}

	/**
	 * Liefert einen Umsatz mit einer bestimmten ID.
	 *
	 * @param id ID des Umsatzes
	 * @return Umsatz mit einer bestimmten ID
	 */
	public TurnoverEntity findById(@NonNull Integer id) {
		return turnoverRepository.findById(id).orElse(null);
	}

	/**
	 * Liefert alle Umsätze eines Jahres.
	 *
	 * @param year  Jahr
	 * @param type  Typ (optional)
	 * @param order Sortierung (optional)
	 * @return alle Umsätze eines Jahres
	 * @see TurnoverType
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOfYear(@NonNull Integer year, TurnoverType type, TurnoverExtendedOrder order) {
		List<TurnoverEntity> allOfYear = null;

		if (type == null) {
			allOfYear = findAllOfYear(year, order);
		} else {
			if (INCOMING.equals(type)) {
				allOfYear = findAllIncomingsOfYear(year, order);
			} else if (OUTGOING.equals(type)) {
				allOfYear = findAllOutgoingsOfYear(year, order);
			}
		}

		return allOfYear;
	}

	/**
	 * Liefert alle Umsätze eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param type  Typ (optional)
	 * @param order Sortierung (optional)
	 * @return alle Umsätze eines Monats
	 * @see TurnoverType
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOfMonth(@NonNull Integer year, @NonNull Month month, TurnoverType type, TurnoverExtendedOrder order) {
		List<TurnoverEntity> allOfMonth = null;

		if (type == null) {
			allOfMonth = findAllOfMonth(year, month, order);
		} else {
			if (INCOMING.equals(type)) {
				allOfMonth = findAllIncomingsOfMonth(year, month, order);
			} else if (OUTGOING.equals(type)) {
				allOfMonth = findAllOutgoingsOfMonth(year, month, order);
			}
		}

		return allOfMonth;
	}

	/**
	 * Liefert alle Jahre, in denen es Umsätze gibt.
	 *
	 * @param order Sortierung (optional)
	 * @return alle Jahre, in denen es Umsätze gibt
	 * @see TurnoverOrder
	 */
	public List<Integer> findAllYears(TurnoverOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_YEAR_DESC.getSort();

		return turnoverRepository.findAllYears(appliedOrder);
	}

	/**
	 * Liefert alle Monate eines Jahres, in denen es Umsätze gibt.
	 *
	 * @param year  Jahr
	 * @param order Sortierung (optional)
	 * @return alle Monate eines Jahres, in denen es Umsätze gibt
	 * @see TurnoverOrder
	 */
	public List<Integer> findAllMonthsOfYear(@NonNull Integer year, TurnoverOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_MONTH_DESC.getSort();

		return turnoverRepository.findAllMonthsOfYear(year, appliedOrder);
	}

	/**
	 * Liefert alle Umsätze eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung (optional)
	 * @return alle Umsätze eines Monats
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOfMonth(@NonNull Integer year, @NonNull Month month, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_DATE_DESC_AND_ID_DESC.getSort();

		return turnoverRepository.findAllOfMonth(year, month.getValue(), appliedOrder);
	}

	/**
	 * Liefert die Summe aller Umsätze eines Monats.
	 *
	 * @param month Monat
	 * @param year  Jahr
	 * @param type  optionaler Typ
	 * @return Summe aller Umsätze eines Monats
	 */
	public Double findSumOfMonth(@NonNull Month month, @NonNull Year year, TurnoverType type) {
		Double sum = null;

		if (type == null) {
			sum = turnoverRepository.findSumOfMonth(month.getValue(), year.getValue());
		} else if (INCOMING.equals(type)) {
			sum = turnoverRepository.findSumOfIncomingsOfMonth(month.getValue(), year.getValue());
		} else if (OUTGOING.equals(type)) {
			sum = turnoverRepository.findSumOfOutgoingsOfMonth(month.getValue(), year.getValue());
		}

		return sum;
	}

	/**
	 * Liefert alle Einnahmen eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung (optional)
	 * @return alle Einnahmen eines Monats
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllIncomingsOfMonth(@NonNull Integer year, @NonNull Month month, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_AMOUNT_DESC_AND_ID_DESC.getSort();

		return turnoverRepository.findAllIncomingsOfMonth(year, month.getValue(), appliedOrder);
	}

	/**
	 * Liefert alle Ausgaben eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung (optional)
	 * @return alle Ausgaben eines Monats
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOutgoingsOfMonth(@NonNull Integer year, @NonNull Month month, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_AMOUNT_ASC_AND_ID_ASC.getSort();

		return turnoverRepository.findAllOutgoingsOfMonth(year, month.getValue(), appliedOrder);
	}

	/**
	 * Liefert alle Umsätze eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung (optional)
	 * @return alle Umsätze eines Monats
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOfYear(@NonNull Integer year, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_DATE_DESC_AND_ID_DESC.getSort();

		return turnoverRepository.findAllOfYear(year, appliedOrder);
	}

	/**
	 * Liefert alle Einnahmen eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung (optional)
	 * @return alle Einnahmen eines Jahres
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllIncomingsOfYear(@NonNull Integer year, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_DATE_DESC_AND_ID_DESC.getSort();

		return turnoverRepository.findAllIncomingsOfYear(year, appliedOrder);
	}

	/**
	 * Liefert alle Ausgaben eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung (optional)
	 * @return alle Ausgaben eines Jahres
	 * @see TurnoverExtendedOrder
	 */
	public List<TurnoverEntity> findAllOutgoingsOfYear(@NonNull Integer year, TurnoverExtendedOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_DATE_DESC_AND_ID_DESC.getSort();

		return turnoverRepository.findAllOutgoingsOfYear(year, appliedOrder);
	}

	/**
	 * Liefert eine Übersicht über die Einnahmen und Ausgaben eines Jahres gruppiert nach Monat.
	 *
	 * @param year Jahr
	 * @return Liste von {@link TurnoverMonthSummaryEntity}'s
	 */
	public List<TurnoverMonthSummaryEntity> findYearSummary(@NonNull Integer year) {
		return turnoverRepository.findYearSummary(year, tenantContext.getTenantId());
	}

	/**
	 * Liefert die Statistik eines Jahres.
	 *
	 * @param year                 Jahr
	 * @param monthlyOutgoingsGoal Ziel für die maximalen Ausgaben eines Monats
	 * @return Statistik eines Jahres, falls es im angegebenen Jahr keine Umsätze gibt, dann {@code null}
	 */
	public TurnoverYearStatisticEntity findYearStatistic(@NonNull Integer year, @NonNull Integer monthlyOutgoingsGoal) {
		return findAllYears(null).contains(year) ? turnoverRepository.findYearStatistic(year, monthlyOutgoingsGoal,
			tenantContext.getTenantId()) : null;
	}

	/**
	 * Liefert die Summe aller Umsätze eines Jahres.
	 *
	 * @param year Jahr
	 * @param type optionaler Typ
	 * @return Summe aller Umsätze eines Jahres
	 */
	public Double findSumOfYear(@NonNull Year year, TurnoverType type) {
		Double sum = null;

		if (type == null) {
			sum = turnoverRepository.findSumOfYear(year.getValue());
		} else if (INCOMING.equals(type)) {
			sum = turnoverRepository.findSumOfIncomingsOfYear(year.getValue());

		} else if (OUTGOING.equals(type)) {
			sum = turnoverRepository.findSumOfOutgoingsOfYear(year.getValue());
		}

		return sum;
	}

	/**
	 * Liefert die Summe aller Umsätze.
	 *
	 * @param type Typ
	 * @return Summe aller Umsätze
	 */
	public Double findSumOfTotal(TurnoverType type) {
		Double sum = null;

		if (type == null) {
			sum = turnoverRepository.findSumOfTotal();
		} else if (INCOMING.equals(type)) {
			sum = turnoverRepository.findTotalSumOfIncomings();

		} else if (OUTGOING.equals(type)) {
			sum = turnoverRepository.findTotalSumOfOutgoings();
		}

		return sum;
	}

	/**
	 * Liefert das Datum des letzten Imports.
	 *
	 * @return Datum des letzten Imports
	 */
	public LocalDateTime findDateOfLastImport() {
		return turnoverRepository.findDateOfLastImport();
	}
}