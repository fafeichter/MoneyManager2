package at.fafeichter.moneymanager.validation;

import at.fafeichter.moneymanager.service.description_fields.SearchService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class DescriptionFieldValidator implements ConstraintValidator<DescriptionFieldId, Integer> {

	private final SearchService searchService;

	public DescriptionFieldValidator(SearchService searchService) {
		this.searchService = searchService;
	}

	/**
	 * Prüft, ob ein Beschreibungsfeld mit der angegebenen ID existiert.
	 *
	 * @param descriptionFieldId ID des Beschreibungsfeldes
	 * @param context            Context
	 * @return true, wenn die ID leer ist oder ein Beschreibungsfeld mit der angegebenen ID existiert, sonst false
	 */
	@Override
	public boolean isValid(Integer descriptionFieldId, ConstraintValidatorContext context) {
		return descriptionFieldId == null || searchService.findById(descriptionFieldId) != null;
	}
}