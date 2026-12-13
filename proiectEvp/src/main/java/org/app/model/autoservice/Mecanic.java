package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor
@ToString(callSuper = true)
public class Mecanic extends Angajat {

    private static final double SPOR_PE_AN_VECHIME = 0.03;

    private String specializare;

    @Positive(message = "Tariful orar trebuie sa fie o valoare pozitiva!")
    private Double tarifOrar;

    @PositiveOrZero(message = "Anii de experienta nu pot fi negativi!")
    private Integer aniExperienta = 0;

    public Mecanic(Integer id, String nume, String prenume, String telefon, String email,
                   LocalDate dataAngajarii, Double salariuBaza,
                   String specializare, Double tarifOrar, Integer aniExperienta) {
        super(id, nume, prenume, telefon, email, dataAngajarii, salariuBaza);
        this.specializare = specializare;
        this.tarifOrar = tarifOrar;
        this.aniExperienta = aniExperienta;
    }

    @Override
    public double calculeazaSalariu() {
        int ani = aniExperienta == null ? 0 : aniExperienta;
        return getSalariuBaza() * (1 + SPOR_PE_AN_VECHIME * ani);
    }
}
