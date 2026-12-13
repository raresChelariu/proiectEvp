package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class Vehicul {

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul vehiculului trebuie sa fie o valoare pozitiva!")
    private Integer id;

    @Column(unique = true)
    @NotBlank(message = "Numarul de inmatriculare trebuie sa fie specificat!")
    @Pattern(regexp = "[A-Z]{1,2}-\\d{2,3}-[A-Z]{3}",
             message = "Numarul de inmatriculare trebuie sa aiba forma JJ-NN-LLL (ex: IS-01-ABC)!")
    private String nrInmatriculare;

    @NotBlank(message = "Marca trebuie sa fie specificata!")
    private String marca;

    private String model;

    @Min(value = 1950, message = "Anul fabricatiei trebuie sa fie cel putin 1950!")
    @Max(value = 2100, message = "Anul fabricatiei nu este valid!")
    private Integer anFabricatie;

    // Capatul "many" al relatiei Client-Vehicul: genereaza cheia straina proprietar_id
    @ManyToOne
    @NotNull(message = "Vehiculul trebuie sa aiba un proprietar!")
    private Client proprietar;

    public Vehicul(Integer id, String nrInmatriculare, String marca, String model, Integer anFabricatie) {
        this.id = id;
        this.nrInmatriculare = nrInmatriculare;
        this.marca = marca;
        this.model = model;
        this.anFabricatie = anFabricatie;
    }
}
