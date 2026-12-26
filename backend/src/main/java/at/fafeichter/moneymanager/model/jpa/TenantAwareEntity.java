package at.fafeichter.moneymanager.model.jpa;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public interface TenantAwareEntity {

	String getTenantId();
}