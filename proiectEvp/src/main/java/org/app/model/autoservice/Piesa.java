package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class Piesa implements Comparable<Piesa> {

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul piesei trebuie sa fie o valoare pozitiva!")
    private Integer id;

    @Column(unique = true)
    @NotBlank(message = "Codul piesei trebuie sa fie specificat!")
    private String cod;

    @NotBlank(message = "Denumirea piesei trebuie sa fie specificata!")
    @Size(max = 50, message = "Denumirea piesei nu trebuie sa depaseasca 50 de caractere!")
    private String denumire;

    @NotNull(message = "Pretul unitar trebuie sa fie specificat!")
    @Positive(message = "Pretul unitar al piesei trebuie sa fie o valoare pozitiva!")
    @Max(value = 100000, message = "Pretul unitar al piesei nu trebuie sa depaseasca 100000 de lei!")
    private Double pretUnitar;

    @PositiveOrZero(message = "Stocul piesei nu poate fi negativ!")
    private Integer stoc = 0;

    public Piesa(Integer id, String cod, String denumire, Double pretUnitar, Integer stoc) {
        this.id = id;
        this.cod = cod;
        this.denumire = denumire;
        this.pretUnitar = pretUnitar;
        this.stoc = stoc;
    }

    // Comparable dupa id
    @Override
    public int compareTo(Piesa other) {
        return this.id.compareTo(other.id);
    }
}
