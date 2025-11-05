package com.learning.webflux;

import java.util.Objects;

public record Customer(int customerId, int tenure) {

    public Customer {
        Objects.requireNonNull(customerId);

        if (tenure < 0){
            throw new RuntimeException(" invalid entry..");
        }
    }
}
