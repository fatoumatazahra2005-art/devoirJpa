package com.example.gestion_panier.Controller;

import com.example.gestion_panier.DAO.DaoPanier;
import com.example.gestion_panier.Models.Panier;
import com.example.gestion_panier.Models.Produit;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.Date;

public class PanierController {

    @FXML
    private TableView<Panier> tablePanier;

    @FXML
    private TableColumn<Panier, Integer> colId;
    @FXML
    private TableColumn<Panier, String> colNom;
    @FXML
    private TableColumn<Panier, Date> colDate;
    @FXML
    private TextField txtNom;

    DaoPanier dao = new DaoPanier();

    @FXML
    private void savePanier(){
        Panier panier = new Panier();
        Date datecrea = new Date();
        panier.setNomComplet(txtNom.getText());
        panier.setDateCreation(datecrea);
        dao.addPanier(panier);
        chargerDonnes();

    }

    @FXML
    private void chargerDonnes(){
        tablePanier.getItems().setAll(dao.findAllPanier());
    }


}
