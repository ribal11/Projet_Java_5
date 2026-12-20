package com.example.projet_java_5.Validation.Sku;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;


@Constraint(validatedBy = SkuValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidSku {

    String message() default "Le SKU doit respecter le format ABC-1234";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}