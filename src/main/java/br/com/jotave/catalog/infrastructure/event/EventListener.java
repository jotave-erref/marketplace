package br.com.jotave.catalog.infrastructure.event;

import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;

import java.util.logging.Logger;

public class EventListener {

    private static Logger logger = Logger.getLogger(EventListener.class.getName());

    @PostPersist
    public void onEventCreated(Object entity) {
        logger.info("Event created via @PostPersist: " + entity.toString());
    }

    @PostUpdate
    public void onEventUpdated(Object entity) {
        logger.info("Event updated via @PostPersist: " + entity.toString());
    }

    @PostRemove
    public void onEventDeleted(Object entity) {
        logger.info("Event deleted via @PostPersist: " + entity.toString());
    }
}
