package com.learning.webflux.annotation;

import com.learning.webflux.model.ValuesValidations;
import jakarta.validation.Constraint;

import java.lang.annotation.*;


@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
//@Constraint(validatedBy = ValuesValidations.class)
public @interface Extractor {


}
