package br.com.jotave.catalog.application;

import br.com.jotave.catalog.domain.Event;
import br.com.jotave.catalog.infrastructure.persistence.repository.mongo.MongoEventMetaDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EventEnricher {

    private final MongoEventMetaDataRepository metaDataRepository;

    private final Logger logger = LoggerFactory.getLogger(EventEnricher.class);

    public EventEnricher(MongoEventMetaDataRepository metaDataRepository) {
        this.metaDataRepository = metaDataRepository;
    }

    @Async
    public CompletableFuture<Event> enrichEvent(Event event) {
        var metaData = metaDataRepository.findByEventId(event.getEventId());
        event.setMetaData(metaData);
        logger.warn("Enriched event {} with metadata {}", event.getEventId(), metaData.isPresent() ? "found" : "not found");

        return CompletableFuture.completedFuture(event);

    }

}
