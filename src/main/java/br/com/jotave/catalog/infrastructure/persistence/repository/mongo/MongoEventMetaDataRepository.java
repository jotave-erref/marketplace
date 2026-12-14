package br.com.jotave.catalog.infrastructure.persistence.repository.mongo;

import br.com.jotave.catalog.domain.*;
import br.com.jotave.catalog.infrastructure.persistence.entity.EventMetaData;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class MongoEventMetaDataRepository implements EventMetaDataRepository {

    private final EventMetaDataEntityRepository repository;

    public MongoEventMetaDataRepository(EventMetaDataEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<EventMetaDataDomain> findByEventId(EventId eventId) {
        return repository.findByEventId(eventId.eventId()).map(MongoEventMetaDataRepository::mapper);
    }

    public static EventMetaDataDomain mapper(EventMetaData entity) {
        var sectors = entity.getSectors().stream()
                .map(MongoEventMetaDataRepository::mapper)
                .collect(Collectors.toMap(
                        sector -> sector.getSectorId().name(),
                        Function.identity()
                ));

        System.out.println("Setores cadastrados:");

        sectors.forEach((key, value) ->
                System.out.println("Setor: " + key)
        );

        var seats = entity.getSeats().stream()
                .map(MongoEventMetaDataRepository::mapper)
                .collect(Collectors.groupingBy(
                        seat -> sectors.get(seat.getSectorId().name())
                ));

        return new EventMetaDataDomain(
                entity.getEventDescription(),
                entity.getTechinicalMetadata(),
                seats);

    }

    public static Seat mapper(EventMetaData.Seats entity) {
        return new Seat(new SeatId(entity.getCode()), new SectorId(entity.getSectorName()));
    }

    public static Sector mapper(EventMetaData.Sector entity) {
        return new Sector(new SectorId(entity.getName()), entity.getPrice());
    }
}
