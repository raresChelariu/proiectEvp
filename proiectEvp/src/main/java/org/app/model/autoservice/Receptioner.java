package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor
@ToString(callSuper = true)
public class Receptioner extends Angajat {

    private String tura;

    @PositiveOrZero(message = "Bonusul pe comanda nu poate fi negativ!")
    private Double bonusPerComanda = 0.0;

    @PositiveOrZero
    private Integer nrComenziPreluate = 0;

    public Receptioner(Integer id, String nume, String prenume, String telefon, String email,
                       LocalDate dataAngajarii, Double salariuBaza,
                       String tura, Double bonusPerComanda) {
        super(id, nume, prenume, telefon, email, dataAngajarii, salariuBaza);
        this.tura = tura;
        this.bonusPerComanda = bonusPerComanda;
    }

    public void preiaComanda() {
        nrComenziPreluate = (nrComenziPreluate == null ? 0 : nrComenziPreluate) + 1;
    }

    @Override
    public double calculeazaSalariu() {
        double bonus = bonusPerComanda == null ? 0 : bonusPerComanda;
        int comenzi = nrComenziPreluate == null ? 0 : nrComenziPreluate;
        return getSalariuBaza() + bonus * comenzi;
    }
}
