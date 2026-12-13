package org.app.model.autoservice;

import java.time.LocalDate;

public class Mecanic extends Angajat {

    private static final double SPOR_PE_AN_VECHIME = 0.03;

    private String specializare;
    private double tarifOrar;
    private int aniExperienta;

    public Mecanic(int id, String nume, String prenume, String telefon, String email,
                   LocalDate dataAngajarii, double salariuBaza,
                   String specializare, double tarifOrar, int aniExperienta) {
        super(id, nume, prenume, telefon, email, dataAngajarii, salariuBaza);
        this.specializare = specializare;
        this.tarifOrar = tarifOrar;
        this.aniExperienta = aniExperienta;
    }

    public double calculeazaSalariu() {
        return getSalariuBaza() * (1 + SPOR_PE_AN_VECHIME * aniExperienta);
    }

    public String getSpecializare() {
        return specializare;
    }

    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }

    public double getTarifOrar() {
        return tarifOrar;
    }

    public void setTarifOrar(double tarifOrar) {
        this.tarifOrar = tarifOrar;
    }

    public int getAniExperienta() {
        return aniExperienta;
    }

    public void setAniExperienta(int aniExperienta) {
        this.aniExperienta = aniExperienta;
    }
}
