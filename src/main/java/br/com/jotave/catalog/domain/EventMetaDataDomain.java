package br.com.jotave.catalog.domain;

import java.util.List;
import java.util.Map;

public record EventMetaDataDomain(String eventDescription,
                                  Map<String, Object> techinicalRequiriments,
                                  Map<Sector, List<Seat>> seats) {
}
