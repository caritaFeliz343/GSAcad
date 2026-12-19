package Controlador;

import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import java.util.function.Consumer;

public class TarjetaRamoController {
    @FXML
    private Label lblNombre;
    @FXML
    private Region barraColor;

    private Ramo ramo;
    private Consumer<Ramo> alEditar;

    @FXML
    private void alPresionarEditar() {
        if (alEditar != null) {
            alEditar.accept(ramo);
        }
    }

    public void setAlEditar(Consumer<Ramo> accion) {
        this.alEditar = accion;
    }

    public void setRamo(Ramo ramo) {
        this.ramo = ramo;
        lblNombre.setText(ramo.getNombre());
        // Mantiene el -fx-background-radius: 8 0 0 8 del CSS y solo cambia el color
        barraColor.setStyle("-fx-background-color: " + ramo.getColorHex() + ";");
    }
}

