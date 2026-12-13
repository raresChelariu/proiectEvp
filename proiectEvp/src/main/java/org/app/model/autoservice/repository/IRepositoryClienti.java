package org.app.model.autoservice.repository;

import org.app.model.autoservice.Client;

import java.util.List;

public interface IRepositoryClienti extends IRepository<Client, Integer> {

    // cautare dupa o parte din nume sau prenume (fara diferente litere mari/mici)
    List<Client> getClientiDupaNume(String nume);

    Client getClientDupaEmail(String email);
}
