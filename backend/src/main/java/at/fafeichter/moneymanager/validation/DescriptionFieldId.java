package at.fafeichter.moneymanager.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = DescriptionFieldValidator.class)
public @interface DescriptionFieldId {

	String message() default "{description-field.not.found}";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}