package br.com.jotave.catalog.application;

import br.com.jotave.catalog.application.dto.EventOutput;
import br.com.jotave.catalog.infrastructure.persistence.repository.jpa.JpaEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;


@Service
public class ShowCaseUseCase {

    private final JpaEventRepository eventRepository;

    private final EventEnricher eventEnricher;

    private final Logger logger = LoggerFactory.getLogger(ShowCaseUseCase.class);

    public ShowCaseUseCase(JpaEventRepository eventRepository, EventEnricher eventEnricher) {
        this.eventRepository = eventRepository;
        this.eventEnricher = eventEnricher;
    }

    public List<EventOutput> execute(){
        var futures = eventRepository.findAll().stream()
                .map(eventEnricher::enrichEvent).toList();

        var events = futures.stream()
                .map(CompletableFuture::join)
                .map(EventOutput::from)
                .toList();

        logger.warn("Returning {} events for showcase", events.size());

        return events;

    }
}
