package at.fafeichter.moneymanager.validation;

import at.fafeichter.moneymanager.service.turnovers.SearchService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class TurnoverIdValidator implements ConstraintValidator<TurnoverId, Integer> {

	private final SearchService searchService;

	public TurnoverIdValidator(SearchService searchService) {
		this.searchService = searchService;
	}

	/**
	 * Prüft, ob ein Umsatz mit der angegebenen ID existiert.
	 *
	 * @param turnoverId ID des Umsatzes
	 * @param context    Context
	 * @return true, wenn die ID leer ist oder ein Umsatz mit der angegebenen ID existiert, sonst false
	 */
	@Override
	public boolean isValid(Integer turnoverId, ConstraintValidatorContext context) {
		return turnoverId == null || searchService.findById(turnoverId) != null;
	}
}