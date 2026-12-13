package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class ComandaService {

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul comenzii trebuie sa fie o valoare pozitiva!")
    private Integer id;

    @NotNull(message = "Data intrarii in service trebuie sa fie specificata!")
    private LocalDate dataIntrare;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Statusul comenzii trebuie sa fie specificat!")
    private StatusComanda status = StatusComanda.INREGISTRATA;

    @ManyToOne
    @NotNull(message = "Vehiculul trebuie sa fie specificat!")
    private Vehicul vehicul;

    @ManyToOne
    private Mecanic mecanic;

    @ManyToOne
    private Receptioner receptioner;

    // Relatie many-to-many: tabela de intersectie comanda_piesa
    @ManyToMany
    @JoinTable(name = "comanda_piesa",
               joinColumns = @JoinColumn(name = "comanda_id"),
               inverseJoinColumns = @JoinColumn(name = "piesa_id"))
    @ToString.Exclude
    private List<Piesa> piese = new ArrayList<>();

    // Agregat ComandaService-Manopera: manoperele sunt salvate/sterse impreuna cu comanda
    @OneToMany(mappedBy = "comanda", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Manopera> manopere = new ArrayList<>();

    public ComandaService(Integer id, LocalDate dataIntrare, Vehicul vehicul,
                          Mecanic mecanic, Receptioner receptioner) {
        this.id = id;
        this.dataIntrare = dataIntrare;
        this.vehicul = vehicul;
        this.mecanic = mecanic;
        this.receptioner = receptioner;
        if (receptioner != null) {
            receptioner.preiaComanda();
        }
    }

    /* Operatii de manipulare a colectiilor */
    public void adaugaPiesa(Piesa piesa) {
        if (!piese.contains(piesa)) {
            piese.add(piesa);
            piesa.setStoc(piesa.getStoc() - 1);
        }
    }

    public void stergePiesa(Piesa piesa) {
        if (piese.remove(piesa)) {
            piesa.setStoc(piesa.getStoc() + 1);
        }
    }

    public void adaugaManopera(Manopera manopera) {
        if (!manopere.contains(manopera)) {
            manopere.add(manopera);
        }
        manopera.setComanda(this);
    }

    public void stergeManopera(Manopera manopera) {
        if (manopere.remove(manopera)) {
            manopera.setComanda(null);
        }
    }

    // Operatii specifice logicii afacerii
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
}
