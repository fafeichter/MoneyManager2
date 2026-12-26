package at.fafeichter.moneymanager.model.tenant;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import static org.springframework.web.context.WebApplicationContext.SCOPE_REQUEST;

@Component
@Scope(value = SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
@Getter
@Setter
@Accessors(chain = true)
public class TenantContextHolder implements TenantContextAware {

	private String tenantId = null;

	@Override
	public void clear() {
		setTenantId(null);
	}
}