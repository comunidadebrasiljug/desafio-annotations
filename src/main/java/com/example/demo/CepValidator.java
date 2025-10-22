package com.example.demo;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class CepValidator implements ConstraintValidator<Cep, String> {

    private static final Pattern CEP_PATTERN = Pattern.compile("^\\d{5}-\\d{3}$");


    @Override
    public void initialize(Cep constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        return CEP_PATTERN.matcher(value).matches();
    }
}
