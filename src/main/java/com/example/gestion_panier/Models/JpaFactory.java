package com.example.gestion_panier.Models;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaFactory {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("panierPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
