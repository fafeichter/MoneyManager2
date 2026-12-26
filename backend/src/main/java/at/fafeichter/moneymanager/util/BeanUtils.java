package at.fafeichter.moneymanager.util;

import org.jspecify.annotations.NonNull;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service
public class BeanUtils implements ApplicationContextAware {

	private static ApplicationContext context;

	public static <T> T getBean(Class<T> beanClass) {
		return context.getBean(beanClass);
	}

	@Override
	public void setApplicationContext(@NonNull ApplicationContext applicationContext) {
		context = applicationContext;
	}
}