package org.app.model.autoservice.teste;

import jakarta.persistence.*;
import jakarta.validation.ConstraintViolationException;
import org.app.model.autoservice.*;

import java.time.LocalDate;

/*
 * Test pentru regulile de integritate Jakarta Validation.
 * In persistence.xml: jakarta.persistence.validation.mode = AUTO
 * -> regulile sunt verificate la persist()/merge(); o singura entitate invalida anuleaza toata tranzactia.
 */
public class TestValidare {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ServiceAutoJPA");
        EntityManager em = emf.createEntityManager();

        // 1. Tranzactie cu 2 clienti valizi si unul invalid -> rollback pentru toata tranzactia
        Client valid1 = new Client(1, "Popescu", "Ion", "0722111222", "ion.popescu@mail.ro",
                "Iasi", LocalDate.of(2024, 3, 15), 120);
        Client valid2 = new Client(2, "Ionescu", "Maria", "0733444555", "maria.ionescu@mail.ro",
                "Iasi", LocalDate.of(2025, 9, 1), 40);
        Client invalid = new Client(-3, "", "Dan", "123", "email-gresit",
                "Iasi", LocalDate.now().plusDays(10), -5);
        salveaza(em, "2 clienti valizi + 1 client invalid", valid1, valid2, invalid);
        System.out.println("Clienti salvati dupa rollback: " + numara(em, "Client"));

        // 2. Vehicul invalid: numar de inmatriculare gresit, an de fabricatie gresit, fara proprietar
        salveaza(em, "vehicul invalid", new Vehicul(1, "ABC123", "Dacia", "Logan", 1900));

        // 3. Piesa invalida: denumire goala, pret negativ, stoc negativ
        salveaza(em, "piesa invalida", new Piesa(1, "X-1", "", -10.0, -2));

        // 4. Regula procedurala (@AssertTrue): factura emisa inainte de intrarea in service
        ComandaService comanda = new ComandaService(1, LocalDate.of(2026, 11, 10), null, null, null);
        salveaza(em, "factura anterioara comenzii",
                new Factura(1, "SRV-2026-0001", LocalDate.of(2026, 11, 1), comanda));

        // 5. Tranzactie doar cu entitati valide -> commit
        salveaza(em, "2 clienti valizi", valid1, valid2);
        System.out.println("Clienti salvati: " + numara(em, "Client"));

        em.close();
        emf.close();
    }

    private static void salveaza(EntityManager em, String descriere, Object... entitati) {
        System.out.println("\n>>> Tranzactie: " + descriere);
        try {
            em.getTransaction().begin();
            for (Object entitate : entitati) {
                em.persist(entitate);
            }
            em.getTransaction().commit();
            System.out.println("Commit reusit.");
        } catch (ConstraintViolationException e) {
            em.getTransaction().rollback();
            System.out.println("Rollback - reguli de integritate incalcate:");
            for (var cv : e.getConstraintViolations()) {
                System.out.println("  !!! " + cv.getRootBeanClass().getSimpleName() + "."
                        + cv.getPropertyPath() + ": " + cv.getMessage());
            }
        } finally {
            em.clear();
        }
    }

    private static Long numara(EntityManager em, String entitate) {
        return em.createQuery("SELECT COUNT(o) FROM " + entitate + " o", Long.class).getSingleResult();
    }
}
