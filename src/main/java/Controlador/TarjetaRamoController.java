package Controlador;

import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

public class TarjetaRamoController
{
    @FXML
    private Label lblNombre;
    @FXML
    private Region barraColor;

    private Ramo ramo;

    public void setRamo(Ramo ramo) {
        this.ramo = ramo;
        lblNombre.setText(ramo.getNombre());
        // Mantiene el -fx-background-radius: 8 0 0 8 del CSS y solo cambia el color
        barraColor.setStyle("-fx-background-color: " + ramo.getColorHex() + ";");
    }
}

