package org.app.model.autoservice.repository;

import java.util.List;

/*
 * Definitia generica a unei componente Repository: operatiile comune (cautare + CRUD)
 * pentru orice tip de entitate T cu identificatorul de tip ID.
 */
public interface IRepository<T, ID> {

    /* Operatii de cautare conventionale */
    T getDupaId(ID id);

    List<T> getAll();

    Long getNumar();

    /* Operatii CRUD tranzactionale */
    // insert (persist) daca entitatea nu exista in baza de date, altfel update (merge)
    T salveaza(T entitate);

    void sterge(T entitate);

    void stergeToate();

    // reincarca starea entitatii din baza de date
    void refresh(T entitate);
}
