package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
@ToString(callSuper = true)
public class Client extends Persoana {

    private String adresa;

    @PastOrPresent(message = "Data inregistrarii nu poate fi in viitor!")
    private LocalDate dataInregistrare;

    @PositiveOrZero(message = "Punctele de fidelitate nu pot fi negative!")
    private Integer puncteFidelitate = 0;

    // Relatie bidirectionala: cheia straina este in tabela Vehicul (coloana proprietar_id)
    @OneToMany(mappedBy = "proprietar", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Vehicul> vehicule = new ArrayList<>();

    public Client(Integer id, String nume, String prenume, String telefon, String email,
                  String adresa, LocalDate dataInregistrare, Integer puncteFidelitate) {
        super(id, nume, prenume, telefon, email);
        this.adresa = adresa;
        this.dataInregistrare = dataInregistrare;
        this.puncteFidelitate = puncteFidelitate;
    }

    public void adaugaVehicul(Vehicul vehicul) {
        if (!vehicule.contains(vehicul)) {
            vehicule.add(vehicul);
        }
        vehicul.setProprietar(this);
    }

    public void stergeVehicul(Vehicul vehicul) {
        if (vehicule.remove(vehicul)) {
            vehicul.setProprietar(null);
        }
    }
}
