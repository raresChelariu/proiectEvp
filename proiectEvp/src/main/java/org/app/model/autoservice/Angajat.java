package org.app.model.autoservice;

import java.time.LocalDate;

public abstract class Angajat extends Persoana {

    private LocalDate dataAngajarii;
    private double salariuBaza;

    protected Angajat() {
    }

    protected Angajat(int id, String nume, String prenume, String telefon, String email,
                      LocalDate dataAngajarii, double salariuBaza) {
        super(id, nume, prenume, telefon, email);
        this.dataAngajarii = dataAngajarii;
        this.salariuBaza = salariuBaza;
        this.getNume();
    }

    public abstract double calculeazaSalariu();

    public LocalDate getDataAngajarii() {
        return dataAngajarii;
    }

    public void setDataAngajarii(LocalDate dataAngajarii) {
        this.dataAngajarii = dataAngajarii;
    }

    public double getSalariuBaza() {
        return salariuBaza;
    }

    public void setSalariuBaza(double salariuBaza) {
        this.salariuBaza = salariuBaza;
    }
}
