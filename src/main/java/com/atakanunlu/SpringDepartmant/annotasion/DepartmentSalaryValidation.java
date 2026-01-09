package com.atakanunlu.SpringDepartmant.annotasion;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER,ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DepartmentSalaryValidator.class)
public @interface DepartmentSalaryValidation {
    String message() default "12 tam bolünmeli ve asal sayı olmamalıdır.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
