package com.example.gestion_panier.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class LayoutController {

    @FXML
    private StackPane contentArea; // zone où les pages seront affichées

    // Chargement automatique au démarrage
    @FXML
    public void initialize() {
        afficherProduit(); // page par défaut
    }

    @FXML
    private void afficherProduit() {
        loadPage("Produit.fxml");
    }

    @FXML
    private void afficherPanier() {
        loadPage("Panier.fxml");
    }

    @FXML
    private void afficherLignePanier() {
       loadPage("lignePanier.fxml");
    }

    private void loadPage(String page) {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/com/example/gestion_panier/views/" + page)
            );
            contentArea.getChildren().setAll(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
