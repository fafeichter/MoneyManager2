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
@Constraint(validatedBy = TurnoverIdValidator.class)
public @interface TurnoverId {

	String message() default "{turnover.not.found}";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}