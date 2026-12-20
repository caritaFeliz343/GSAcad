package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class TarjetaPrioridadController
{
    @FXML
    private HBox tarjeta;
    @FXML
    private StackPane barraColor;
    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblRamo;

    public void configurar(Actividad actividad, Ramo ramo)
    {
        lblTitulo.setText(actividad.getNombreActividad());
        lblRamo.setText(ramo.getNombre());
        barraColor.setStyle("-fx-background-color: " + ramo.getColorHex() + ";");

        if (actividad.compararSiCompletado())
        {
            tarjeta.getStyleClass().add("prio-completada");
        }
    }
}