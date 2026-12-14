package br.com.jotave.catalog.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class Sector {

    private SectorId sectorId;

    private BigDecimal price;

    public Sector(SectorId sectorId, BigDecimal price) {
        this.sectorId = sectorId;
        this.price = price;
    }
}
