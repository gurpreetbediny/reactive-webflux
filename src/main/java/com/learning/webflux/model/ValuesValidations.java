package com.learning.webflux.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

@Component
public class ValuesValidations {

    @NotNull
    int id;
    @NotNull
    String name;
    @NotBlank
    String address;
}
