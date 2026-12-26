package at.fafeichter.moneymanager.validation;

import at.fafeichter.moneymanager.service.import_exceptions.SearchService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class ImportExceptionValidator implements ConstraintValidator<ImportExceptionId, Integer> {

	private final SearchService searchService;

	public ImportExceptionValidator(SearchService searchService) {
		this.searchService = searchService;
	}

	/**
	 * Prüft, ob eine Import-Ausnahme mit der angegebenen ID existiert.
	 *
	 * @param importExceptionId ID der Import-Ausnahme
	 * @param context           Context
	 * @return true, wenn die ID leer ist oder eine Import-Ausnahme mit der angegebenen ID existiert, sonst false
	 */
	@Override
	public boolean isValid(Integer importExceptionId, ConstraintValidatorContext context) {
		return importExceptionId == null || searchService.findById(importExceptionId) != null;
	}
}