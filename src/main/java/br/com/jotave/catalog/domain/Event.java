package br.com.jotave.catalog.domain;

import lombok.Getter;
import lombok.Setter;


import java.time.Instant;
import java.util.Optional;

@Getter
@Setter
public class Event {

    private EventId eventId;

    private String title;
    private Instant date;
    private Optional<EventMetaDataDomain> metaData;

    public Event(EventId eventId, String title, Instant date, Optional<EventMetaDataDomain> metaData) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.metaData = metaData;
    }
}
