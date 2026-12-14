package br.com.jotave.catalog.application;

import br.com.jotave.catalog.domain.Event;
import br.com.jotave.catalog.infrastructure.persistence.repository.mongo.MongoEventMetaDataRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EventEnricher {

    private final MongoEventMetaDataRepository metaDataRepository;

    public EventEnricher(MongoEventMetaDataRepository metaDataRepository) {
        this.metaDataRepository = metaDataRepository;
    }

    @Async
    public CompletableFuture<Event> enrichEvent(Event event) {
        var metaData = metaDataRepository.findByEventId(event.getEventId());
        event.setMetaData(metaData);
        return CompletableFuture.completedFuture(event);
    }

}
