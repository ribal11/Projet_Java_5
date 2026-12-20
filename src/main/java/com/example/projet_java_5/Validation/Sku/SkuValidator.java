package com.example.projet_java_5.Validation.Sku;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SkuValidator implements ConstraintValidator<ValidSku, String> {


    private static final String SKU_PATTERN = "^[A-Z]{3}-\\d{4}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value.matches(SKU_PATTERN);
    }
}