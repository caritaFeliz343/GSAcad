package Controlador;

import Modelo.Actividad;
import Modelo.EstadoActividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class PanelPrioridadController implements Actualizable
{
    @FXML
    private VBox contenedorPorHacer;
    @FXML
    private VBox contenedorEnProceso;
    @FXML
    private VBox contenedorCompletado;

    private Controlador controlador;

    @Override
    public void setControlador(Controlador controlador)
    {
        this.controlador = controlador;
    }

    @Override
    public void actualizar()
    {
        contenedorPorHacer.getChildren().clear();
        contenedorEnProceso.getChildren().clear();
        contenedorCompletado.getChildren().clear();

        for (Ramo ramo : controlador.obtenerListaRamos())
        {
            for (Actividad actividad : ramo.getActividades())
            {
                Node tarjeta = crearTarjeta(actividad, ramo);
                contenedorDe(actividad.getEstadoActividad()).getChildren().add(tarjeta);
            }
        }
    }

    private VBox contenedorDe(EstadoActividad estado)
    {
        return switch (estado)
        {
            case POR_HACER -> contenedorPorHacer;
            case EN_PROCESO -> contenedorEnProceso;
            case COMPLETADO -> contenedorCompletado;
        };
    }

    private Node crearTarjeta(Actividad actividad, Ramo ramo)
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/Vista/PanelPrioridad/TarjetaTarea.fxml"));
            Node tarjeta = loader.load();

            TarjetaPrioridadController ctrl = loader.getController();
            ctrl.configurar(actividad, ramo);

            return tarjeta;
        }
        catch (IOException e)
        {
            throw new IllegalStateException("No se pudo cargar la tarjeta de la actividad", e);
        }
    }
}