package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javafx.scene.layout.HBox;
import java.util.function.Consumer;

public class TarjetaCalendarioController
{
    @FXML
    private HBox tarjeta;

    private LocalDate fecha;
    @FXML
    private Region barraColor;

    @FXML
    private Label lblDia;

    @FXML
    private Label lblMes;

    @FXML
    private Label lblTitulo;

    @FXML
    private Label lblRamo;

    @FXML
    private Label lblPrioridad;

    private static final DateTimeFormatter FORMATO_MES =
            DateTimeFormatter.ofPattern(
                    "MMM",
                    Locale.forLanguageTag("es-CL")
            );

    public void configurar(Actividad actividad, Ramo ramo)
    {
        this.fecha = actividad.getFecha();

        lblTitulo.setText(actividad.getNombreActividad());

        lblRamo.setText(ramo.getNombre());

        lblPrioridad.setText(
                actividad.getPrioridad().name()
        );

        barraColor.setStyle(
                "-fx-background-color: "
                        + ramo.getColorHex() + ";"
        );

        configurarFecha(fecha);
    }

    private void configurarFecha(LocalDate fecha)
    {
        lblDia.setText(
                String.valueOf(fecha.getDayOfMonth())
        );

        lblMes.setText(
                fecha.format(FORMATO_MES)
                        .replace(".", "")
                        .toUpperCase(Locale.ROOT)
        );

        lblDia.getStyleClass().remove("fecha-vencida");

        if (fecha.isBefore(LocalDate.now()))
        {
            lblDia.getStyleClass().add("fecha-vencida");
        }
    }

    public void establecerAlSeleccionarDia(
            Consumer<LocalDate> accion)
    {
        tarjeta.setOnMouseClicked(evento -> {

            accion.accept(fecha);

            evento.consume();
        });

        tarjeta.getStyleClass().add("tarjeta-seleccionable");
    }

}