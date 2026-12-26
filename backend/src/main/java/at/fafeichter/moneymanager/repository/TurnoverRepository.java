package at.fafeichter.moneymanager.repository;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverMonthSummaryEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverYearStatisticEntity;
import lombok.NonNull;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Repository
public interface TurnoverRepository extends GenericQueryRepository<TurnoverEntity, Integer> {

	/**
	 * Liefert alle Einnahmen.
	 *
	 * @param order Sortierung
	 * @return alle Einnahmen
	 */
	@Query("select t from TurnoverEntity t where t.amount > 0")
	List<TurnoverEntity> findAllIncomings(Sort order);

	/**
	 * Liefert alle Ausgaben.
	 *
	 * @param order Sortierung
	 * @return alle Ausgaben
	 */
	@Query("select t from TurnoverEntity t where t.amount < 0")
	List<TurnoverEntity> findAllOutgoings(Sort order);

	/**
	 * Liefert alle Umsätze eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung
	 * @return alle Umsätze eines Monats
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1")
	List<TurnoverEntity> findAllOfYear(@NonNull Integer year, Sort order);

	/**
	 * Liefert alle Umsätze eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung
	 * @return alle Umsätze eines Monats
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1 and month(t.date) = ?2")
	List<TurnoverEntity> findAllOfMonth(@NonNull Integer year, @NonNull Integer month, Sort order);

	/**
	 * Liefert alle Jahre, in denen es Umsätze gibt.
	 *
	 * @param order Sortierung
	 * @return alle Jahre, in denen es Umsätze gibt
	 */
	@Query("select distinct year(t.date) as year from TurnoverEntity t")
	List<Integer> findAllYears(Sort order);

	/**
	 * Liefert alle Monate eines Jahres, in denen es Umsätze gibt.
	 *
	 * @param year  Jahr
	 * @param order Sortierung
	 * @return alle Monate eines Jahres, in denen es Umsätze gibt
	 */
	@Query("select distinct month(t.date) as month from TurnoverEntity t  where year(t.date) = ?1")
	List<Integer> findAllMonthsOfYear(@NonNull Integer year, Sort order);

	/**
	 * Liefert alle Einnahmen eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung
	 * @return alle Einnahmen eines Monats
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1 and month(t.date) = ?2 and t.amount > 0")
	List<TurnoverEntity> findAllIncomingsOfMonth(@NonNull Integer year, @NonNull Integer month, Sort order);

	/**
	 * Liefert alle Ausgaben eines Monats.
	 *
	 * @param year  Jahr
	 * @param month Monat
	 * @param order Sortierung
	 * @return alle Ausgaben eines Monats
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1 and month(t.date) = ?2 and t.amount < 0")
	List<TurnoverEntity> findAllOutgoingsOfMonth(@NonNull Integer year, @NonNull Integer month, Sort order);

	/**
	 * Liefert die Summe aller Umsätze eines Monats.
	 *
	 * @param month Monat
	 * @param year  Jahr
	 * @return Summe aller Umsätze eines Monats
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where month(t.date) = ?1 and year(t.date) = ?2")
	Double findSumOfMonth(int month, Integer year);

	/**
	 * Liefert die Summe aller Einnahmen eines Monats.
	 *
	 * @param month Monat
	 * @param year  Jahr
	 * @return Summe aller Einnahmen eines Monats
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where month(t.date) = ?1 and year(t.date) = ?2 and t.amount > 0")
	Double findSumOfIncomingsOfMonth(int month, Integer year);

	/**
	 * Liefert die Summe aller Ausgaben eines Monats.
	 *
	 * @param month Monat
	 * @param year  Jahr
	 * @return Summe aller Ausgaben eines Monats
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where month(t.date) = ?1 and year(t.date) = ?2 and t.amount < 0")
	Double findSumOfOutgoingsOfMonth(int month, Integer year);

	/**
	 * Liefert alle Einnahmen eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung
	 * @return alle Einnahmen eines Jahres
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1 and t.amount > 0")
	List<TurnoverEntity> findAllIncomingsOfYear(@NonNull Integer year, Sort order);

	/**
	 * Liefert alle Ausgaben eines Jahres.
	 *
	 * @param year  Jahr
	 * @param order Sortierung
	 * @return alle Ausgaben eines Jahres
	 */
	@Query("select t from TurnoverEntity t where year(t.date) = ?1 and t.amount < 0")
	List<TurnoverEntity> findAllOutgoingsOfYear(@NonNull Integer year, Sort order);

	/**
	 * Liefert eine Übersicht über die Einnahmen und Ausgaben eines Jahres gruppiert nach Monat.
	 *
	 * @param year     Jahr
	 * @param tenantId Tenant-ID (nur wegen native Query notwendig manuell mitzugeben)
	 * @return Liste von {@link TurnoverMonthSummaryEntity}'s
	 * @see TurnoverEntity
	 */
	@Query(nativeQuery = true)
	List<TurnoverMonthSummaryEntity> findYearSummary(@NonNull Integer year, @NonNull String tenantId);

	/**
	 * Liefert die Statistik eines Jahres.
	 *
	 * @param year                 Jahr
	 * @param monthlyOutgoingsGoal Ziel für die maximalen Ausgaben eines Monats
	 * @param tenantId             Tenant-ID (nur wegen native Query notwendig manuell mitzugeben)
	 * @return Statistik eines Jahres
	 * @see TurnoverYearStatisticEntity
	 */
	@Query(nativeQuery = true)
	TurnoverYearStatisticEntity findYearStatistic(@NonNull Integer year, @NonNull Integer monthlyOutgoingsGoal,
												  @NonNull String tenantId);

	/**
	 * Liefert die Summe aller Umsätze.
	 *
	 * @param year Jahr
	 * @return Summe aller Einnahmen
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where year(t.date) = ?1")
	Double findSumOfYear(Integer year);

	/**
	 * Liefert die Summe aller Einnahmen eines Jahres.
	 *
	 * @param year Jahr
	 * @return Summe aller Einnahmen eines Jahres
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where year(t.date) = ?1 and t.amount > 0")
	Double findSumOfIncomingsOfYear(@NonNull Integer year);

	/**
	 * Liefert die Summe aller Ausgaben eines Jahres.
	 *
	 * @param year Jahr
	 * @return Summe aller Ausgaben eines Jahres
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where year(t.date) = ?1 and t.amount < 0")
	Double findSumOfOutgoingsOfYear(@NonNull Integer year);

	/**
	 * Liefert die Summe aller Umsätze.
	 *
	 * @return Summe aller Umsätze
	 */
	@Query("select sum(t.amount) from TurnoverEntity t")
	Double findSumOfTotal();

	/**
	 * Liefert die Summe aller Einnahmen.
	 *
	 * @return Summe aller Einnahmen
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where t.amount > 0")
	Double findTotalSumOfIncomings();

	/**
	 * Liefert die Summe aller Ausgaben.
	 *
	 * @return Summe aller Ausgaben
	 */
	@Query("select sum(t.amount) from TurnoverEntity t where t.amount < 0")
	Double findTotalSumOfOutgoings();

	/**
	 * Liefert das Datum des letzten Imports.
	 *
	 * @return Datum des letzten Imports
	 */
	@Query("select max(t.createdAt) from TurnoverEntity t")
	LocalDateTime findDateOfLastImport();
}