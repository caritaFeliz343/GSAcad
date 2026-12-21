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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import java.time.LocalDate;
import java.util.function.Consumer;

public class PanelTareasPendientesController
{
    @FXML
    private VBox contenedorTareas;

    private Consumer<LocalDate> alSeleccionarDia;

    public void actualizar(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        contenedorTareas.getChildren().clear();

        List<Map.Entry<Actividad, Ramo>> tareas =
                obtenerTareasPendientes(actividades);

        for (Map.Entry<Actividad, Ramo> pareja : tareas)
        {
            agregarTarjeta(
                    pareja.getKey(),
                    pareja.getValue()
            );
        }

        if (tareas.isEmpty())
        {
            mostrarMensajeVacio();
        }
    }

    private List<Map.Entry<Actividad, Ramo>>
    obtenerTareasPendientes(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        List<Map.Entry<Actividad, Ramo>> tareas =
                new ArrayList<>();

        for (Map.Entry<Actividad, Ramo> pareja : actividades)
        {
            Actividad actividad = pareja.getKey();

            if (actividad.getTipoActividad()
                    != TipoActividad.TAREA)
            {
                continue;
            }

            if (actividad.compararSiCompletado())
            {
                continue;
            }

            tareas.add(pareja);
        }

        return tareas;
    }

    private void agregarTarjeta(Actividad actividad, Ramo ramo)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelCalendario/"
                                    + "TarjetaTareaPendiente.fxml"
                    )
            );

            Parent tarjeta = loader.load();

            TarjetaCalendarioController ctrl =
                    loader.getController();

            ctrl.configurar(actividad, ramo);

            ctrl.establecerAlSeleccionarDia(
                    alSeleccionarDia
            );

            contenedorTareas.getChildren().add(tarjeta);
        }
        catch (IOException e)
        {
            throw new IllegalStateException(
                    "No se pudo cargar la tarea", e
            );
        }
    }

    private void mostrarMensajeVacio()
    {
        Label mensaje = new Label(
                "Sin tareas pendientes"
        );

        mensaje.getStyleClass().add("mensaje-calendario");

        contenedorTareas.getChildren().add(mensaje);
    }

    public void establecerAlSeleccionarDia(
            Consumer<LocalDate> accion)
    {
        this.alSeleccionarDia = accion;
    }
}