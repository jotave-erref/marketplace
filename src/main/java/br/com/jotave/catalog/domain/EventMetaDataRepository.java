package br.com.jotave.catalog.domain;

import java.util.Optional;

public interface EventMetaDataRepository {

    Optional<EventMetaDataDomain> findByEventId(EventId eventId);
}
