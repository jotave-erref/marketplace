package br.com.jotave.catalog.infrastructure.persistence.repository.jpa;

import br.com.jotave.catalog.infrastructure.persistence.entity.EventEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.UUID;

@RepositoryRestResource
public interface JpaEventEntityRepository extends CrudRepository<EventEntity, UUID> {
}
