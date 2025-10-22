package com.orange.facade.testtechnique.validators;

import com.orange.facade.model.CustomerDTO;
import com.orange.facade.model.Offer;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OffersListValidator implements ConstraintValidator<ValidOffersList, CustomerDTO> {

    @Override
    public boolean isValid(CustomerDTO dto, ConstraintValidatorContext context) {
        List<Offer> offers = dto.getOffers();

        if (offers == null || offers.isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                "Une offre doit être présente au minimum"
            ).addPropertyNode("offers").addConstraintViolation();
            return false;
        }

        // Vérifie les doublons par ID
        Set<Integer> ids = new HashSet<>();
        for (Offer offer : offers) {
            if (offer.getOfferId() != null && !ids.add(offer.getOfferId())) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                    "Deux offres ne peuvent pas avoir le même ID (" + offer.getOfferId() + ")"
                ).addPropertyNode("offers").addConstraintViolation();
                return false;
            }
        }

        return true;
    }
}
