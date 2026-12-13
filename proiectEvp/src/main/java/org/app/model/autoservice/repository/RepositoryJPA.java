package org.app.model.autoservice.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

/*
 * Implementarea generica JPA a componentei Repository.
 * Izoleaza logica de persistenta (EntityManager, tranzactii, JPQL) de restul aplicatiei.
 */
public class RepositoryJPA<T, ID> implements IRepository<T, ID> {

    public static final String UNITATE_PERSISTENTA = "ServiceAutoJPA";

    private static EntityManagerFactory emf;

    protected final EntityManager entityManager;
    protected final Class<T> clasaEntitate;
    protected final String numeEntitate;

    public RepositoryJPA(Class<T> clasaEntitate, EntityManager entityManager) {
        this.clasaEntitate = clasaEntitate;
        this.entityManager = entityManager;
        this.numeEntitate = entityManager.getMetamodel().entity(clasaEntitate).getName();
    }

    public RepositoryJPA(Class<T> clasaEntitate) {
        this(clasaEntitate, getEntityManagerFactory().createEntityManager());
    }

    // O singura fabrica de EntityManager-e pentru intreaga aplicatie
    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(UNITATE_PERSISTENTA);
        }
        return emf;
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }

    //-------------------------------------------------------------//
    /* Operatii de cautare conventionale */

    @Override
    public T getDupaId(ID id) {
        return entityManager.find(clasaEntitate, id);
    }

    @Override
    public List<T> getAll() {
        return entityManager
                .createQuery("SELECT o FROM " + numeEntitate + " o ORDER BY o.id", clasaEntitate)
                .getResultList();
    }

    @Override
    public Long getNumar() {
        return entityManager
                .createQuery("SELECT COUNT(o) FROM " + numeEntitate + " o", Long.class)
                .getSingleResult();
    }

    //-------------------------------------------------------------//
    /* Operatii CRUD */

    @Override
    public T salveaza(T entitate) {
        try {
            entityManager.getTransaction().begin();
            T rezultat;
            if (existaInBazaDeDate(entitate)) {
                System.out.println(">>>> update-merge " + numeEntitate + ": " + entitate);
                rezultat = entityManager.merge(entitate);
            } else {
                System.out.println(">>>> insert-persist " + numeEntitate + ": " + entitate);
                entityManager.persist(entitate);
                rezultat = entitate;
            }
            entityManager.getTransaction().commit();
            return rezultat;
        } catch (RuntimeException ex) {
            anuleazaTranzactia();
            throw ex;
        }
    }

    @Override
    public void sterge(T entitate) {
        try {
            entityManager.getTransaction().begin();
            Object id = getId(entitate);
            T entitatePersistenta = (id == null) ? null : entityManager.find(clasaEntitate, id);
            if (entitatePersistenta != null) {
                entityManager.remove(entitatePersistenta);
            }
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            anuleazaTranzactia();
            throw ex;
        }
    }

    // Stergere prin remove() (nu prin DELETE in bloc) pentru a respecta cascadele si tabelele de legatura
    @Override
    public void stergeToate() {
        try {
            entityManager.getTransaction().begin();
            for (T entitate : getAll()) {
                entityManager.remove(entitate);
            }
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            anuleazaTranzactia();
            throw ex;
        }
    }

    @Override
    public void refresh(T entitate) {
        entityManager.refresh(entitate);
    }

    //-------------------------------------------------------------//

    protected Object getId(T entitate) {
        return entityManager.getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(entitate);
    }

    protected boolean existaInBazaDeDate(T entitate) {
        Object id = getId(entitate);
        return id != null && entityManager.find(clasaEntitate, id) != null;
    }

    protected void anuleazaTranzactia() {
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().rollback();
        }
    }
}
