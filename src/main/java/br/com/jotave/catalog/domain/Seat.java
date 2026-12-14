package br.com.jotave.catalog.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seat {
    private SeatId seatId;

    private SectorId sectorId;

    public Seat(SeatId seatId, SectorId sectorId) {
        this.seatId = seatId;
        this.sectorId = sectorId;
    }
}
