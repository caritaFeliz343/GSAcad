package Controlador.Dialogos;

import Controlador.TarjetaActividadDiaController;
import Modelo.Actividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DialogoActividadesDiaController
{
    @FXML
    private Label lblTitulo;

    @FXML
    private VBox contenedorActividades;

    private StackPane raiz;
    private StackPane overlay;

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern(
                    "EEEE d 'de' MMMM 'de' uuuu",
                    Locale.forLanguageTag("es-CL")
            );

    public static void abrir(
            StackPane raiz,
            LocalDate fecha,
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    DialogoActividadesDiaController.class
                            .getResource(
                                    "/Vista/PanelCalendario/"
                                            + "DialogoActividadesDia.fxml"
                            )
            );

            Parent formulario = loader.load();

            DialogoActividadesDiaController ctrl =
                    loader.getController();

            ctrl.raiz = raiz;

            ctrl.configurarTitulo(fecha);

            ctrl.cargarActividades(actividades);

            ctrl.mostrar(formulario);
        }
        catch (IOException e)
        {
            throw new IllegalStateException(
                    "No se pudo abrir el diálogo del día", e
            );
        }
    }

    private void configurarTitulo(LocalDate fecha)
    {
        String titulo = fecha.format(FORMATO_FECHA);

        titulo = Character.toUpperCase(titulo.charAt(0))
                + titulo.substring(1);

        lblTitulo.setText(titulo);
    }

    private void cargarActividades(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        contenedorActividades.getChildren().clear();

        for (Map.Entry<Actividad, Ramo> pareja : actividades)
        {
            agregarTarjeta(
                    pareja.getKey(),
                    pareja.getValue()
            );
        }

        if (actividades.isEmpty())
        {
            Label mensaje = new Label(
                    "Sin actividades para este día"
            );

            mensaje.getStyleClass().add("mensaje-dia");

            contenedorActividades.getChildren().add(mensaje);
        }
    }

    private void agregarTarjeta(
            Actividad actividad,
            Ramo ramo)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelCalendario/"
                                    + "TarjetaActividadDia.fxml"
                    )
            );

            Parent tarjeta = loader.load();

            TarjetaActividadDiaController ctrl =
                    loader.getController();

            ctrl.configurar(actividad, ramo);

            contenedorActividades.getChildren().add(tarjeta);
        }
        catch (IOException e)
        {
            throw new IllegalStateException(
                    "No se pudo cargar la tarjeta", e
            );
        }
    }

    private void mostrar(Parent formulario)
    {
        overlay = new StackPane(formulario);

        overlay.getStyleClass().add("overlay-dia");

        overlay.setOnMouseClicked(evento -> {

            if (evento.getTarget() == overlay)
            {
                cerrarDialogo();
            }
        });

        raiz.getChildren().add(overlay);
    }

    private void cerrarDialogo()
    {
        raiz.getChildren().remove(overlay);
    }
}