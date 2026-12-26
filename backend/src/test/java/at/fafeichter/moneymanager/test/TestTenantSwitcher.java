package at.fafeichter.moneymanager.test;

import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 */
@Component
public class TestTenantSwitcher {

	@Value("#{T(at.fafeichter.moneymanager.util.ResourceReader).readFileToString('classpath:jwt/jwt_default.txt')}")
	private String defaultJwt;

	@Value("#{T(at.fafeichter.moneymanager.util.ResourceReader).readFileToString('classpath:jwt/jwt_other.txt')}")
	private String otherJwt;

	@Autowired
	private TenantContextAware tenantContext;

	@Getter
	private String currentJwt;

	@PostConstruct
	public void init() {
		this.currentJwt = defaultJwt;
		tenantContext.setTenantId(TestTenant.DEFAULT.getTenantId());
	}

	public void switchTenant(@NonNull TestTenant tenant) {
		switch (tenant) {
			case NONE -> currentJwt = null;
			case DEFAULT -> currentJwt = defaultJwt;
			case OTHER -> currentJwt = otherJwt;
		}
		tenantContext.setTenantId(tenant.getTenantId());
	}

	public void reset() {
		init();
	}
}