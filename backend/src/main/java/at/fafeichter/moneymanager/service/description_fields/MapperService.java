package at.fafeichter.moneymanager.service.description_fields;

import at.fafeichter.moneymanager.model.jpa.DescriptionFieldEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.description_field.ExistingDescriptionFieldDto;
import lombok.NonNull;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("DescriptionFieldsMapperService")
public class MapperService {

	private final ModelMapper modelMapper;

	public MapperService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	/**
	 * Mappt ein {@link DescriptionFieldEntity} in ein {@link ExistingDescriptionFieldDto}.
	 *
	 * @param turnover {@link TurnoverEntity}
	 * @return {@link ExistingDescriptionFieldDto}
	 */
	public ExistingDescriptionFieldDto map(@NonNull DescriptionFieldEntity turnover) {
		return modelMapper.map(turnover, ExistingDescriptionFieldDto.class);
	}

	/**
	 * Mappt eine Menge von {@link DescriptionFieldEntity}'s in eine Menge von {@link ExistingDescriptionFieldDto}'s.
	 *
	 * @param turnovers Menge von {@link DescriptionFieldEntity}'s
	 * @return Menge von {@link ExistingDescriptionFieldDto}'s
	 */
	public List<ExistingDescriptionFieldDto> mapAll(@NonNull List<DescriptionFieldEntity> turnovers) {
		return modelMapper.map(turnovers, new TypeToken<List<ExistingDescriptionFieldDto>>() {
		}.getType());
	}
}