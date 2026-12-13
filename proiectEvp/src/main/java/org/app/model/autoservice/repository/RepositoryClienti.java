package org.app.model.autoservice.repository;

import jakarta.persistence.EntityManager;
import org.app.model.autoservice.Client;

import java.util.List;

public class RepositoryClienti extends RepositoryJPA<Client, Integer> implements IRepositoryClienti {

    public RepositoryClienti() {
        super(Client.class);
    }

    public RepositoryClienti(EntityManager entityManager) {
        super(Client.class, entityManager);
    }

    /* Operatii de cautare specifice */

    @Override
    public List<Client> getClientiDupaNume(String nume) {
        return entityManager
                .createQuery("SELECT c FROM Client c "
                        + "WHERE LOWER(c.nume) LIKE :text OR LOWER(c.prenume) LIKE :text "
                        + "ORDER BY c.id", Client.class)
                .setParameter("text", "%" + nume.toLowerCase() + "%")
                .getResultList();
    }

    @Override
    public Client getClientDupaEmail(String email) {
        return entityManager
                .createQuery("SELECT c FROM Client c WHERE c.email = :email", Client.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}
