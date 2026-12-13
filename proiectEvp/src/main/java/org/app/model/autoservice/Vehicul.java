package org.app.model.autoservice;

public class Vehicul {

    private int id;
    private String nrInmatriculare;
    private String marca;
    private String model;
    private int anFabricatie;
    private Client proprietar;

    public Vehicul(int id, String nrInmatriculare, String marca, String model, int anFabricatie) {
        this.id = id;
        this.nrInmatriculare = nrInmatriculare;
        this.marca = marca;
        this.model = model;
        this.anFabricatie = anFabricatie;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNrInmatriculare() {
        return nrInmatriculare;
    }

    public void setNrInmatriculare(String nrInmatriculare) {
        this.nrInmatriculare = nrInmatriculare;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAnFabricatie() {
        return anFabricatie;
    }

    public void setAnFabricatie(int anFabricatie) {
        this.anFabricatie = anFabricatie;
    }

    public Client getProprietar() {
        return proprietar;
    }

    public void setProprietar(Client proprietar) {
        this.proprietar = proprietar;
    }
}
