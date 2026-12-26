package at.fafeichter.moneymanager.service.turnovers;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 */
@Component
public class DescriptionPreInsertUpdateListener implements PreInsertEventListener, PreUpdateEventListener {


	@Override
	public boolean onPreInsert(PreInsertEvent event) {
		if (!(event.getEntity() instanceof TurnoverEntity entity)) {
			return false;
		}

		Object[] state = event.getState();
		EntityPersister persister = event.getPersister();
		String[] properties = persister.getPropertyNames();

		for (int i = 0; i < properties.length; i++) {
			if (properties[i].equals("description")) {
				String description = StringUtils.normalizeSpace(entity.getDescription());
				state[i] = description;
				entity.setDescription(description);
				break;
			}
		}

		return false;
	}

	@Override
	public boolean onPreUpdate(PreUpdateEvent event) {
		if (!(event.getEntity() instanceof TurnoverEntity entity)) {
			return false;
		}

		Object[] state = event.getState();
		EntityPersister persister = event.getPersister();
		String[] properties = persister.getPropertyNames();

		for (int i = 0; i < properties.length; i++) {
			if (properties[i].equals("description")) {
				String description = StringUtils.normalizeSpace(entity.getDescription());
				state[i] = description;
				entity.setDescription(description);
				break;
			}
		}

		return false;
	}
}
