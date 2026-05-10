package com.re.minipj.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidBorrowDatesValidator.class)
public @interface ValidBorrowDates {
    String message() default "{returnDate.afterReceiveDate}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
