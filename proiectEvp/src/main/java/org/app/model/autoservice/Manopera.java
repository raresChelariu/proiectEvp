package org.app.model.autoservice;

public class Manopera {

    private int id;
    private String denumire;
    private double durataOre;
    private double pretPeOra;

    public Manopera() {
    }

    public Manopera(int id, String denumire, double durataOre, double pretPeOra) {
        this.id = id;
        this.denumire = denumire;
        this.durataOre = durataOre;
        this.pretPeOra = pretPeOra;
    }

    public double calculeazaCost() {
        return durataOre * pretPeOra;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public double getDurataOre() {
        return durataOre;
    }

    public void setDurataOre(double durataOre) {
        this.durataOre = durataOre;
    }

    public double getPretPeOra() {
        return pretPeOra;
    }

    public void setPretPeOra(double pretPeOra) {
        this.pretPeOra = pretPeOra;
    }
}
