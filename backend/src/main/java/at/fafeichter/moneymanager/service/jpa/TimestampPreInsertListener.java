package at.fafeichter.moneymanager.service.jpa;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 */
@Component
@RequiredArgsConstructor
public class TimestampPreInsertListener implements PreInsertEventListener {


	@Override
	public boolean onPreInsert(PreInsertEvent event) {
		if (!(event.getEntity() instanceof BaseEntity entity)) {
			return false;
		}

		Object[] state = event.getState();
		String[] properties = event.getPersister().getPropertyNames();

		for (int i = 0; i < properties.length; i++) {
			if (properties[i].equals("createdAt")) {
				LocalDateTime now = LocalDateTime.now();
				state[i] = now;
				entity.setCreatedAt(now);
				break;
			}
		}

		return false;
	}
}
