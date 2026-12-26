package at.fafeichter.moneymanager.model.tenant;

import at.fafeichter.moneymanager.config.app.SpringContext;

/**
 * @author Fabian Feichter
 */
public class TenantContextAccessor {

	public static String getTenantId() {
		return SpringContext.getBean(TenantContextHolder.class).getTenantId();
	}
}
