package br.com.jotave.registration.infrastructure.event;

import br.com.jotave.registration.infrastructure.persistence.entity.CustomerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.HandleAfterDelete;
import org.springframework.data.rest.core.annotation.HandleAfterSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@RepositoryEventHandler
@Component
public class CustomerEventHandler {

    private static final Logger logger = LoggerFactory.getLogger(CustomerEventHandler.class);

    @HandleAfterSave
    public void handleAfterSave(CustomerEntity customer) {
        logger.warn("CustomerEventHandler#HandleAfterSave: Customer saved with ID: {}", customer.getId());
    }

    @HandleAfterCreate
    public void handleAfterCreate(CustomerEntity customer) {
        logger.warn("CustomerEventHandler#HandleAfterCreate: Customer created with ID: {}", customer.getId());
    }

    @HandleAfterDelete
    public void handleAfterDelete(CustomerEntity customer) {
        logger.warn("CustomerEventHandler#HandleAfterDelete: Customer deleted with ID: {}", customer.getId());
    }
}
