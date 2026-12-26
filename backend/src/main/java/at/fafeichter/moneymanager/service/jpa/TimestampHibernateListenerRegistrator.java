package at.fafeichter.moneymanager.service.jpa;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.internal.SessionFactoryImpl;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
@RequiredArgsConstructor
public class TimestampHibernateListenerRegistrator {

	private final TimestampPreInsertListener timestampPreInsertListener;
	private final TimestampPreUpdateListener timestampPreUpdateListener;
	@PersistenceUnit
	private EntityManagerFactory emf;

	@PostConstruct
	protected void init() {
		SessionFactoryImpl sessionFactory = emf.unwrap(SessionFactoryImpl.class);
		EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
		assert registry != null;

		registry.getEventListenerGroup(EventType.PRE_INSERT).appendListener(timestampPreInsertListener);
		registry.getEventListenerGroup(EventType.PRE_UPDATE).appendListener(timestampPreUpdateListener);
	}
}