package com.orange.facade.testtechnique.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = OffersListValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidOffersList {
    String message() default "La liste des offres est invalide";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}