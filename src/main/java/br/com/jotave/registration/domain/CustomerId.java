package br.com.jotave.registration.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public record CustomerId(UUID customerId) {

    public CustomerId{
        Assert.notNull(customerId, "Id must not be null");
    }

    public CustomerId (){
        this(UUID.randomUUID());
    }
}
