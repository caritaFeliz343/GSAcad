package Controlador.Dialogos;

import Controlador.Controlador;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;

import Controlador.TarjetaActividadController;
import Modelo.Actividad;
import Modelo.TipoActividad;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class DialogoEditarRamoController {

    @FXML
    private VBox contenedorTareas;

    @FXML
    private VBox contenedorEvaluaciones;

    private StackPane raiz;

    @FXML
    private Label lblNombreRamo;

    @FXML
    private Region barraColor;

    @FXML
    private void alPresionarAgregarTarea()
    {
        DialogoNuevaActividadController.abrir(
                raiz,
                controlador,
                ramo,
                TipoActividad.TAREA,
                actividad -> actualizarActividades()
        );
    }

    @FXML
    private void alPresionarAgregarEvaluacion()
    {
        DialogoNuevaActividadController.abrir(
                raiz,
                controlador,
                ramo,
                TipoActividad.EVALUACION,
                actividad -> actualizarActividades()
        );
    }

    private Ramo ramo;
    private Controlador controlador;

    public void configurar(Ramo ramo, StackPane raiz,
                           Controlador controlador)
    {
        this.ramo = ramo;
        this.raiz = raiz;
        this.controlador = controlador;

        lblNombreRamo.setText(ramo.getNombre());

        barraColor.setStyle(
                "-fx-background-color: " + ramo.getColorHex() + ";"
        );

        actualizarActividades();
    }
    private void gestionarTarjetaActividad(Actividad actividad) {

        VBox columna;
        String archivo;

        if (actividad.getTipoActividad() == TipoActividad.TAREA) {
            columna = contenedorTareas;
            archivo = "TarjetaTarea.fxml";
        } else {
            columna = contenedorEvaluaciones;
            archivo = "TarjetaPrueba.fxml";
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelRamos/" + archivo
                    )
            );

            Parent tarjeta = loader.load();

            TarjetaActividadController ctrl = loader.getController();

            ctrl.configurar(actividad, () -> {

                ramo.eliminarActividad(actividad);

                columna.getChildren().remove(tarjeta);
            });

            columna.getChildren().add(tarjeta);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo cargar " + archivo, e
            );
        }
    }
    private void actualizarActividades()
    {
        contenedorTareas.getChildren().clear();
        contenedorEvaluaciones.getChildren().clear();

        for (Actividad actividad :
                controlador.obtenerActividadesRamo(ramo))
        {
            gestionarTarjetaActividad(actividad);
        }
    }
}