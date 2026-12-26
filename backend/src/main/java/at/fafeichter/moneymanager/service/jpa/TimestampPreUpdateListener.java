package at.fafeichter.moneymanager.service.jpa;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 */
@Component
@RequiredArgsConstructor
public class TimestampPreUpdateListener implements PreUpdateEventListener {

	@Override
	public boolean onPreUpdate(PreUpdateEvent event) {
		if (!(event.getEntity() instanceof BaseEntity entity)) {
			return false;
		}

		Object[] state = event.getState();
		String[] properties = event.getPersister().getPropertyNames();

		for (int i = 0; i < properties.length; i++) {
			if (properties[i].equals("updatedAt")) {
				LocalDateTime now = LocalDateTime.now();
				state[i] = now;
				entity.setUpdatedAt(now);
				break;
			}
		}

		return false;
	}
}
