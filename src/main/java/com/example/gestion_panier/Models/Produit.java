package com.example.gestion_panier.Models;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;
@Data
@Entity
public class Produit {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int idPro;
        private String libelle;
        private double quantite;
        private int prix;
        private Date datePeremption;

    @ManyToMany
    @JoinTable(
            name="LignePanier",
            joinColumns = @JoinColumn(name="idPro"),
            inverseJoinColumns = @JoinColumn(name="id")
    )

    private Panier panier;

    }






