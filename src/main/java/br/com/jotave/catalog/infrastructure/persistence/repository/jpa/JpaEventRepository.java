package br.com.jotave.catalog.infrastructure.persistence.repository.jpa;

import br.com.jotave.catalog.domain.Event;
import br.com.jotave.catalog.domain.EventId;
import br.com.jotave.catalog.domain.EventRepository;
import br.com.jotave.catalog.infrastructure.persistence.entity.EventEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class JpaEventRepository implements EventRepository {

    private final JpaEventEntityRepository eventEntityRepository;

    public JpaEventRepository(JpaEventEntityRepository eventEntityRepository) {
        this.eventEntityRepository = eventEntityRepository;
    }

    @Override
    public List<Event> findAll() {
        var iterable = eventEntityRepository.findAll();
        return StreamSupport.stream(iterable.spliterator(), false)
                .map(JpaEventRepository::mapper)
                .toList();
    }

    private static Event mapper(EventEntity entity) {
        return new Event(new EventId(entity.getId()), entity.getTitle(), entity.getDate(), Optional.empty());
    }
}
