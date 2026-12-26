package at.fafeichter.moneymanager.service.tenant;

import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class TenantContextInitializerFilter extends OncePerRequestFilter {

	private final TenantContextAware tenantContext;

	public TenantContextInitializerFilter(TenantContextAware tenantContext) {
		this.tenantContext = tenantContext;
	}

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request,
									@NonNull HttpServletResponse response,
									@NonNull FilterChain chain)
		throws ServletException, IOException {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (auth != null && auth.getPrincipal() instanceof Jwt) {
			String tenantId = ((Jwt) auth.getPrincipal()).getClaimAsString("preferred_username");
			tenantContext.setTenantId(tenantId);
		}
		try {
			chain.doFilter(request, response);
		} finally {
			tenantContext.clear();
		}
	}
}