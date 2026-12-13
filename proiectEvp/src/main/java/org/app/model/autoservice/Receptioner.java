package org.app.model.autoservice;

import java.time.LocalDate;

public class Receptioner extends Angajat {

    private String tura;
    private double bonusPerComanda;
    private int nrComenziPreluate;

    public Receptioner(int id, String nume, String prenume, String telefon, String email,
                       LocalDate dataAngajarii, double salariuBaza,
                       String tura, double bonusPerComanda) {
        super(id, nume, prenume, telefon, email, dataAngajarii, salariuBaza);
        this.tura = tura;
        this.bonusPerComanda = bonusPerComanda;
    }

    public void preiaComanda() {
        nrComenziPreluate++;
    }

    @Override
    public double calculeazaSalariu() {
        return getSalariuBaza() + bonusPerComanda * nrComenziPreluate;
    }

    public String getTura() {
        return tura;
    }

    public void setTura(String tura) {
        this.tura = tura;
    }

    public double getBonusPerComanda() {
        return bonusPerComanda;
    }

    public void setBonusPerComanda(double bonusPerComanda) {
        this.bonusPerComanda = bonusPerComanda;
    }

    public int getNrComenziPreluate() {
        return nrComenziPreluate;
    }

    public void setNrComenziPreluate(int nrComenziPreluate) {
        this.nrComenziPreluate = nrComenziPreluate;
    }
}
