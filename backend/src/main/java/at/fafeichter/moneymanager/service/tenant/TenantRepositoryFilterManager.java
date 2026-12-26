package at.fafeichter.moneymanager.service.tenant;

import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
@RequiredArgsConstructor
public class TenantRepositoryFilterManager {

	private final TenantContextAware tenantContext;

	@PersistenceContext
	private EntityManager entityManager;

	/**
	 * Enable Hibernate filter for JPQL/HQL queries.
	 */
	public void enableTenantFilter() {
		String tenantId = tenantContext.getTenantId();

		if (tenantId != null) {
			entityManager.unwrap(Session.class)
				.enableFilter("tenantFilter")
				.setParameter("tenantId", tenantId);
		} else {
			throw new IllegalStateException("tenantId is null");
		}
	}
}