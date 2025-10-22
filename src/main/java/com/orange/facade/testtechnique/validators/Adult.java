package com.orange.facade.testtechnique.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AdultValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Adult {
    String message() default "La personne doit avoir au moins 18 ans";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}