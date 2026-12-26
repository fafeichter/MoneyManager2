package at.fafeichter.moneymanager.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Component
public class NotZeroValidator implements ConstraintValidator<NotZero, Double> {

	/**
	 * Prüft, ob ein numerischer Wert ungleich 0 ist.
	 *
	 * @param value   numerischer Wert
	 * @param context Context
	 * @return true, wenn der Wert leer ist oder ungleich 0 ist, sonst false
	 */
	@Override
	public boolean isValid(Double value, ConstraintValidatorContext context) {
		return Objects.isNull(value) || value != 0;
	}
}