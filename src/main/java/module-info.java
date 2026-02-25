module com.example.gestionproduits {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.persistence;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires javafx.graphics;
    requires java.desktop;
    //requires layout;
    //requires kernel;
    requires eu.hansolo.tilesfx;
    requires com.example.gestionproduits;
    //requires com.gluonhq.charm.glisten.control.TextField;

    //requires com.example.gestionproduits;
    //requires com.example.gestionproduits;
    //requires com.example.gestion_bibliotheque;

    opens com.example.gestion_panier.Models to
            org.hibernate.orm.core,
            java.persistence,
            javafx.base;

    opens com.example.gestion_panier to javafx.fxml;
    //opens com.example.gestion_bibliotheque.controller to javafx.fxml;


    exports com.example.gestion_panier;
}
