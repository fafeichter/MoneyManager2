package at.fafeichter.moneymanager.config.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class SpringContext {
	private static ApplicationContext context;

	public static <T> T getBean(Class<T> beanClass) {
		return context.getBean(beanClass);
	}

	@Autowired
	public void setContext(ApplicationContext context) {
		SpringContext.context = context;
	}
}