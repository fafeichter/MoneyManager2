package at.fafeichter.moneymanager.service.jpa;

import at.fafeichter.moneymanager.model.jpa.BaseEntity;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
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

		for (int index = 0; index < properties.length; index++) {
			if (properties[index].equals("createdAt")) {
				LocalDateTime now = LocalDateTime.now();
				state[index] = now;
				entity.setCreatedAt(now);
				break;
			}
		}

		return false;
	}
}