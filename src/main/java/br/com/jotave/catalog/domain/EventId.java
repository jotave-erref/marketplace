package br.com.jotave.catalog.domain;

import java.util.UUID;

public record EventId(UUID eventId) {

    public EventId() {
        this(UUID.randomUUID());
    }
}
