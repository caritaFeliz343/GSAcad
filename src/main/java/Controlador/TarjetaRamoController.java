package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import Modelo.TipoActividad;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import java.util.List;

import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

public class TarjetaRamoController
{
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu");

    @FXML
    private Label lblNombre;
    @FXML
    private Region barraColor;
    @FXML
    private HBox detalle;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;
    @FXML
    private GridPane gridEvaluaciones;
    @FXML
    private GridPane gridTareas;

    private Ramo ramo;
    private Consumer<Ramo> alEditar;
    private Consumer<Ramo> alEliminar;

    @FXML
    private void initialize() {
        btnEditar.addEventHandler(MouseEvent.MOUSE_CLICKED, MouseEvent::consume);
        btnEliminar.addEventHandler(MouseEvent.MOUSE_CLICKED, MouseEvent::consume);
    }

    public void setAlEditar(Consumer<Ramo> accion)
    {
        this.alEditar = accion;
    }
    @FXML
    private void alPresionarEditar()
    {
        if (alEditar != null)
        {
            alEditar.accept(ramo);
        }
    }

    public void setAlEliminar(Consumer<Ramo> accion)
    {
        this.alEliminar = accion;
    }
    @FXML
    private void alPresionarEliminar()
    {
        if (alEliminar != null)
        {
            alEliminar.accept(ramo);
        }
    }
    public void alPresionarEncabezado()
    {
        boolean abrir = !detalle.isVisible();
        detalle.setVisible(abrir);
        detalle.setManaged(abrir);
    }

    public void setRamo(Ramo ramo, List<Actividad> actividades)
    {
        this.ramo = ramo;

        lblNombre.setText(ramo.getNombre());

        barraColor.setStyle(
                "-fx-background-color: " + ramo.getColorHex() + ";"
        );

        cargarDetalle(actividades);
    }

    private void agregarFila(GridPane grid, int fila, Actividad actividad) {
        Label nombre = new Label(actividad.getNombreActividad());
        nombre.getStyleClass().add("ramo-item");

        Label fecha = new Label(actividad.getFecha().format(FORMATO_FECHA));
        fecha.getStyleClass().add("ramo-item-dato");

        if (actividad.compararSiCompletado()) {
            nombre.getStyleClass().add("ramo-item-completada");
            fecha.getStyleClass().add("ramo-item-completada");
        }
        grid.add(nombre, 0, fila);
        grid.add(fecha, 1, fila);
    }

    private void cargarDetalle(List<Actividad> actividades)
    {
        gridEvaluaciones.getChildren().clear();
        gridTareas.getChildren().clear();

        int filaEvaluaciones = 0;
        int filaTareas = 0;

        for (Actividad actividad : actividades)
        {
            if (actividad.getTipoActividad() == TipoActividad.EVALUACION)
            {
                agregarFila(gridEvaluaciones, filaEvaluaciones++, actividad);
            }
            else
            {
                agregarFila(gridTareas, filaTareas++, actividad);
            }
        }

        if (filaEvaluaciones == 0)
        {
            agregarVacio(gridEvaluaciones, "Sin evaluaciones");
        }

        if (filaTareas == 0)
        {
            agregarVacio(gridTareas, "Sin tareas");
        }
    }
    private void agregarVacio(GridPane grid, String texto)
    {
        Label vacio = new Label(texto);

        vacio.getStyleClass().add("ramo-item");

        grid.add(vacio, 0, 0);
    }
}

