package br.com.jotave.catalog.application.dto;

import br.com.jotave.catalog.domain.Event;
import br.com.jotave.catalog.domain.EventMetaDataDomain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record EventOutput(String eventId, String title, Instant date, EventMetaDataOutput metaData) {

    public record EventMetaDataOutput(String description, Map<String, Object> techinicalRequiriments, Map<String, List<SeatOutput>> seats) {

        public record SeatOutput(String seatId, String sectorId, BigDecimal price) {

        }

        public static EventMetaDataOutput from(EventMetaDataDomain metaData){
            Map<String, List<EventMetaDataOutput.SeatOutput>> seats =
                    metaData.seats().entrySet().stream()
                            .collect(Collectors.toMap(
                                    entry -> entry.getKey().getSectorId().name(),
                                    entry -> entry.getValue().stream()
                                            .map(seat -> new EventOutput.EventMetaDataOutput.SeatOutput(
                                                    seat.getSeatId().seatNumber(),
                                                    seat.getSectorId().name(),
                                                    entry.getKey().getPrice()
                                            ))
                                            .toList()
                            ));

            return new EventOutput.EventMetaDataOutput(
                    metaData.eventDescription(),
                    metaData.techinicalRequiriments(),
                    seats
            );

        }

    }



    public static EventOutput from(Event event){
        return new EventOutput(
                event.getEventId().eventId().toString(),
                event.getTitle(),
                event.getDate(),
                event.getMetaData()
                        .map(EventMetaDataOutput::from)
                        .orElse(null)
        );
    }
}

