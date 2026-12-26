package at.fafeichter.moneymanager.service.tenant;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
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

		for (int i = 0; i < properties.length; i++) {
			if (properties[i].equals("tenantId")) {
				String tenantId = tenantContext.getTenantId();
				state[i] = tenantId;
				entity.setTenantId(tenantId);
				break;
			}
		}

		return false;
	}
}
