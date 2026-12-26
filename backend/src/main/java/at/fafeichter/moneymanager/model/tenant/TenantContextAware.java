package at.fafeichter.moneymanager.model.tenant;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public interface TenantContextAware {
	String getTenantId();

	TenantContextAware setTenantId(String tenantId);

	void clear();
}