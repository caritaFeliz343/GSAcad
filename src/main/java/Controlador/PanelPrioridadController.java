package Controlador;

import Modelo.Actividad;
import Modelo.TipoActividad;
import Modelo.EstadoActividad;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import java.util.Map;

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

        for (Map.Entry<Actividad, Ramo> pareja :
                controlador.obtenerActividades())
        {
            Actividad actividad = pareja.getKey();
            Ramo ramo = pareja.getValue();

            Node tarjeta = crearTarjeta(actividad, ramo);

            VBox destino = contenedorDe(
                    actividad.getEstadoActividad()
            );

            destino.getChildren().add(tarjeta);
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
        String archivo;

        if (actividad.getTipoActividad() == TipoActividad.TAREA)
        {
            archivo = "TarjetaTarea.fxml";
        }
        else
        {
            archivo = "TarjetaPrueba.fxml";
        }

        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelPrioridad/" + archivo
                    )
            );

            Node tarjeta = loader.load();

            TarjetasPrioridadController ctrl = loader.getController();

            ctrl.configurar(actividad, ramo);

            ctrl.setAlIniciarArrastre(
                    a -> actividadArrastrada = a
            );

            return tarjeta;
        }
        catch (IOException e)
        {
            throw new IllegalStateException(
                    "No se pudo cargar " + archivo, e
            );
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