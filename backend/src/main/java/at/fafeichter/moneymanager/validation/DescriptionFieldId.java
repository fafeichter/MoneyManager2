package at.fafeichter.moneymanager.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = DescriptionFieldValidator.class)
public @interface DescriptionFieldId {

	String message() default "{description-field.not.found}";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}