package at.fafeichter.moneymanager.service.tenant;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
@RequiredArgsConstructor
public class TenantIdPreInsertListener implements PreInsertEventListener {

	private final TenantContextAware tenantContext;

	@Override
	public boolean onPreInsert(PreInsertEvent event) {
		if (!(event.getEntity() instanceof BaseEntity entity)) {
			return false;
		}

		Object[] state = event.getState();
		String[] properties = event.getPersister().getPropertyNames();

		for (int index = 0; index < properties.length; index++) {
			if (properties[index].equals("tenantId")) {
				String tenantId = tenantContext.getTenantId();
				state[index] = tenantId;
				entity.setTenantId(tenantId);
				break;
			}
		}

		return false;
	}
}