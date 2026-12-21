package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import Modelo.TipoActividad;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class PanelProximasEvaluacionesController
{
    @FXML
    private VBox contenedorEvaluaciones;

    private Consumer<LocalDate> alSeleccionarDia;

    public void actualizar(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        contenedorEvaluaciones.getChildren().clear();

        List<Map.Entry<Actividad, Ramo>> evaluaciones =
                obtenerProximasEvaluaciones(actividades);

        for (Map.Entry<Actividad, Ramo> pareja : evaluaciones)
        {
            agregarTarjeta(
                    pareja.getKey(),
                    pareja.getValue()
            );
        }

        if (evaluaciones.isEmpty())
        {
            mostrarMensajeVacio();
        }
    }

    private List<Map.Entry<Actividad, Ramo>>
    obtenerProximasEvaluaciones(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        List<Map.Entry<Actividad, Ramo>> evaluaciones =
                new ArrayList<>();

        LocalDate hoy = LocalDate.now();

        for (Map.Entry<Actividad, Ramo> pareja : actividades)
        {
            Actividad actividad = pareja.getKey();

            if (actividad.getTipoActividad()
                    != TipoActividad.EVALUACION)
            {
                continue;
            }

            if (actividad.compararSiCompletado())
            {
                continue;
            }

            if (actividad.getFecha().isBefore(hoy))
            {
                continue;
            }

            evaluaciones.add(pareja);
        }

        evaluaciones.sort(
                Map.Entry.comparingByKey(
                        Comparator.comparing(Actividad::getFecha)
                )
        );

        return evaluaciones;
    }

    private void agregarTarjeta(Actividad actividad, Ramo ramo)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelCalendario/"
                                    + "TarjetaProximaEvaluacion.fxml"
                    )
            );

            Parent tarjeta = loader.load();

            TarjetaCalendarioController ctrl =
                    loader.getController();

            ctrl.configurar(actividad, ramo);

            ctrl.establecerAlSeleccionarDia(
                    alSeleccionarDia
            );

            contenedorEvaluaciones.getChildren().add(tarjeta);
        }
        catch (IOException e)
        {
            throw new IllegalStateException(
                    "No se pudo cargar la evaluación", e
            );
        }
    }

    private void mostrarMensajeVacio()
    {
        Label mensaje = new Label(
                "Sin evaluaciones próximas"
        );

        mensaje.getStyleClass().add("mensaje-calendario");

        contenedorEvaluaciones.getChildren().add(mensaje);
    }

    public void establecerAlSeleccionarDia(
            Consumer<LocalDate> accion)
    {
        this.alSeleccionarDia = accion;
    }
}