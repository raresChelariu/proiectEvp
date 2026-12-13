package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor
@ToString(callSuper = true)
public abstract class Angajat extends Persoana {

    @PastOrPresent(message = "Data angajarii nu poate fi in viitor!")
    private LocalDate dataAngajarii;

    @NotNull(message = "Salariul de baza trebuie sa fie specificat!")
    @Positive(message = "Salariul de baza trebuie sa fie o valoare pozitiva!")
    private Double salariuBaza;

    protected Angajat(Integer id, String nume, String prenume, String telefon, String email,
                      LocalDate dataAngajarii, Double salariuBaza) {
        super(id, nume, prenume, telefon, email);
        this.dataAngajarii = dataAngajarii;
        this.salariuBaza = salariuBaza;
    }

    public abstract double calculeazaSalariu();
}
