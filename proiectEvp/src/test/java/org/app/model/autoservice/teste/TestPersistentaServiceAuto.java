package org.app.model.autoservice.teste;

import jakarta.persistence.*;
import org.app.model.autoservice.*;

import java.time.LocalDate;
import java.util.List;

/*
 * Test JPA: instantierea entitatilor si generarea tranzactionala de inregistrari
 * in tabelele schemei SQL (create -> read -> update).
 */
public class TestPersistentaServiceAuto {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ServiceAutoJPA");
        EntityManager em = emf.createEntityManager();

        // Clean-up (ordinea conteaza din cauza cheilor straine)
        em.getTransaction().begin();
        em.createQuery("SELECT f FROM Factura f", Factura.class).getResultList().forEach(em::remove);
        em.createQuery("SELECT c FROM ComandaService c", ComandaService.class).getResultList().forEach(em::remove);
        em.createQuery("SELECT p FROM Persoana p", Persoana.class).getResultList().forEach(em::remove);
        em.createQuery("SELECT p FROM Piesa p", Piesa.class).getResultList().forEach(em::remove);
        em.getTransaction().commit();

        // Create - Clienti (vehiculele sunt salvate in cascada)
        Client c1 = new Client(1, "Popescu", "Ion", "0722111222", "ion.popescu@mail.ro",
                "Iasi, Str. Lapusneanu 10", LocalDate.of(2024, 3, 15), 120);
        Client c2 = new Client(2, "Ionescu", "Maria", "0733444555", "maria.ionescu@mail.ro",
                "Iasi, Bd. Independentei 5", LocalDate.of(2025, 9, 1), 40);
        Vehicul v1 = new Vehicul(1, "IS-01-ABC", "Dacia", "Logan", 2017);
        Vehicul v2 = new Vehicul(2, "IS-22-XYZ", "Volkswagen", "Golf", 2020);
        Vehicul v3 = new Vehicul(3, "IS-99-MRI", "Skoda", "Octavia", 2015);
        c1.adaugaVehicul(v1);
        c1.adaugaVehicul(v3);
        c2.adaugaVehicul(v2);

        em.getTransaction().begin();
        em.persist(c1);
        em.persist(c2);
        em.getTransaction().commit();

        // Create - Angajati (subclase ale ierarhiei Persoana-Angajat)
        Mecanic m1 = new Mecanic(3, "Georgescu", "Andrei", "0744000111", "andrei@service.ro",
                LocalDate.of(2018, 5, 2), 5000.0, "Motoare diesel", 150.0, 8);
        Mecanic m2 = new Mecanic(4, "Dumitru", "Vlad", "0744000222", "vlad@service.ro",
                LocalDate.of(2023, 1, 10), 4200.0, "Electrica auto", 130.0, 2);
        Receptioner r1 = new Receptioner(5, "Stan", "Elena", "0744000333", "elena@service.ro",
                LocalDate.of(2021, 7, 20), 3800.0, "Dimineata", 25.0);

        em.getTransaction().begin();
        em.persist(m1);
        em.persist(m2);
        em.persist(r1);
        em.getTransaction().commit();

        // Create - Piese
        Piesa p1 = new Piesa(1, "FLT-ULEI", "Filtru ulei", 45.0, 30);
        Piesa p2 = new Piesa(2, "ULEI-5W30", "Ulei motor 5W30 4L", 220.0, 15);
        Piesa p3 = new Piesa(3, "PLC-FRANA", "Set placute frana", 310.0, 8);
        Piesa p4 = new Piesa(4, "BAT-70AH", "Baterie 70Ah", 480.0, 5);

        em.getTransaction().begin();
        em.persist(p1);
        em.persist(p2);
        em.persist(p3);
        em.persist(p4);
        em.getTransaction().commit();

        // Create - Comenzi service (manoperele sunt salvate in cascada;
        // stocul pieselor si nr. de comenzi ale receptionerului sunt actualizate la commit)
        ComandaService cmd1 = new ComandaService(1, LocalDate.of(2026, 11, 10), v1, m1, r1);
        cmd1.adaugaPiesa(p1);
        cmd1.adaugaPiesa(p2);
        cmd1.adaugaPiesa(p3);
        cmd1.adaugaManopera(new Manopera("Schimb ulei si filtru", 0.5, 150.0));
        cmd1.adaugaManopera(new Manopera("Inlocuire placute frana", 1.5, 150.0));
        cmd1.setStatus(StatusComanda.FINALIZATA);

        ComandaService cmd2 = new ComandaService(2, LocalDate.of(2026, 11, 12), v2, m2, r1);
        cmd2.adaugaPiesa(p4);
        cmd2.adaugaManopera(new Manopera("Diagnoza electrica", 1.0, 130.0));
        cmd2.setStatus(StatusComanda.IN_LUCRU);

        em.getTransaction().begin();
        em.persist(cmd1);
        em.persist(cmd2);
        em.getTransaction().commit();

        // Create - Facturi
        Factura f1 = new Factura(1, "SRV-2026-0001", LocalDate.of(2026, 11, 14), cmd1);
        f1.setPlatita(true);
        Factura f2 = new Factura(2, "SRV-2026-0002", LocalDate.of(2026, 11, 15), cmd2);

        em.getTransaction().begin();
        em.persist(f1);
        em.persist(f2);
        em.getTransaction().commit();

        // Read after create: golim contextul de persistenta pentru a citi efectiv din baza de date
        em.clear();
        afiseazaDate(em);

        // Update: comanda 2 este finalizata si predata, iar factura ei este platita
        em.getTransaction().begin();
        ComandaService cmdDeActualizat = em.find(ComandaService.class, 2);
        cmdDeActualizat.setStatus(StatusComanda.PREDATA);
        Factura facturaDeActualizat = em.find(Factura.class, 2);
        facturaDeActualizat.setPlatita(true);
        em.getTransaction().commit();

        em.clear();
        System.out.println("\nDupa update:");
        System.out.println("Comanda 2 status: " + em.find(ComandaService.class, 2).getStatus());
        System.out.println("Factura 2 platita: " + em.find(Factura.class, 2).getPlatita());

        // Numarul de inregistrari pe entitati
        System.out.println("\nNumar inregistrari:");
        for (Class<?> clasa : List.of(Persoana.class, Client.class, Angajat.class, Mecanic.class,
                Receptioner.class, Vehicul.class, Piesa.class, ComandaService.class,
                Manopera.class, Factura.class)) {
            Long numar = em.createQuery("SELECT COUNT(o) FROM " + clasa.getSimpleName() + " o", Long.class)
                    .getSingleResult();
            System.out.println(" " + clasa.getSimpleName() + ": " + numar);
        }

        em.close();
        emf.close();
    }

    private static void afiseazaDate(EntityManager em) {
        System.out.println("\nLista clienti persistenti/salvati in baza de date");
        for (Client c : em.createQuery("SELECT c FROM Client c ORDER BY c.id", Client.class).getResultList()) {
            System.out.println("[" + c.getId() + "] " + c.getNumeComplet() + " | " + c.getEmail()
                    + " | puncte: " + c.getPuncteFidelitate());
            for (Vehicul v : c.getVehicule()) {
                System.out.println("      vehicul: " + v.getNrInmatriculare() + " " + v.getMarca() + " " + v.getModel());
            }
        }

        // Interogare polimorfica: rezultatul contine instante ale tuturor subclaselor
        System.out.println("\nLista persoane (interogare polimorfica pe ierarhia Persoana)");
        for (Persoana p : em.createQuery("SELECT p FROM Persoana p ORDER BY p.id", Persoana.class).getResultList()) {
            String rol = switch (p) {
                case Mecanic m -> "Mecanic (" + m.getSpecializare() + ", salariu " + m.calculeazaSalariu() + ")";
                case Receptioner r -> "Receptioner (tura " + r.getTura() + ", " + r.getNrComenziPreluate()
                        + " comenzi preluate, salariu " + r.calculeazaSalariu() + ")";
                case Client c -> "Client (" + c.getVehicule().size() + " vehicule)";
                default -> "Necunoscut";
            };
            System.out.println("[" + p.getId() + "] " + p.getNumeComplet() + " -> " + rol);
        }

        System.out.println("\nLista piese (stoc actualizat)");
        for (Piesa p : em.createQuery("SELECT p FROM Piesa p ORDER BY p.id", Piesa.class).getResultList()) {
            System.out.println("[" + p.getId() + "] " + p.getCod() + " " + p.getDenumire() + " | stoc: " + p.getStoc());
        }

        System.out.println("\nLista comenzi service");
        for (ComandaService cmd : em.createQuery("SELECT c FROM ComandaService c ORDER BY c.id",
                ComandaService.class).getResultList()) {
            System.out.println("[" + cmd.getId() + "] " + cmd.getDataIntrare() + " | " + cmd.getStatus()
                    + " | vehicul: " + cmd.getVehicul().getNrInmatriculare()
                    + " | mecanic: " + cmd.getMecanic().getNumeComplet());
            cmd.getPiese().forEach(p -> System.out.println("      piesa:    " + p.getDenumire() + " " + p.getPretUnitar()));
            cmd.getManopere().forEach(m -> System.out.println("      manopera: [" + m.getId() + "] "
                    + m.getDenumire() + " " + m.calculeazaCost()));
            System.out.println("      cost total (fara TVA): " + cmd.calculeazaCost() + " lei");
        }

        System.out.println("\nLista facturi");
        for (Factura f : em.createQuery("SELECT f FROM Factura f ORDER BY f.id", Factura.class).getResultList()) {
            System.out.println(f.getNumar() + " | " + f.getDataEmiterii()
                    + " | client: " + f.getComanda().getVehicul().getProprietar().getNumeComplet()
                    + " | total: " + f.calculeazaTotal()
                    + " | platita: " + (f.getPlatita() ? "DA" : "NU"));
        }
    }
}
