package com.lugovoy.spring.mvc.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CheckEmailValidor.class)
public @interface CheckEmail {
    public String value() default "xyz";
    public String message() default "email must ends with ya.ru";

    public Class<?>[] groups() default {};
    public Class<? extends Payload>[] payload() default {};
}
