package at.fafeichter.moneymanager.config.web;

import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import at.fafeichter.moneymanager.web.converter.ElbaCsvMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;

import static at.fafeichter.moneymanager.util.CustomMediaType.APPLICATION_CSV;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Configuration
public class WebConfig {

	@Bean
	public HttpMessageConverter<ElbaTurnoversDto> elbaCsvMessageConverter() {
		return new ElbaCsvMessageConverter(APPLICATION_CSV);
	}
}