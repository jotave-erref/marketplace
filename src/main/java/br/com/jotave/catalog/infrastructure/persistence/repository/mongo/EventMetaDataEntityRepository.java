package br.com.jotave.catalog.infrastructure.persistence.repository.mongo;

import br.com.jotave.catalog.infrastructure.persistence.entity.EventMetaData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;
import java.util.UUID;

@RepositoryRestResource
public interface EventMetaDataEntityRepository extends MongoRepository<EventMetaData, String> {

    Optional<EventMetaData> findByEventId(UUID eventId);
}
