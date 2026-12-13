package org.app.model.autoservice;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Client c1 = new Client(1, "Popescu", "Ion", "0722111222", "ion.popescu@mail.ro",
                "Iasi, Str. Lapusneanu 10", LocalDate.of(2024, 3, 15), 120);
        Client c2 = new Client(2, "Ionescu", "Maria", "0733444555", "maria.ionescu@mail.ro",
                "Iasi, Bd. Independentei 5", LocalDate.of(2025, 9, 1), 40);

        Mecanic m1 = new Mecanic(3, "Georgescu", "Andrei", "0744000111", "andrei@service.ro",
                LocalDate.of(2018, 5, 2), 5000.0, "Motoare diesel", 150.0, 8);
        Mecanic m2 = new Mecanic(4, "Dumitru", "Vlad", "0744000222", "vlad@service.ro",
                LocalDate.of(2023, 1, 10), 4200.0, "Electrica auto", 130.0, 2);
        Receptioner r1 = new Receptioner(5, "Stan", "Elena", "0744000333", "elena@service.ro",
                LocalDate.of(2021, 7, 20), 3800.0, "Dimineata", 25.0);

        Vehicul v1 = new Vehicul(1, "IS-01-ABC", "Dacia", "Logan", 2017);
        Vehicul v2 = new Vehicul(2, "IS-22-XYZ", "Volkswagen", "Golf", 2020);
        Vehicul v3 = new Vehicul(3, "IS-99-MRI", "Skoda", "Octavia", 2015);
        c1.adaugaVehicul(v1);
        c1.adaugaVehicul(v3);
        c2.adaugaVehicul(v2);

        Piesa p1 = new Piesa(1, "FLT-ULEI", "Filtru ulei", 45.0, 30);
        Piesa p2 = new Piesa(2, "ULEI-5W30", "Ulei motor 5W30 4", 220.0, 15);
        Piesa p3 = new Piesa(3, "PLC-FRANA", "Set placute frana", 310.0, 8);
        Piesa p4 = new Piesa(4, "BAT-70AH", "Baterie 70Ah", 480.0, 5);

        Manopera mo1 = new Manopera("Schimb ulei si filtru", 0.5, 150.0);
        Manopera mo2 = new Manopera("Inlocuire placute frana", 1.5, 150.0);
        Manopera mo3 = new Manopera("Diagnoza electrica", 1.0, 130.0);

        ComandaService cmd1 = new ComandaService(1, LocalDate.of(2026, 11, 10), v1, m1, r1);
        cmd1.adaugaPiesa(p1);
        cmd1.adaugaPiesa(p2);
        cmd1.adaugaPiesa(p3);
        cmd1.adaugaManopera(mo1);
        cmd1.adaugaManopera(mo2);

        ComandaService cmd2 = new ComandaService(2, LocalDate.of(2026, 11, 12), v2, m2, r1);
        cmd2.adaugaPiesa(p4);
        cmd2.adaugaManopera(mo3);

        cmd1.setStatus(StatusComanda.FINALIZATA);
        cmd2.setStatus(StatusComanda.IN_LUCRU);

        Factura f1 = new Factura(1, "SRV-2026-0001", LocalDate.of(2026, 11, 14), cmd1);
        f1.setPlatita(true);
        Factura f2 = new Factura(2, "SRV-2026-0002", LocalDate.of(2026, 11, 15), cmd2);

        System.out.println("Afisare - Clienti");
        for (Client c : List.of(c1, c2)) {
            System.out.println("[" + c.getId() + "] " + c.getNumeComplet() + " | tel: " + c.getTelefon()
                    + " | " + c.getEmail() + " | adresa: " + c.getAdresa()
                    + " | inregistrat: " + c.getDataInregistrare()
                    + " | puncte: " + c.getPuncteFidelitate()
                    + " | vehicule: " + c.getVehicule().size());
        }

        System.out.println("Afisare - Vehicule");
        for (Client c : List.of(c1, c2)) {
            for (Vehicul v : c.getVehicule()) {
                System.out.println("[" + v.getId() + "] " + v.getNrInmatriculare() + " | " + v.getMarca()
                        + " " + v.getModel() + " (" + v.getAnFabricatie() + ") | proprietar: "
                        + v.getProprietar().getNumeComplet());
            }
        }

        System.out.println("Afisare - Piese");
        for (Piesa p : List.of(p1, p2, p3, p4)) {
            System.out.println("[" + p.getId() + "] " + p.getCod() + " " + p.getDenumire()
                    + " pret: " + p.getPretUnitar() + " | stoc: " + p.getStoc());
        }

        System.out.println("Afisare - Manopere");
        for (Manopera m : List.of(mo1, mo2, mo3)) {
            System.out.println(m.getDenumire() + " " + m.getDurataOre() + "h x "
                    + m.getPretPeOra() + " = " + m.calculeazaCost() + " lei");
        }

        System.out.println("Afisare - Comenzi service");
        for (ComandaService cmd : List.of(cmd1, cmd2)) {
            System.out.println("[" + cmd.getId() + "] " + cmd.getDataIntrare() + " | status: " + cmd.getStatus()
                    + " | vehicul: " + cmd.getVehicul().getNrInmatriculare()
                    + " | mecanic: " + cmd.getMecanic().getNumeComplet()
                    + " | receptioner: " + cmd.getReceptioner().getNumeComplet());
            for (Piesa p : cmd.getPiese()) {
                System.out.println("      piesa:    " + p.getDenumire() + " " + p.getPretUnitar());
            }
            for (Manopera m : cmd.getManopere()) {
                System.out.println("      manopera: " + m.getDenumire() + " " + m.calculeazaCost());
            }
            System.out.println("      cost total (fara TVA): " + cmd.calculeazaCost() + " lei");
        }

        System.out.println("Afisare - Facturi");
        for (Factura f : List.of(f1, f2)) {
            System.out.println(f.getNumar() + " | " + f.getDataEmiterii()
                    + " | client: " + f.getComanda().getVehicul().getProprietar().getNumeComplet()
                    + " | subtotal: " + f.getComanda().calculeazaCost()
                    + " | TVA: " + f.calculeazaTva()
                    + " | total: " + f.calculeazaTotal()
                    + " | platita: " + (f.getPlatita() ? "DA" : "NU"));
        }

        System.out.println("Afisare - Salarii angajati");
        List<Angajat> angajati = List.of(m1, m2, r1);
        for (Angajat a : angajati) {
            System.out.println(a.getClass().getSimpleName() + " " + a.getNumeComplet()
                    + " baza: " + a.getSalariuBaza() + " -> salariu: " + a.calculeazaSalariu() + " lei");
        }

        System.out.println("Afisare - Toate persoanele");
        List<Persoana> persoane = List.of(c1, c2, m1, m2, r1);
        for (Persoana p : persoane) {
            String rol = "Necunoscut";
            if (p instanceof Mecanic mec) {
                rol = "Mecanic (" + mec.getSpecializare() + ", " + mec.getAniExperienta()
                        + " ani experienta, " + mec.getTarifOrar() + " lei/h)";
            } else if (p instanceof Receptioner rec) {
                rol = "Receptioner (tura " + rec.getTura() + ", "
                        + rec.getNrComenziPreluate() + " comenzi preluate)";
            } else if (p instanceof Client cl) {
                rol = "Client (" + cl.getVehicule().size() + " vehicule)";
            }
            System.out.println(p.getNumeComplet() + " -> " + rol);
        }
    }
}
