package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import java.time.format.DateTimeFormatter;

import java.util.function.Consumer;

public class TarjetasPrioridadController
{
    @FXML
    private Label lblFecha;

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu");
    @FXML
    private HBox tarjeta;
    @FXML
    private StackPane barraColor;
    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblRamo;

    private Actividad actividad;
    private Consumer<Actividad> alIniciarArrastre;

    @FXML
    private void initialize()
    {
        barraColor.setOnDragDetected(evento -> {
            Dragboard portapapeles = barraColor.startDragAndDrop(TransferMode.MOVE);

            ClipboardContent contenido = new ClipboardContent();
            contenido.putString(actividad.getNombreActividad());
            portapapeles.setContent(contenido);

            SnapshotParameters parametros = new SnapshotParameters();
            parametros.setFill(Color.TRANSPARENT);
            portapapeles.setDragView(tarjeta.snapshot(parametros, null));

            if (alIniciarArrastre != null)
            {
                alIniciarArrastre.accept(actividad);
            }

            evento.consume();
        });
    }

    public void setAlIniciarArrastre(Consumer<Actividad> accion)
    {
        this.alIniciarArrastre = accion;
    }

    public void configurar(Actividad actividad, Ramo ramo)
    {
        this.actividad = actividad;

        lblTitulo.setText(actividad.getNombreActividad());

        lblRamo.setText(ramo.getNombre());

        lblFecha.setText(
                "Fecha: " + actividad.getFecha().format(FORMATO_FECHA)
        );

        barraColor.setStyle(
                "-fx-background-color: " + ramo.getColorHex() + ";"
        );

        if (actividad.compararSiCompletado())
        {
            tarjeta.getStyleClass().add("prio-completada");
        }
    }
}