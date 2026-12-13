package org.app.model.autoservice.teste;

import org.app.model.autoservice.*;
import org.app.model.autoservice.repository.*;

import java.time.LocalDate;

/*
 * Test pentru componentele Repository: nu exista dependente/importuri directe catre cadrul JPA,
 * toata logica de persistenta (EntityManager, tranzactii, JPQL) este izolata in repository-uri.
 */
public class TestRepository {

    public static void main(String[] args) {
        RepositoryClienti repositoryClienti = new RepositoryClienti();
        // toate repository-urile folosesc acelasi EntityManager (acelasi context de persistenta)
        var entityManager = repositoryClienti.getEntityManager();
        IRepositoryComenzi repositoryComenzi = new RepositoryComenzi(entityManager);
        IRepository<Mecanic, Integer> repositoryMecanici = new RepositoryJPA<>(Mecanic.class, entityManager);
        IRepository<Piesa, Integer> repositoryPiese = new RepositoryJPA<>(Piesa.class, entityManager);

        // Clean-up (comenzile inaintea clientilor, din cauza cheilor straine)
        repositoryComenzi.stergeToate();
        repositoryClienti.stergeToate();
        repositoryMecanici.stergeToate();
        repositoryPiese.stergeToate();

        // Create
        Client c1 = new Client(101, "Popescu", "Ion", "0722111222", "ion.popescu@mail.ro",
                "Iasi", LocalDate.of(2024, 3, 15), 120);
        c1.adaugaVehicul(new Vehicul(101, "IS-10-AAA", "Dacia", "Duster", 2021));
        Client c2 = new Client(102, "Ionescu", "Maria", "0733444555", "maria.ionescu@mail.ro",
                "Iasi", LocalDate.of(2025, 9, 1), 40);
        Client c3 = new Client(103, "Vasilescu", "Dan", "0755666777", "dan.vasilescu@mail.ro",
                "Vaslui", LocalDate.of(2026, 1, 20), 0);
        repositoryClienti.salveaza(c1);
        repositoryClienti.salveaza(c2);
        repositoryClienti.salveaza(c3);

        // Read after create
        System.out.println("\nLista clienti persistenti/salvati in baza de date (" + repositoryClienti.getNumar() + ")");
        repositoryClienti.getAll().forEach(c -> System.out.println(" " + c));

        // Update: un obiect nou cu acelasi id (ca un formular de editare) -> merge
        Client c2Modificat = new Client(102, "Ionescu", "Maria", "0733444555", "maria.ionescu@service.ro",
                "Iasi, Bd. Independentei 5", LocalDate.of(2025, 9, 1), 75);
        repositoryClienti.salveaza(c2Modificat);
        System.out.println("\nClient 102 dupa update: " + repositoryClienti.getDupaId(102));

        // Cautari specifice
        System.out.println("\nCautare dupa nume 'escu':");
        repositoryClienti.getClientiDupaNume("escu").forEach(c -> System.out.println(" " + c.getNumeComplet()));
        System.out.println("Cautare dupa email: " + repositoryClienti.getClientDupaEmail("dan.vasilescu@mail.ro").getNumeComplet());

        // Delete
        repositoryClienti.sterge(repositoryClienti.getDupaId(103));
        System.out.println("\nDupa stergerea clientului 103: " + repositoryClienti.getNumar() + " clienti");

        // Agregatul ComandaService-Manopera
        Mecanic m1 = repositoryMecanici.salveaza(new Mecanic(201, "Georgescu", "Andrei", "0744000111",
                "andrei@service.ro", LocalDate.of(2018, 5, 2), 5000.0, "Motoare diesel", 150.0, 8));
        Piesa p1 = repositoryPiese.salveaza(new Piesa(301, "FLT-ULEI", "Filtru ulei", 45.0, 30));

        ComandaService cmd = new ComandaService(401, LocalDate.of(2026, 12, 1),
                repositoryClienti.getDupaId(101).getVehicule().getFirst(), m1, null);
        cmd.adaugaPiesa(p1);
        Manopera revizie = new Manopera("Revizie", 1.0, 150.0);
        cmd.adaugaManopera(revizie);
        cmd.adaugaManopera(new Manopera("Diagnoza", 0.5, 150.0));
        repositoryComenzi.salveaza(cmd);

        System.out.println("\nComenzi INREGISTRATA:");
        repositoryComenzi.getComenziDupaStatus(StatusComanda.INREGISTRATA).forEach(c -> System.out.println(
                " " + c.getId() + " | " + c.getVehicul().getNrInmatriculare() + " | manopere: "
                        + c.getManopere().size() + " | cost: " + c.calculeazaCost()));

        // Update agregat: stergem o manopera (orphanRemoval) si schimbam statusul
        ComandaService cmdPersistenta = repositoryComenzi.getDupaId(401);
        cmdPersistenta.stergeManopera(revizie);
        cmdPersistenta.setStatus(StatusComanda.IN_LUCRU);
        repositoryComenzi.salveaza(cmdPersistenta);

        System.out.println("\nComenzi pentru vehiculul IS-10-AAA:");
        repositoryComenzi.getComenziVehicul("IS-10-AAA").forEach(c -> System.out.println(
                " " + c.getId() + " | " + c.getStatus() + " | manopere: " + c.getManopere().size()
                        + " | cost: " + c.calculeazaCost()));

        System.out.println("\nLista finala clienti persistenti/salvati in baza de date");
        repositoryClienti.getAll().stream()
                .forEach(c -> System.out.println(" Id: " + c.getId() + ", nume: " + c.getNumeComplet()
                        + ", puncte: " + c.getPuncteFidelitate()));

        RepositoryJPA.getEntityManagerFactory().close();
    }
}
