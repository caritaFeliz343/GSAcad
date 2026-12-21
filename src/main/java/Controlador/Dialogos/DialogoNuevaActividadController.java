package Controlador.Dialogos;

import Modelo.Actividad;
import Modelo.PrioridadRamo;
import Modelo.TipoActividad;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.function.Consumer;

import Controlador.Controlador;
import Modelo.Ramo;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import java.io.IOException;

import javafx.scene.control.DateCell;

public class DialogoNuevaActividadController {

    private Controlador controlador;
    private Ramo ramo;

    private StackPane raiz;
    private StackPane overlay;

    private TipoActividad tipo;
    private Consumer<Actividad> alGuardar;
    @FXML
    private Label lblTitulo;

    @FXML
    private Label lblNombre;

    @FXML
    private TextField campoNombre;

    @FXML
    private DatePicker selectorFecha;

    @FXML
    private ToggleGroup grupoPrioridad;

    @FXML
    private Label lblError;

    private void configurar(TipoActividad tipo,
                           Consumer<Actividad> alGuardar) {

        this.tipo = tipo;
        this.alGuardar = alGuardar;

        if (tipo == TipoActividad.TAREA) {
            lblTitulo.setText("Nueva tarea");
            lblNombre.setText("Tarea");
        } else {
            lblTitulo.setText("Nueva evaluación");
            lblNombre.setText("Evaluación");
        }
    }

    @FXML
    private void initialize() {

        selectorFecha.setDayCellFactory(calendario -> new DateCell() {

            @Override
            public void updateItem(LocalDate fecha, boolean vacia) {

                super.updateItem(fecha, vacia);

                setDisable(vacia || fecha == null ||
                        fecha.isBefore(LocalDate.now()));
            }
        });

        DateTimeFormatter formato = DateTimeFormatter
                .ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        selectorFecha.setConverter(new StringConverter<LocalDate>() {

            @Override
            public String toString(LocalDate fecha) {

                if (fecha == null) {
                    return "";
                }

                return fecha.format(formato);
            }

            @Override
            public LocalDate fromString(String texto) {

                if (texto == null || texto.isBlank()) {
                    return null;
                }

                try {
                    return LocalDate.parse(texto.strip(), formato);

                } catch (DateTimeParseException e) {
                    return null;
                }
            }
        });
    }

    @FXML
    private void alPresionarPrioridad(ActionEvent evento) {

        ToggleButton boton = (ToggleButton) evento.getSource();

        boton.setSelected(true);
    }

    @FXML
    private void alPresionarGuardar() {

        String nombre = campoNombre.getText().strip();

        selectorFecha.commitValue();

        LocalDate fecha = selectorFecha.getValue();

        if (nombre.isBlank()) {
            mostrarError("Escribe un nombre.");
            return;
        }

        if (fecha == null) {
            mostrarError("Ingresa una fecha válida en formato dd/mm/aaaa.");
            return;
        }

        if (fecha.isBefore(LocalDate.now())) {
            mostrarError("No puedes seleccionar una fecha pasada.");
            return;
        }

        String valor = (String) grupoPrioridad
                .getSelectedToggle()
                .getUserData();

        PrioridadRamo prioridad = PrioridadRamo.valueOf(valor);

        guardarActividad(nombre, prioridad, fecha);
    }

    @FXML
    private void alPresionarCancelar()
    {
        cerrarDialogo();
    }

    private void mostrarError(String mensaje) {

        lblError.setText(mensaje);
        lblError.setManaged(true);
        lblError.setVisible(true);
    }

    public static void abrir(StackPane raiz,
                             Controlador controlador,
                             Ramo ramo,
                             TipoActividad tipo,
                             Consumer<Actividad> alGuardar) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    DialogoNuevaActividadController.class.getResource(
                            "/Vista/PanelRamos/DialogoNuevaActividad.fxml"
                    )
            );

            Parent formulario = loader.load();

            DialogoNuevaActividadController ctrl = loader.getController();

            ctrl.controlador = controlador;
            ctrl.ramo = ramo;

            ctrl.configurar(tipo, alGuardar);
            ctrl.mostrar(raiz, formulario);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo abrir Nueva actividad", e
            );
        }
    }

    private void mostrar(StackPane raiz, Parent formulario) {

        this.raiz = raiz;

        overlay = new StackPane(formulario);
        overlay.getStyleClass().add("overlay");

        overlay.setOnMouseClicked(evento -> {

            if (evento.getTarget() == overlay) {
                cerrarDialogo();
            }
        });

        raiz.getChildren().add(overlay);
    }

    private void cerrarDialogo() {

        raiz.getChildren().remove(overlay);
    }

    private void guardarActividad(String nombre,
                                  PrioridadRamo prioridad,
                                  LocalDate fecha) {

        Actividad actividad;

        if (tipo == TipoActividad.TAREA) {

            actividad = controlador.crearTarea(
                    ramo, nombre, prioridad, fecha
            );

        } else {

            actividad = controlador.crearEvaluacion(
                    ramo, nombre, prioridad, fecha
            );
        }

        cerrarDialogo();

        alGuardar.accept(actividad);
    }
}