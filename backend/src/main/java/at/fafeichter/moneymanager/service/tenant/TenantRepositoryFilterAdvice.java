package at.fafeichter.moneymanager.service.tenant;

import lombok.RequiredArgsConstructor;
import org.aopalliance.intercept.MethodInterceptor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
@RequiredArgsConstructor
public class TenantRepositoryFilterAdvice implements BeanPostProcessor {

	private final TenantRepositoryFilterManager filterManager;

	@Override
	public @Nullable Object postProcessBeforeInitialization(@NonNull Object bean, @NonNull String beanName) throws BeansException {
		if (bean instanceof RepositoryFactoryBeanSupport<?, ?, ?> factoryBean) {
			factoryBean.addRepositoryFactoryCustomizer(factory ->
				factory.addRepositoryProxyPostProcessor((proxyFactory, repositoryInformation) ->
					proxyFactory.addAdvice((MethodInterceptor) invocation -> {
						filterManager.enableTenantFilter();
						return invocation.proceed();
					})));
		}

		return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
	}
}