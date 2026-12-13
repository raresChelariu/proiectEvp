package org.app.model.autoservice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ComandaService {

    private int id;
    private LocalDate dataIntrare;
    private String status;
    private Vehicul vehicul;
    private Mecanic mecanic;
    private Receptioner receptioner;
    private List<Piesa> piese = new ArrayList<>();
    private List<Manopera> manopere = new ArrayList<>();

    public ComandaService() {
    }

    public ComandaService(int id, LocalDate dataIntrare, Vehicul vehicul,
                          Mecanic mecanic, Receptioner receptioner) {
        this.id = id;
        this.dataIntrare = dataIntrare;
        this.vehicul = vehicul;
        this.mecanic = mecanic;
        this.receptioner = receptioner;
        this.status = "INREGISTRATA";
        if (receptioner != null) {
            receptioner.preiaComanda();
        }
    }

    public void adaugaPiesa(Piesa piesa) {
        piese.add(piesa);
        piesa.setStoc(piesa.getStoc() - 1);
    }

    public void adaugaManopera(Manopera manopera) {
        manopere.add(manopera);
    }

    public double calculeazaCost() {
        double cost = 0;
        for (Piesa p : piese) {
            cost += p.getPretUnitar();
        }
        for (Manopera m : manopere) {
            cost += m.calculeazaCost();
        }
        return cost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataIntrare() {
        return dataIntrare;
    }

    public void setDataIntrare(LocalDate dataIntrare) {
        this.dataIntrare = dataIntrare;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (!"INREGISTRATA".equals(status) && !"IN_LUCRU".equals(status)
                && !"FINALIZATA".equals(status) && !"PREDATA".equals(status)) {
            throw new IllegalArgumentException("Status invalid");
        }
        this.status = status;
    }

    public Vehicul getVehicul() {
        return vehicul;
    }

    public void setVehicul(Vehicul vehicul) {
        this.vehicul = vehicul;
    }

    public Mecanic getMecanic() {
        return mecanic;
    }

    public void setMecanic(Mecanic mecanic) {
        this.mecanic = mecanic;
    }

    public Receptioner getReceptioner() {
        return receptioner;
    }

    public void setReceptioner(Receptioner receptioner) {
        this.receptioner = receptioner;
    }

    public List<Piesa> getPiese() {
        return piese;
    }

    public void setPiese(List<Piesa> piese) {
        this.piese = piese;
    }

    public List<Manopera> getManopere() {
        return manopere;
    }

    public void setManopere(List<Manopera> manopere) {
        this.manopere = manopere;
    }
}
