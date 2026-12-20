package Controlador;

import Modelo.Actividad;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.time.format.DateTimeFormatter;

public class TarjetaActividadController {

    @FXML
    private Label lblTitulo;

    @FXML
    private Label lblPrioridad;

    @FXML
    private Label lblFecha;

    private Runnable alEliminar;

    public void configurar(Actividad actividad, Runnable alEliminar) {

        this.alEliminar = alEliminar;

        lblTitulo.setText(actividad.getNombreActividad());

        lblFecha.setText(
                actividad.getFecha().format(
                        DateTimeFormatter.ofPattern("dd/MM/uuuu")
                )
        );

        lblPrioridad.setText(
                "Prioridad: " + actividad.getPrioridad()
        );
    }

    @FXML
    private void alPresionarEliminar() {
        alEliminar.run();
    }
}