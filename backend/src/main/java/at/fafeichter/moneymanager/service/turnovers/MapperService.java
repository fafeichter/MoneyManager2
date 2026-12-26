package at.fafeichter.moneymanager.service.turnovers;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverMonthSummaryEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverYearStatisticEntity;
import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.MonthSummaryDto;
import at.fafeichter.moneymanager.model.pdto.turnover.NonExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.YearStatisticDto;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("TurnoversMapperService")
public class MapperService {

	private final ModelMapper modelMapper;

	public MapperService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	/**
	 * Mappt ein {@link NonExistingTurnoverDto} in ein {@link TurnoverEntity}.
	 *
	 * @param turnover {@link NonExistingTurnoverDto}
	 * @param <T>      Typ des DTO
	 * @return {@link TurnoverEntity}
	 */
	public <T extends NonExistingTurnoverDto> TurnoverEntity map(@NonNull T turnover) {
		return modelMapper.map(turnover, TurnoverEntity.class);
	}

	/**
	 * Mappt ein {@link TurnoverEntity} in ein {@link ExistingTurnoverDto}.
	 *
	 * @param turnover {@link TurnoverEntity}
	 * @return {@link ExistingTurnoverDto}
	 */
	public ExistingTurnoverDto map(@NonNull TurnoverEntity turnover) {
		return modelMapper.map(turnover, ExistingTurnoverDto.class);
	}

	/**
	 * Mappt eine Menge von {@link TurnoverEntity}'s in eine Menge von {@link ExistingTurnoverDto}'s.
	 *
	 * @param turnovers Menge von {@link TurnoverEntity}'s
	 * @return Menge von {@link ExistingTurnoverDto}'s
	 */
	public List<ExistingTurnoverDto> mapAll(@NonNull List<TurnoverEntity> turnovers) {
		return modelMapper.map(turnovers, new TypeToken<List<ExistingTurnoverDto>>() {
		}.getType());
	}

	/**
	 * Mappt eine Menge von {@link TurnoverMonthSummaryEntity}'s in eine Menge von {@link MonthSummaryDto}'s.
	 *
	 * @param monthSummaries Menge von {@link TurnoverMonthSummaryEntity}'s
	 * @return Menge von {@link MonthSummaryDto}'s
	 */
	public List<MonthSummaryDto> mapAllMonthSummaries(@NonNull List<TurnoverMonthSummaryEntity> monthSummaries) {
		return modelMapper.map(monthSummaries, new TypeToken<List<MonthSummaryDto>>() {
		}.getType());
	}

	/**
	 * Mappt ein {@link TurnoverYearStatisticEntity} in ein {@link YearStatisticDto}.
	 *
	 * @param yearStatistic        {@link TurnoverYearStatisticEntity}
	 * @param monthlyOutgoingsGoal Ziel für die maximalen Ausgaben eines Monats
	 * @return {@link YearStatisticDto}
	 */
	public YearStatisticDto mapYearStatistic(@Nullable TurnoverYearStatisticEntity yearStatistic,
											 @NonNull Integer monthlyOutgoingsGoal) {

		YearStatisticDto dto = null;

		if (yearStatistic != null) {
			dto = modelMapper.map(yearStatistic, YearStatisticDto.class);
			dto.setMonthlyOutgoingsGoal(monthlyOutgoingsGoal);
		}

		return dto;
	}
}