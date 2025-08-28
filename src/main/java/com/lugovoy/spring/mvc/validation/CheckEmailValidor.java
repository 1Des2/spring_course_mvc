package com.lugovoy.spring.mvc.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CheckEmailValidor implements ConstraintValidator<CheckEmail, String> {

    private String emailOfEmail;

    @Override
    public void initialize(CheckEmail checkEmail) {
        emailOfEmail = checkEmail.value();
    }

    @Override
    public boolean isValid(String enteredValue,
                           ConstraintValidatorContext
                           constraintValidatorContext) {

        return enteredValue.endsWith(emailOfEmail);
    }
}
