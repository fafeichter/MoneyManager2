package at.fafeichter.moneymanager.test;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Fabian Feichter
 */
@Getter
@AllArgsConstructor
public enum TestTenant {

	NONE(null),
	DEFAULT("fabian"),
	OTHER("reparieren-statt-wegwerfen");

	private final String tenantId;
}