package at.fafeichter.moneymanager.model.tenant;

/**
 * @author Fabian Feichter
 */
public interface TenantContextAware {
	String getTenantId();

	TenantContextAware setTenantId(String tenantId);

	void clear();
}
