package at.fafeichter.moneymanager.model.jpa;

import at.fafeichter.moneymanager.service.turnovers.DescriptionPreInsertUpdateListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;

import static jakarta.persistence.GenerationType.IDENTITY;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
@Entity
@Table(name = "TURNOVERS")
@SqlResultSetMappings({
	@SqlResultSetMapping(
		name = "TurnoverYearSummaryResult",
		classes = {
			@ConstructorResult(
				targetClass = TurnoverMonthSummaryEntity.class,
				columns = {
					@ColumnResult(name = "month", type = Integer.class),
					@ColumnResult(name = "incoming", type = Double.class),
					@ColumnResult(name = "outgoing", type = Double.class)})}),
	@SqlResultSetMapping(
		name = "TurnoverYearStatisticResult",
		classes = {
			@ConstructorResult(
				targetClass = TurnoverYearStatisticEntity.class,
				columns = {
					@ColumnResult(name = "avgOutgoingsPerMonth", type = Double.class),
					@ColumnResult(name = "avgOutgoingsPercentageDiffToMonthlyGoal", type = Double.class),
					@ColumnResult(name = "avgCountOutgoingsPerMonth", type = Double.class),
					@ColumnResult(name = "avgIncomingsPerMonth", type = Double.class),
					@ColumnResult(name = "countTurnovers", type = Integer.class),
					@ColumnResult(name = "avgProfitPerMonth", type = Double.class)})})
})
@NamedNativeQueries({
	@NamedNativeQuery(
		name = "TurnoverEntity.findYearSummary",
		query =
			"""
				SELECT month,
				       COALESCE(MAX(CASE WHEN sum > 0 THEN sum END), 0) incoming,
				       COALESCE(MAX(CASE WHEN sum < 0 THEN sum END), 0) outgoing
				FROM (SELECT month(t.date) AS month, sum(t.amount) AS sum
				      FROM turnovers t
				      WHERE year(t.date) = :year
				        AND t.amount < 0
				        AND t.tenant_id = :tenantId
				      GROUP BY month(t.date)
				      UNION
				      SELECT month(t.date) AS month, sum(t.amount) AS sum
				      FROM turnovers t
				      WHERE year(t.date) = :year
				        AND t.amount > 0
				        AND t.tenant_id = :tenantId
				      GROUP BY month(t.date)) AS tmp
				GROUP BY month
				ORDER BY month
				""",
		resultSetMapping = "TurnoverYearSummaryResult"
	),
	@NamedNativeQuery(
		name = "TurnoverEntity.findYearStatistic",
		query =
			"""
				SELECT *, round(coalesce(avgIncomingsPerMonth, 0) - coalesce(abs(avgOutgoingsPerMonth), 0), 2) AS avgProfitPerMonth
				FROM (SELECT coalesce(round(sum(amount) / (SELECT count(distinct month(tmp.date))
				                                           FROM turnovers tmp
				                                           WHERE year(tmp.date) = :year
				                                             AND tmp.tenant_id = :tenantId), 2),
				                      0)                     AS avgOutgoingsPerMonth,
				             CASE
				                 WHEN sum(amount) / (SELECT count(distinct month(tmp.date))
				                                     FROM turnovers tmp
				                                     WHERE year(tmp.date) = :year
				                                       AND tmp.tenant_id = :tenantId) >=
				                      :monthlyOutgoingsGoal THEN -1 * round((abs(sum(amount) / (SELECT count(distinct month(tmp.date))
				                                                                                FROM turnovers tmp
				                                                                                WHERE year(tmp.date) = :year
				                                                                                  AND tmp.tenant_id = :tenantId)) -
				                                                             :monthlyOutgoingsGoal) / :monthlyOutgoingsGoal * 100, 2)
				                 ELSE -1 * coalesce(round((:monthlyOutgoingsGoal - abs(coalesce(sum(amount), 0) /
				                                                                       (SELECT count(distinct month(tmp.date))
				                                                                        FROM turnovers tmp
				                                                                        WHERE year(tmp.date) = :year
				                                                                          AND tmp.tenant_id = :tenantId))) /
				                                          :monthlyOutgoingsGoal * 100, 2),
				                                    100) END AS avgOutgoingsPercentageDiffToMonthlyGoal,
				             coalesce(round(count(*) / (SELECT count(distinct month(tmp.date))
				                                        FROM turnovers tmp
				                                        WHERE year(tmp.date) = :year
				                                          AND tmp.tenant_id = :tenantId), 2),
				                      0)                     AS avgCountOutgoingsPerMonth
				      FROM turnovers
				      WHERE amount < 0
				        AND year(date) = :year
				        AND tenant_id = :tenantId) AS outgoing,
				     (SELECT coalesce(round(sum(amount) / (SELECT count(distinct month(tmp.date))
				                                           FROM turnovers tmp
				                                           WHERE year(tmp.date) = :year
				                                             AND tmp.tenant_id = :tenantId), 2),
				                      0) AS avgIncomingsPerMonth
				      FROM turnovers
				      WHERE amount > 0
				        AND year(date) = :year
				        AND tenant_id = :tenantId) AS incoming,
				     (SELECT count(*) AS countTurnovers FROM turnovers WHERE year(date) = :year AND tenant_id = :tenantId) AS other
				""",
		resultSetMapping = "TurnoverYearStatisticResult"
	)
})

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@EntityListeners(DescriptionPreInsertUpdateListener.class)
public class TurnoverEntity extends BaseEntity {

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@Column
	private LocalDate date;

	@Column
	private String description;

	@Column
	private Double amount;

	@Override
	public boolean equals(Object other) {
		if (this == other) return true;

		if (other == null || getClass() != other.getClass()) return false;

		TurnoverEntity that = (TurnoverEntity) other;

		return id.equals(that.id);
	}

	@Override
	public int hashCode() {
		return id.hashCode();
	}
}