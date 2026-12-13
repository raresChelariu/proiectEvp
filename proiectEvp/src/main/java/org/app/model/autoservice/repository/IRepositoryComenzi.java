package org.app.model.autoservice.repository;

import org.app.model.autoservice.ComandaService;
import org.app.model.autoservice.StatusComanda;

import java.util.List;

/*
 * Repository pentru agregatul ComandaService-Manopera
 * (manoperele sunt salvate/sterse in cascada impreuna cu comanda).
 */
public interface IRepositoryComenzi extends IRepository<ComandaService, Integer> {

    List<ComandaService> getComenziDupaStatus(StatusComanda status);

    List<ComandaService> getComenziVehicul(String nrInmatriculare);
}
