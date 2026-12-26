package at.fafeichter.moneymanager.service.turnovers;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.repository.TurnoverRepository;
import lombok.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service
public class EditService {

	private final TurnoverRepository turnoverRepository;

	public EditService(TurnoverRepository turnoverRepository) {
		this.turnoverRepository = turnoverRepository;
	}

	/**
	 * Erstellt einen Umsatz.
	 *
	 * @param turnover der zu erstellende Umsatz
	 * @return der gespeicherte Umsatz
	 */
	@Transactional
	public TurnoverEntity insert(@NonNull TurnoverEntity turnover) {
		return turnoverRepository.save(turnover);
	}

	/**
	 * Ändert einen Umsatz.
	 *
	 * @param turnover der zu ändernde Umsatz
	 * @return der geänderte Umsatz
	 */
	@Transactional
	public TurnoverEntity edit(@NonNull TurnoverEntity turnover) {
		return turnoverRepository.save(turnover);
	}

	/**
	 * Löscht einen Umsatz.
	 *
	 * @param id ID des zu löschenden Umsatzes
	 */
	@Transactional
	public void deleteById(@NonNull Integer id) {
		turnoverRepository.deleteById(id);
	}
}