package br.com.jotave.registration.infrastructure.persistence.repository;

import br.com.jotave.registration.infrastructure.persistence.entity.CustomerEntity;
import br.com.jotave.registration.infrastructure.persistence.entity.projections.CustomerExcerpt;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;
import java.util.UUID;

@RepositoryRestResource(excerptProjection = CustomerExcerpt.class)
public interface CustomerEntityRepository extends PagingAndSortingRepository<CustomerEntity, UUID>,  CrudRepository<CustomerEntity, UUID> {

    List<CustomerEntity> findByFirstNameStartingWithIgnoreCase(@Param("firstName") String firstName);

    @Override
    @RestResource(exported = false)
    void deleteById(UUID uuid);
}


