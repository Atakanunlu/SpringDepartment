package com.atakanunlu.SpringDepartmant.annotasion;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DepartmentSalaryValidator implements ConstraintValidator<DepartmentSalaryValidation, Double> {

    @Override
    public void initialize(DepartmentSalaryValidation constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Double salary, ConstraintValidatorContext constraintValidatorContext) {

        if (salary == null) return true;

        int salaryInt = salary.intValue();

        boolean isDivisibleBy12 = (salaryInt % 12 == 0);
        boolean isNotPrime = !isPrime(salaryInt);

        return isDivisibleBy12 && isNotPrime;
    }

    private boolean isPrime(int number) {
        if (number <= 1) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        int sqrt = (int) Math.sqrt(number);
        for (int i = 3; i <= sqrt; i += 2) {
            if (number % i == 0) return false;
        }
        return true;
    }
}