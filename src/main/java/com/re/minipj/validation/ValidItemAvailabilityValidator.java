package com.re.minipj.validation;

import com.re.minipj.model.BorrowRequest;
import com.re.minipj.service.LabPortalService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class ValidItemAvailabilityValidator implements ConstraintValidator<ValidItemAvailability, BorrowRequest> {
    private final LabPortalService service;

    public ValidItemAvailabilityValidator(LabPortalService service) {
        this.service = service;
    }

    @Override
    public boolean isValid(BorrowRequest request, ConstraintValidatorContext context) {
        if (request == null) {
            return true;
        }
        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (!service.isQuantityAvailable(request.getItemId(), request.getQuantity())) {
            context.buildConstraintViolationWithTemplate("{quantity.unavailable}")
                    .addPropertyNode("quantity")
                    .addConstraintViolation();
            valid = false;
        }

        if (service.hasLabCollision(request.getItemId(), request.getReceiveDate(), request.getReturnDate())) {
            context.buildConstraintViolationWithTemplate("{lab.collision}")
                    .addPropertyNode("receiveDate")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}
