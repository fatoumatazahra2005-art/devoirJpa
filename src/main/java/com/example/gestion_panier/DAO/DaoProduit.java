package com.example.gestion_panier.DAO;

import com.example.gestion_panier.Models.JpaFactory;
import com.example.gestion_panier.Models.Produit;

import javax.persistence.EntityManager;
import java.util.List;

public class DaoProduit {

    public void addProduit(Produit p){
        EntityManager em = JpaFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
    }

    public void removeProduit(Produit p){
        EntityManager em = JpaFactory.getEntityManager();
        em.getTransaction().begin();
        em.remove(p);
        em.getTransaction().commit();
    }
    public void updateProduit(Produit p){
        EntityManager em = JpaFactory.getEntityManager();
        em.getTransaction().begin();
        em.merge(p);
        em.getTransaction().commit();
    }
    public List<Produit> findAllProduit(){
        EntityManager em = JpaFactory.getEntityManager();
        return em.createQuery("select p from Produit p", Produit.class).getResultList();
    }
}
