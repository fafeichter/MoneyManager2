package at.fafeichter.moneymanager.service.import_exceptions;

import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.import_exception.ExistingImportExceptionDto;
import lombok.NonNull;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("ImportExceptionMapperService")
public class MapperService {

	private final ModelMapper modelMapper;

	public MapperService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	/**
	 * Mappt ein {@link ImportExceptionEntity} in ein {@link ExistingImportExceptionDto}.
	 *
	 * @param turnover {@link TurnoverEntity}
	 * @return {@link ExistingImportExceptionDto}
	 */
	public ExistingImportExceptionDto map(@NonNull ImportExceptionEntity turnover) {
		return modelMapper.map(turnover, ExistingImportExceptionDto.class);
	}

	/**
	 * Mappt eine Menge von {@link ImportExceptionEntity}'s in eine Menge von {@link ExistingImportExceptionDto}'s.
	 *
	 * @param turnovers Menge von {@link ImportExceptionEntity}'s
	 * @return Menge von {@link ExistingImportExceptionDto}'s
	 */
	public List<ExistingImportExceptionDto> mapAll(@NonNull List<ImportExceptionEntity> turnovers) {
		return modelMapper.map(turnovers, new TypeToken<List<ExistingImportExceptionDto>>() {
		}.getType());
	}
}