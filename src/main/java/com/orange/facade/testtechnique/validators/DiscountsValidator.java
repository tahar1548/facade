package com.orange.facade.testtechnique.validators;

import com.orange.facade.model.Discount;
import com.orange.facade.model.Option;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class DiscountsValidator implements ConstraintValidator<ValidDiscounts, Option> {

    @Override
    public boolean isValid(Option option, ConstraintValidatorContext context) {
        if (option == null) {
            return true;
        }

        List<Discount> discounts = option.getDiscounts();
        if (discounts == null) {
            return true;
        }

        if (discounts.size() > 2) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                "L'option '" + option.getOptionName() + "' contient plus de deux remises"
            ).addPropertyNode("discounts").addConstraintViolation();
            return false;
        }

        return true;
    }
}
