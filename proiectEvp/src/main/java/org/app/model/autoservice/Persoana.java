package org.app.model.autoservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/*
 * Radacina ierarhiei de mostenire: Persoana -> Client, Angajat -> Mecanic, Receptioner.
 * Strategia JOINED: o tabela pentru fiecare clasa, legate prin cheia primara (id).
 * Coloana DTYPE (discriminator) retine tipul concret al fiecarei persoane.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public abstract class Persoana {

    @Id @EqualsAndHashCode.Include
    @Positive(message = "Id-ul persoanei trebuie sa fie o valoare pozitiva!")
    private Integer id;

    @NotBlank(message = "Numele trebuie sa fie specificat!")
    private String nume;

    @NotBlank(message = "Prenumele trebuie sa fie specificat!")
    private String prenume;

    @Pattern(regexp = "0\\d{9}", message = "Telefonul trebuie sa fie format din 10 cifre si sa inceapa cu 0!")
    private String telefon;

    @Email(message = "Adresa de email nu este valida!")
    private String email;

    protected Persoana(Integer id, String nume, String prenume, String telefon, String email) {
        this.id = id;
        this.nume = nume;
        this.prenume = prenume;
        this.telefon = telefon;
        this.email = email;
    }

    public String getNumeComplet() {
        return nume + " " + prenume;
    }
}
