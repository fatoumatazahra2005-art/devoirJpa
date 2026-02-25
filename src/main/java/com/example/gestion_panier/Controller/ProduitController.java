package com.example.gestion_panier.Controller;

import com.example.gestion_panier.DAO.DaoProduit;
import com.example.gestion_panier.Models.Panier;
import com.example.gestion_panier.Models.Produit;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.Date;


public class ProduitController {

    @FXML
    private TableView<Produit> tableProduit;

    @FXML
    private TableColumn<Produit, Integer> colId;
    @FXML
    private TableColumn<Produit, String> colLibelle;
    @FXML
    private TableColumn<Produit, Double> colQuantite;
    @FXML
    private TableColumn<Produit, String> colPu;
    @FXML
    private TableColumn<Produit, Date> colDateP;

    @FXML
    private TextField txtLibelle;

    @FXML
    private TextField txtQuantite;

    @FXML
    private TextField txtPu;
    @FXML
    private DatePicker datePeremption;

    DaoProduit dao =  new DaoProduit();


    @FXML
    private void saveProduit(){
        Produit p = new Produit();
        p.setLibelle(txtLibelle.getText());
        p.setQuantite(Double.parseDouble(txtQuantite.getText()));
        p.setPrix(Integer.parseInt(txtPu.getText()));
        p.setDatePeremption(Date.valueOf(datePeremption.getValue()));
        dao.addProduit(p);
        chargerDonnees();
    }
    @FXML
    private void chargerDonnees(){
        tableProduit.getItems().setAll(dao.findAllProduit());
    }

    @FXML
    private void deleteProduit(){
        Produit selected = tableProduit.getSelectionModel().getSelectedItem();
        dao.removeProduit(selected);
        chargerDonnees();
    }

    @FXML
    private void editProduit(){
        Produit selected = tableProduit.getSelectionModel().getSelectedItem();
        selected.setLibelle(txtLibelle.getText());
        selected.setQuantite(Double.parseDouble(txtQuantite.getText()));
        selected.setPrix(Integer.parseInt(txtPu.getText()));
        selected.setDatePeremption(Date.valueOf(datePeremption.getValue()));
         dao.updateProduit(selected);
         chargerDonnees();

    }
}
