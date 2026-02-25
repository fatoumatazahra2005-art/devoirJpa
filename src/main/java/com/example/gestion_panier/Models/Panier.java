package com.example.gestion_panier.Models;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Panier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nomComplet;
    private Date dateCreation;

    @ManyToMany(mappedBy = "panier")
    private List<Produit> produits;
}
