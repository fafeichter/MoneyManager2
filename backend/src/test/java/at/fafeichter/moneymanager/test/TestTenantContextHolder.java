package at.fafeichter.moneymanager.test;

import at.fafeichter.moneymanager.model.tenant.TenantContextHolder;

/**
 * @author Fabian Feichter
 */
public class TestTenantContextHolder extends TenantContextHolder {

	@Override
	public void clear() {
		// do nothing, so the tenant is not cleared after each request
		// (this allows running code after the request that still has access to the tenant context)
	}
}