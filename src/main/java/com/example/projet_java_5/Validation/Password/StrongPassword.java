package com.example.projet_java_5.Validation.Password;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = StrongPasswordValidator.class)
public @interface StrongPassword {

    String message() default "Le mot de passe doit contenir au moins {minLength} caractères dont un chiffre";

    int minLength() default 6;          // configurable per use

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}