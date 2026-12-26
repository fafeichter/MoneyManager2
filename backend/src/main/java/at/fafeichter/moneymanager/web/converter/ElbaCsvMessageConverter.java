package at.fafeichter.moneymanager.web.converter;

import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import at.fafeichter.moneymanager.service.importer.ElbaCsvConversationService;
import at.fafeichter.moneymanager.util.BeanUtils;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import java.io.IOException;

/**
 * {@link HttpMessageConverter} für HTTP-Requests, die CSV-Daten aus ELBA enthalten.
 *
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class ElbaCsvMessageConverter extends AbstractHttpMessageConverter<ElbaTurnoversDto> {

	public ElbaCsvMessageConverter(MediaType supportedMediaType) {
		super(supportedMediaType);
	}

	@Override
	protected boolean supports(@NonNull Class<?> clazz) {
		return ElbaTurnoversDto.class.equals(clazz);
	}

	@Override
	protected ElbaTurnoversDto readInternal(@NonNull Class<? extends ElbaTurnoversDto> clazz,
											HttpInputMessage httpInputMessage) throws IOException,
		HttpMessageNotReadableException {
		return BeanUtils.getBean(ElbaCsvConversationService.class).parseCsv(httpInputMessage.getBody());
	}

	@Override
	protected void writeInternal(@NonNull ElbaTurnoversDto elbaTurnoversDto, @NonNull HttpOutputMessage httpOutputMessage) throws HttpMessageNotWritableException {
		// no-op
	}
}