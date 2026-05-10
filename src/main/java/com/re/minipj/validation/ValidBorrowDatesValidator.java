package com.re.minipj.validation;

import com.re.minipj.model.BorrowRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidBorrowDatesValidator implements ConstraintValidator<ValidBorrowDates, BorrowRequest> {
    @Override
    public boolean isValid(BorrowRequest request, ConstraintValidatorContext context) {
        if (request == null || request.getReceiveDate() == null || request.getReturnDate() == null) {
            return true;
        }
        if (request.getReturnDate().isAfter(request.getReceiveDate())) {
            return true;
        }
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate("{returnDate.afterReceiveDate}")
                .addPropertyNode("returnDate")
                .addConstraintViolation();
        return false;
    }
}
