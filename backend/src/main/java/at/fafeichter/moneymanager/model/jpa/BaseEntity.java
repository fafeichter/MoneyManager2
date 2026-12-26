package at.fafeichter.moneymanager.model.jpa;

import at.fafeichter.moneymanager.service.jpa.TimestampPreInsertListener;
import at.fafeichter.moneymanager.service.jpa.TimestampPreUpdateListener;
import at.fafeichter.moneymanager.service.tenant.TenantIdPreInsertListener;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@Accessors(chain = true)
@MappedSuperclass
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
@EntityListeners({TenantIdPreInsertListener.class, TimestampPreInsertListener.class, TimestampPreUpdateListener.class})
public abstract class BaseEntity implements TenantAwareEntity, TimestampAwareEntity {

	@Column(name = "CREATED_AT", updatable = false)
	protected LocalDateTime createdAt;

	@Column(name = "UPDATED_AT", insertable = false)
	protected LocalDateTime updatedAt;

	@Column(name = "tenant_id", nullable = false)
	protected String tenantId;
}