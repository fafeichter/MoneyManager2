package at.fafeichter.moneymanager.test.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;
import org.testcontainers.mysql.MySQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@TestConfiguration(proxyBeanMethods = false)
@PropertySource("file:../.env")
public class TestcontainersConfiguration {

	@Bean
	@ServiceConnection
	MySQLContainer mysqlContainer(@Value("${MYSQL_VERSION}") String mysqlVersion,
								  @Value("${MYSQL_DATABASE}") String mysqlDatabase) {
		return new MySQLContainer(DockerImageName.parse("mysql:" + mysqlVersion))
			.withDatabaseName(mysqlDatabase);
	}
}