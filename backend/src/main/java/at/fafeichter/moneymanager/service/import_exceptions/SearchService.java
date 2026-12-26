package at.fafeichter.moneymanager.service.import_exceptions;

import at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder;
import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.repository.ImportExceptionRepository;
import lombok.NonNull;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder.BY_VALUE_ASC;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("ImportExceptionSearchService")
public class SearchService {

	private final ImportExceptionRepository importExceptionRepository;

	public SearchService(ImportExceptionRepository importExceptionRepository) {
		this.importExceptionRepository = importExceptionRepository;
	}

	/**
	 * Liefert eine Import-Ausnahme mit einer bestimmten ID.
	 *
	 * @param id ID der Import-Ausnahme
	 * @return Import-Ausnahme mit einer bestimmten ID
	 */
	public ImportExceptionEntity findById(@NonNull Integer id) {
		return importExceptionRepository.findById(id).orElse(null);
	}

	/**
	 * Liefert alle Import-Ausnahmen.
	 *
	 * @param order Sortierung (optional)
	 * @return alle Import-Ausnahmen
	 * @see ImportExceptionOrder
	 */
	public List<ImportExceptionEntity> findAll(ImportExceptionOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_VALUE_ASC.getSort();

		return importExceptionRepository.findAll(appliedOrder);
	}
}