package org.app.model.autoservice;

import java.time.LocalDate;

public class Factura {

    public static final double COTA_TVA = 0.19;

    private int id;
    private String numar;
    private LocalDate dataEmiterii;
    private ComandaService comanda;
    private boolean platita;

    public Factura() {
    }

    public Factura(int id, String numar, LocalDate dataEmiterii, ComandaService comanda) {
        this.id = id;
        this.numar = numar;
        this.dataEmiterii = dataEmiterii;
        this.comanda = comanda;
        this.platita = false;
    }

    public double calculeazaTva() {
        return comanda.calculeazaCost() * COTA_TVA;
    }

    public double calculeazaTotal() {
        return comanda.calculeazaCost() + calculeazaTva();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumar() {
        return numar;
    }

    public void setNumar(String numar) {
        this.numar = numar;
    }

    public LocalDate getDataEmiterii() {
        return dataEmiterii;
    }

    public void setDataEmiterii(LocalDate dataEmiterii) {
        this.dataEmiterii = dataEmiterii;
    }

    public ComandaService getComanda() {
        return comanda;
    }

    public void setComanda(ComandaService comanda) {
        this.comanda = comanda;
    }

    public boolean isPlatita() {
        return platita;
    }

    public void setPlatita(boolean platita) {
        this.platita = platita;
    }
}
