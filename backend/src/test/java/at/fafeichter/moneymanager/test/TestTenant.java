package at.fafeichter.moneymanager.test;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@AllArgsConstructor
public enum TestTenant {

	NONE(null),
	DEFAULT("fabian"),
	OTHER("reparieren-statt-wegwerfen");

	private final String tenantId;
}