package Controlador.Dialogos;

import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

public class DialogoEditarRamoController {

    @FXML
    private Label lblNombreRamo;

    @FXML
    private Region barraColor;

    private Ramo ramo;

    public void setRamo(Ramo ramo) {
        this.ramo = ramo;

        lblNombreRamo.setText(ramo.getNombre());

        barraColor.setStyle(
                "-fx-background-color: " + ramo.getColorHex() + ";"
        );
    }
}