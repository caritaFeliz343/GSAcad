package Controlador;

import Modelo.Actividad;
import Modelo.Ramo;
import Modelo.TipoActividad;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import java.util.function.Consumer;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;


public class CeldaCalendarioController
{
    @FXML
    private StackPane celda;

    @FXML
    private StackPane fondoEvaluacion;

    @FXML
    private Circle circuloHoy;

    @FXML
    private Label lblDia;

    @FXML
    private SVGPath indicadorTarea;

    @FXML
    private Label lblAdicionales;

    private LocalDate fecha;

    private Consumer<LocalDate> alSeleccionarDia;

    @FXML
    private void initialize()
    {
        celda.setOnMouseClicked(evento -> {

            if (alSeleccionarDia != null)
            {
                alSeleccionarDia.accept(fecha);
            }
        });
    }

    public void configurar(
            LocalDate fecha,
            boolean perteneceAlMes,
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        limpiarCelda();

        this.fecha = fecha;

        lblDia.setText(
                String.valueOf(fecha.getDayOfMonth())
        );

        if (!perteneceAlMes)
        {
            lblDia.getStyleClass().add("dia-otro-mes");
        }

        destacarDiaActual(fecha);

        mostrarIndicadores(actividades);
    }

    public void establecerAlSeleccionarDia(
            Consumer<LocalDate> accion)
    {
        this.alSeleccionarDia = accion;
    }

    private void destacarDiaActual(LocalDate fecha)
    {
        if (fecha.equals(LocalDate.now()))
        {
            circuloHoy.setVisible(true);
        }
    }

    private void mostrarIndicadores(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        boolean tareaMostrada = false;
        boolean evaluacionMostrada = false;

        int adicionales = 0;

        for (Map.Entry<Actividad, Ramo> pareja : actividades)
        {
            Actividad actividad = pareja.getKey();
            Ramo ramo = pareja.getValue();

            if (actividad.compararSiCompletado())
            {
                continue;
            }

            if (actividad.getTipoActividad() == TipoActividad.TAREA)
            {
                if (!tareaMostrada)
                {
                    mostrarTarea(ramo.getColorHex());

                    tareaMostrada = true;
                }
                else
                {
                    adicionales++;
                }
            }
            else
            {
                if (!evaluacionMostrada)
                {
                    mostrarEvaluacion(ramo.getColorHex());

                    evaluacionMostrada = true;
                }
                else
                {
                    adicionales++;
                }
            }
        }

        mostrarContador(adicionales);
    }
    private void mostrarTarea(String colorHex)
    {
        indicadorTarea.setStroke(Color.web(colorHex));

        indicadorTarea.setVisible(true);
    }

    private void mostrarEvaluacion(String colorHex)
    {
        fondoEvaluacion.setStyle(
                "-fx-background-color: " + colorHex + ";"
        );

        fondoEvaluacion.setOpacity(0.35);

        fondoEvaluacion.setVisible(true);
    }

    private void mostrarContador(int cantidad)
    {
        if (cantidad > 0)
        {
            lblAdicionales.setText("+" + cantidad);

            lblAdicionales.setVisible(true);
        }
    }

    private void limpiarCelda()
    {
        lblDia.setText("");

        lblDia.getStyleClass().remove("dia-otro-mes");

        circuloHoy.setVisible(false);

        indicadorTarea.setVisible(false);

        fondoEvaluacion.setVisible(false);

        lblAdicionales.setVisible(false);
    }
}