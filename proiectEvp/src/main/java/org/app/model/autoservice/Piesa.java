package org.app.model.autoservice;

public class Piesa {

    private int id;
    private String cod;
    private String denumire;
    private double pretUnitar;
    private int stoc;

    public Piesa(int id, String cod, String denumire, double pretUnitar, int stoc) {
        this.id = id;
        this.cod = cod;
        this.denumire = denumire;
        this.pretUnitar = pretUnitar;
        this.stoc = stoc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public double getPretUnitar() {
        return pretUnitar;
    }

    public void setPretUnitar(double pretUnitar) {
        this.pretUnitar = pretUnitar;
    }

    public int getStoc() {
        return stoc;
    }

    public void setStoc(int stoc) {
        this.stoc = stoc;
    }
}
