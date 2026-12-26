package at.fafeichter.moneymanager.service.description_fields;

import at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder;
import at.fafeichter.moneymanager.model.jpa.DescriptionFieldEntity;
import at.fafeichter.moneymanager.repository.DescriptionFieldRepository;
import lombok.NonNull;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder.BY_VALUE_ASC;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service("DescriptionFieldsSearchService")
public class SearchService {

	private final DescriptionFieldRepository descriptionFieldRepository;

	public SearchService(DescriptionFieldRepository descriptionFieldRepository) {
		this.descriptionFieldRepository = descriptionFieldRepository;
	}

	/**
	 * Liefert ein Beschreibungsfeld mit einer bestimmten ID.
	 *
	 * @param id ID des Beschreibungsfeldes
	 * @return Beschreibungsfeld mit einer bestimmten ID
	 */
	public DescriptionFieldEntity findById(@NonNull Integer id) {
		return descriptionFieldRepository.findById(id).orElse(null);
	}

	/**
	 * Liefert alle Beschreibungsfelder.
	 *
	 * @param order Sortierung (optional)
	 * @return alle Beschreibungsfelder
	 * @see DescriptionFieldOrder
	 */
	public List<DescriptionFieldEntity> findAll(DescriptionFieldOrder order) {
		Sort appliedOrder = order != null ? order.getSort() : BY_VALUE_ASC.getSort();

		return descriptionFieldRepository.findAll(appliedOrder);
	}
}