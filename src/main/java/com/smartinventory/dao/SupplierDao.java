package com.smartinventory.dao;

import com.smartinventory.dto.Supplier;
import jakarta.persistence.*;

public class SupplierDao {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");

    public void saveSupplier(Supplier supplier) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.persist(supplier);
        tx.commit();

        em.close();
    }

    public Supplier getSupplier(int id) {

        EntityManager em = emf.createEntityManager();
        Supplier supplier = em.find(Supplier.class, id);
        em.close();
        return supplier;
    }
}
