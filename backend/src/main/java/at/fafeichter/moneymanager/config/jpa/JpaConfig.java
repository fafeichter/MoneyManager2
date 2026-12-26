package at.fafeichter.moneymanager.config.jpa;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.support.DatabaseStartupValidator;

import javax.sql.DataSource;
import java.util.stream.Stream;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Configuration
@EntityScan("at.fafeichter.moneymanager.model.jpa")
public class
JpaConfig {

	private static final String VALIDATOR_BEAN_NAME = "databaseStartupValidator";

	@Bean(name = VALIDATOR_BEAN_NAME)
	public DatabaseStartupValidator databaseStartupValidator(DataSource dataSource) {
		DatabaseStartupValidator validator = new DatabaseStartupValidator();
		validator.setDataSource(dataSource);
		validator.setTimeout(Integer.MAX_VALUE);
		return validator;
	}

	@Bean
	public BeanFactoryPostProcessor databaseDependencyPostProcessor() {
		return beanFactory -> {
			// Force JPA to initialize only after the database is started
			Stream.of(beanFactory.getBeanNamesForType(EntityManagerFactory.class))
				.map(beanFactory::getBeanDefinition)
				.forEach(beanDefinition -> beanDefinition.setDependsOn(VALIDATOR_BEAN_NAME));
		};
	}
}