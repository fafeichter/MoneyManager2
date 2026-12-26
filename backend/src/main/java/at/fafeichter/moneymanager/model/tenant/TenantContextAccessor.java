package at.fafeichter.moneymanager.model.tenant;

import at.fafeichter.moneymanager.config.app.SpringContext;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class TenantContextAccessor {

	public static String getTenantId() {
		return SpringContext.getBean(TenantContextHolder.class).getTenantId();
	}
}