package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class Factura {

    public static final double COTA_TVA = 0.19;

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul facturii trebuie sa fie o valoare pozitiva!")
    private Integer id;

    @Column(unique = true)
    @NotBlank(message = "Numarul facturii trebuie sa fie specificat!")
    private String numar;

    @NotNull(message = "Data emiterii trebuie sa fie specificata!")
    private LocalDate dataEmiterii;

    // O comanda are cel mult o factura: cheie straina unica comanda_id
    @OneToOne
    @JoinColumn(unique = true)
    @NotNull(message = "Factura trebuie sa fie emisa pentru o comanda!")
    private ComandaService comanda;

    private Boolean platita = false;

    public Factura(Integer id, String numar, LocalDate dataEmiterii, ComandaService comanda) {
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

    // Regula de integritate procedurala: factura nu poate fi emisa inainte de intrarea in service
    @AssertTrue(message = "Data emiterii facturii nu poate fi anterioara datei intrarii in service!")
    public boolean isDataEmiteriiValida() {
        if (dataEmiterii == null || comanda == null || comanda.getDataIntrare() == null) {
            return true;
        }
        return !dataEmiterii.isBefore(comanda.getDataIntrare());
    }
}
