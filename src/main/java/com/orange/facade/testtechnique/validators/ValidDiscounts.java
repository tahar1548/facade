package com.orange.facade.testtechnique.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DiscountsValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDiscounts {
    String message() default "Une option ne peut pas contenir plus de deux remises (discounts)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
