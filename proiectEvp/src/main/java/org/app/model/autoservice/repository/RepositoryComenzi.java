package org.app.model.autoservice.repository;

import jakarta.persistence.EntityManager;
import org.app.model.autoservice.ComandaService;
import org.app.model.autoservice.StatusComanda;

import java.util.List;

public class RepositoryComenzi extends RepositoryJPA<ComandaService, Integer> implements IRepositoryComenzi {

    public RepositoryComenzi() {
        super(ComandaService.class);
    }

    public RepositoryComenzi(EntityManager entityManager) {
        super(ComandaService.class, entityManager);
    }

    /* Operatii de cautare specifice */

    @Override
    public List<ComandaService> getComenziDupaStatus(StatusComanda status) {
        return entityManager
                .createQuery("SELECT c FROM ComandaService c WHERE c.status = :status ORDER BY c.id",
                        ComandaService.class)
                .setParameter("status", status)
                .getResultList();
    }

    @Override
    public List<ComandaService> getComenziVehicul(String nrInmatriculare) {
        return entityManager
                .createQuery("SELECT c FROM ComandaService c "
                        + "WHERE c.vehicul.nrInmatriculare = :nr ORDER BY c.dataIntrare",
                        ComandaService.class)
                .setParameter("nr", nrInmatriculare)
                .getResultList();
    }
}
