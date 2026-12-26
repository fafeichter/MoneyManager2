package at.fafeichter.moneymanager.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Documented
@Constraint(validatedBy = NotZeroValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NotZero {

	String message() default "{not.zero}";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}