package at.fafeichter.moneymanager.test;

import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class TestTenantSwitcher {

	private final String defaultJwt;
	private final String otherJwt;
	private final TenantContextAware tenantContext;

	@Getter
	private String currentJwt;

	public TestTenantSwitcher(@Value("classpath:jwt/jwt_default.txt") Resource defaultJwt,
							  @Value("classpath:jwt/jwt_other.txt") Resource otherJwt,
							  TenantContextAware tenantContext) throws IOException {
		this.defaultJwt = readJwt(defaultJwt);
		this.otherJwt = readJwt(otherJwt);
		this.tenantContext = tenantContext;
	}

	private static String readJwt(Resource resource) throws IOException {
		return resource.getContentAsString(StandardCharsets.UTF_8).strip();
	}

	@PostConstruct
	public void init() {
		switchTenant(TestTenant.DEFAULT);
	}

	public void reset() {
		init();
	}

	public void switchTenant(@NonNull TestTenant tenant) {
		currentJwt = switch (tenant) {
			case NONE -> null;
			case DEFAULT -> defaultJwt;
			case OTHER -> otherJwt;
		};
		tenantContext.setTenantId(tenant.getTenantId());
	}
}