package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import Modelo.TipoActividad;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

public class TarjetaActividadDiaController
{
    @FXML
    private Region barraColor;

    @FXML
    private Label lblTitulo;

    @FXML
    private Label lblRamo;

    @FXML
    private Label lblTipoActividad;

    @FXML
    private Label lblPrioridad;

    public void configurar(Actividad actividad, Ramo ramo)
    {
        lblTitulo.setText(actividad.getNombreActividad());

        lblRamo.setText(ramo.getNombre());

        lblPrioridad.setText(
                "Prioridad: " + actividad.getPrioridad().name()
        );

        barraColor.setStyle(
                "-fx-background-color: "
                        + ramo.getColorHex() + ";"
                        + "-fx-background-radius: 5;"
        );

        if (actividad.getTipoActividad() == TipoActividad.TAREA)
        {
            lblTipoActividad.setText("Tarea");
        }
        else
        {
            lblTipoActividad.setText("Evaluación");
        }

        if (actividad.compararSiCompletado())
        {
            lblTipoActividad.setText(
                    lblTipoActividad.getText() + " - Completada"
            );
        }
    }
}