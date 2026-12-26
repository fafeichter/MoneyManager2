package at.fafeichter.moneymanager.service.importer;

import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import at.fafeichter.moneymanager.repository.ImportExceptionRepository;
import at.fafeichter.moneymanager.repository.TurnoverRepository;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

import static java.util.stream.Collectors.toList;
import static org.apache.commons.lang3.StringUtils.normalizeSpace;

/**
 * Service für den Import der Umsätze aus ELBA.
 */

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service
@NoArgsConstructor
public class ElbaImportService {

	private static final String UNWANTED_CHARS_AT_BEGIN = ": ";

	private ImportExceptionRepository importExceptionRepository;

	private TurnoverRepository turnoverRepository;

	private ModelMapper modelMapper;

	@Autowired
	public ElbaImportService(ImportExceptionRepository importExceptionRepository, TurnoverRepository turnoverRepository, ModelMapper modelMapper) {
		this.importExceptionRepository = importExceptionRepository;
		this.turnoverRepository = turnoverRepository;
		this.modelMapper = modelMapper;
	}

	/**
	 * Führt alle notwendigen Transformationen der Beschreibungen der Umsätze durch. Dazu zählen
	 * <ul>
	 *     <li>das Entfernen aller mehrfach vorkommenden Leerzeichen</li>
	 *     <li>sowie das Entfernen aller ungewollten Zeichenketten.</li>
	 * </ul>
	 *
	 * @param elbaTurnoversDto Umsätze aus ELBA
	 * @see #removeMultipleSpacesInDescription
	 * @see #removeUnwantedCharsAtBegin
	 */
	public void transformDescriptions(ElbaTurnoversDto elbaTurnoversDto) {
		elbaTurnoversDto.forEach(this::removeMultipleSpacesInDescription);
		elbaTurnoversDto.forEach(this::removeUnwantedCharsAtBegin);
	}

	/**
	 * Entfernt alle bereits importierten Umsätze.
	 *
	 * @param elbaTurnoversDto Umsätze aus ELBA
	 * @return Anzahl der bereits importierten Umsätze
	 */
	public Integer removeDuplicates(ElbaTurnoversDto elbaTurnoversDto) {
		List<TurnoverEntity> savedTurnovers = turnoverRepository.findAll();

		Collection<ElbaTurnoverDto> duplicates = elbaTurnoversDto
			.stream()
			.filter(elbaTurnoverDto -> savedTurnovers
				.stream()
				.anyMatch(turnover -> areTurnoversEqual(elbaTurnoverDto, turnover)))
			.toList();

		elbaTurnoversDto.removeAll(duplicates);

		return duplicates.size();
	}

	/**
	 * Entfernt alle Umsätze, die nicht importiert werden sollen (z.B. Überträge von und nach Sparkonten).
	 *
	 * @param elbaTurnoversDto Umsätze aus ELBA
	 * @return Anzahl der Umsätze, die nicht importiert werden sollen
	 * @see ImportExceptionEntity
	 */
	public Integer removeExceptions(ElbaTurnoversDto elbaTurnoversDto) {
		Collection<ElbaTurnoverDto> filteredCollection = elbaTurnoversDto
			.stream()
			.filter(elbaTurnoverDto -> {
				List<ImportExceptionEntity> all = importExceptionRepository.findAll();
				return all.stream()
					.anyMatch(exception -> elbaTurnoverDto.getDescription().contains(exception.getValue()));
			})
			.toList();

		elbaTurnoversDto.removeAll(filteredCollection);

		return filteredCollection.size();
	}

	/**
	 * Speichert die Umsätze.
	 *
	 * @param elbaTurnoversDto Umsätze aus ELBA
	 * @return Anzahl der Umsätze, die persistiert wurden
	 */
	@Transactional
	public Integer save(ElbaTurnoversDto elbaTurnoversDto) {
		return turnoverRepository.saveAll(elbaTurnoversDto.stream()
				.map(turnover -> modelMapper.map(turnover, TurnoverEntity.class))
				.collect(toList()))
			.size();
	}

	/**
	 * Entfernt alle mehrfach vorkommenden Leerzeichen in der Beschreibung eines Umsatzes.
	 *
	 * @param turnover Umsatz aus ELBA
	 */
	private void removeMultipleSpacesInDescription(ElbaTurnoverDto turnover) {
		turnover.setDescription(normalizeSpace(turnover.getDescription()));
	}

	/**
	 * Entfernt alle ungewollten Zeichenketten in der Beschreibung eines Umsatzes. Das beinhaltet derzeit nur das
	 * <code>": "</code> am Beginn.
	 *
	 * @param turnover Umsatz aus ELBA
	 */
	private void removeUnwantedCharsAtBegin(ElbaTurnoverDto turnover) {
		if (turnover.getDescription().startsWith(UNWANTED_CHARS_AT_BEGIN)) {
			turnover.setDescription(turnover.getDescription().replaceFirst(UNWANTED_CHARS_AT_BEGIN, ""));
		}
	}

	/**
	 * Prüft, ob die beiden Umsätze die Gleichen sind.
	 * <p>
	 * Umsätze sind gleich, wenn ihr Datum, Betrag und Beschreibung (ohne Berücksichtigung von mehrfach vorkommenden
	 * Leerzeichen) gleich sind.
	 *
	 * @param elbaTurnoverDto Umsatz aus ELBA
	 * @param turnover        Umsatz
	 * @return true, wenn die beiden Umsätze die Gleichen sind, ansonsten false
	 */
	private Boolean areTurnoversEqual(ElbaTurnoverDto elbaTurnoverDto, TurnoverEntity turnover) {
		return elbaTurnoverDto.getDate().equals(turnover.getDate())
			&& elbaTurnoverDto.getAmount().equals(turnover.getAmount())
			&& normalizeSpace(elbaTurnoverDto.getDescription()).equals(turnover.getDescription());
	}
}