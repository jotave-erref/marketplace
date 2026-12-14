package br.com.jotave.catalog.infrastructure.event;

import br.com.jotave.catalog.infrastructure.persistence.entity.EventMetaData;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.AfterDeleteEvent;
import org.springframework.data.mongodb.core.mapping.event.AfterSaveEvent;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class EventMetaDataEventListener extends AbstractMongoEventListener<EventMetaData> {

    private static Logger logger = Logger.getLogger(EventMetaDataEventListener.class.getName());

    @Override
    public void onAfterSave(AfterSaveEvent<EventMetaData> eventMetaData) {
        logger.info("EventMetaData saved: " + eventMetaData.toString());
    }

    @Override
    public void onAfterDelete(AfterDeleteEvent<EventMetaData> eventMetaData) {
        logger.info("EventMetaData deleted: " + eventMetaData.toString());
    }
}
