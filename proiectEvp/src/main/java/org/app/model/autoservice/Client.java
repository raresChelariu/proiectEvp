package org.app.model.autoservice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Client extends Persoana {

    private String adresa;
    private LocalDate dataInregistrare;
    private int puncteFidelitate;
    private List<Vehicul> vehicule = new ArrayList<>();

    public Client() {
    }

    public Client(int id, String nume, String prenume, String telefon, String email,
                  String adresa, LocalDate dataInregistrare, int puncteFidelitate) {
        super(id, nume, prenume, telefon, email);
        this.adresa = adresa;
        this.dataInregistrare = dataInregistrare;
        this.puncteFidelitate = puncteFidelitate;
    }

    public void adaugaVehicul(Vehicul vehicul) {
        vehicule.add(vehicul);
        vehicul.setProprietar(this);
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public LocalDate getDataInregistrare() {
        return dataInregistrare;
    }

    public void setDataInregistrare(LocalDate dataInregistrare) {
        this.dataInregistrare = dataInregistrare;
    }

    public int getPuncteFidelitate() {
        return puncteFidelitate;
    }

    public void setPuncteFidelitate(int puncteFidelitate) {
        this.puncteFidelitate = puncteFidelitate;
    }

    public List<Vehicul> getVehicule() {
        return vehicule;
    }

    public void setVehicule(List<Vehicul> vehicule) {
        this.vehicule = vehicule;
    }
}
