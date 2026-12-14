package br.com.jotave.registration.infrastructure.persistence.entity.projections;

import br.com.jotave.registration.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "excerpt", types = CustomerEntity.class)
public interface CustomerExcerpt {

    String getFirstName();
    String getLastName();

    @Value("#{target.address?.toString()}")
    String getAddress();

}
