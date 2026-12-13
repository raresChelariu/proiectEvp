package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import static jakarta.persistence.GenerationType.AUTO;

/*
 * Manopera = o lucrare efectuata in cadrul unei comenzi service
 * (detaliu al agregatului ComandaService-Manopera, similar cu ArticolComanda).
 * Id-ul este generat automat la salvare.
 */
@Entity
@Getter @Setter @ToString
@NoArgsConstructor
public class Manopera {

    @Id @GeneratedValue(strategy = AUTO)
    private Integer id;

    @NotBlank(message = "Denumirea manoperei trebuie sa fie specificata!")
    private String denumire;

    @NotNull(message = "Durata manoperei trebuie sa fie specificata!")
    @Positive(message = "Durata manoperei trebuie sa fie o valoare pozitiva!")
    private Double durataOre;

    @NotNull(message = "Pretul pe ora trebuie sa fie specificat!")
    @Positive(message = "Pretul pe ora trebuie sa fie o valoare pozitiva!")
    private Double pretPeOra;

    // Legatura inversa (back-reference) catre comanda: genereaza cheia straina comanda_id
    @ManyToOne
    @ToString.Exclude
    private ComandaService comanda;

    public Manopera(String denumire, Double durataOre, Double pretPeOra) {
        this.denumire = denumire;
        this.durataOre = durataOre;
        this.pretPeOra = pretPeOra;
    }

    public double calculeazaCost() {
        if (durataOre == null || pretPeOra == null) {
            return 0;
        }
        return durataOre * pretPeOra;
    }

    /*
     * equals() bazat pe id, dar id-ul este generat abia la salvare: inainte de persist() toate
     * manoperele noi au id null si NU trebuie considerate egale intre ele (altfel colectia
     * manopere din ComandaService ar respinge a doua manopera noua).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Manopera other)) return false;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
