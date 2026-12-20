package Controlador;

import Modelo.Actividad;
import Modelo.EstadoActividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.TransferMode;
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
    @FXML
    private VBox columnaPorHacer;
    @FXML
    private VBox columnaEnProceso;
    @FXML
    private VBox columnaCompletado;

    private Actividad actividadArrastrada;

    private Controlador controlador;

    @FXML
    private void initialize()
    {
        configurarDestino(columnaPorHacer, EstadoActividad.POR_HACER);
        configurarDestino(columnaEnProceso, EstadoActividad.EN_PROCESO);
        configurarDestino(columnaCompletado, EstadoActividad.COMPLETADO);
    }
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
            ctrl.setAlIniciarArrastre(a -> actividadArrastrada = a);

            return tarjeta;
        }
        catch (IOException e)
        {
            throw new IllegalStateException("No se pudo cargar la tarjeta de la actividad", e);
        }
    }
    private void configurarDestino(VBox columna, EstadoActividad estado)
    {
        columna.setOnDragOver(evento -> {
            if (actividadArrastrada != null)
            {
                evento.acceptTransferModes(TransferMode.MOVE);
            }
            evento.consume();
        });

        columna.setOnDragEntered(evento -> {
            if (actividadArrastrada != null)
            {
                resaltar(columna, true);
            }
        });
        columna.setOnDragExited(evento -> resaltar(columna, false));

        columna.setOnDragDropped(evento -> {
            resaltar(columna, false);

            boolean exito = false;
            if (actividadArrastrada != null)
            {
                controlador.cambiarEstado(actividadArrastrada, estado);
                exito = true;
            }

            evento.setDropCompleted(exito);
            evento.consume();

            actividadArrastrada = null;
            actualizar();
        });
    }

    private void resaltar(VBox columna, boolean activo)
    {
        columna.getStyleClass().remove("columna-destino");
        if (activo)
        {
            columna.getStyleClass().add("columna-destino");
        }
    }
}