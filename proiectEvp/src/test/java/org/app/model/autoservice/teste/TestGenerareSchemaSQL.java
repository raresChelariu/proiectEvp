package org.app.model.autoservice.teste;

import jakarta.persistence.*;

/*
 * Generarea schemei SQL din modelul de entitati.
 * In persistence.xml:
 *   jakarta.persistence.schema-generation.database.action = drop-and-create
 *     -> tabelele sunt (re)create in baza de date serviceauto
 *   jakarta.persistence.schema-generation.scripts.action = create
 *     -> comenzile CREATE TABLE sunt salvate si in fisierul schema-serviceauto.sql
 */
public class TestGenerareSchemaSQL {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ServiceAutoJPA");
        EntityManager em = emf.createEntityManager();

        System.out.println("Entitati mapate in unitatea de persistenta ServiceAutoJPA:");
        em.getMetamodel().getEntities().stream()
                .map(e -> e.getName())
                .sorted()
                .forEach(nume -> System.out.println(" - " + nume));

        em.close();
        emf.close();
    }
}
