package com.example.gestion_panier.DAO;

import com.example.gestion_panier.Models.JpaFactory;
import com.example.gestion_panier.Models.Panier;
import com.example.gestion_panier.Models.Produit;

import javax.persistence.EntityManager;
import java.util.List;

public class DaoPanier {
    public void addPanier(Panier p){
        EntityManager em = JpaFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
    }


    public List<Panier> findAllPanier(){
        EntityManager em = JpaFactory.getEntityManager();
        return em.createQuery("select p from Panier p", Panier.class).getResultList();
    }
}
