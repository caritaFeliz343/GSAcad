package Controlador.Dialogos;

import Modelo.PrioridadRamo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.paint.Color;

public class DialogosNuevoRamoController
{
    @FXML
    private TextField campoNombre;
    @FXML
    private ColorPicker selectorColor;
    @FXML
    private ToggleGroup grupoPrioridad;

    private Runnable alCerrar;

    @FXML
    private void initialize()
    {

    }
    public void setAlCerrar(Runnable accion)
    {
        this.alCerrar = accion;
    }

    @FXML
    private void alPresionarCancelar()
    {
        cerrar();
    }

    @FXML
    private void alPresionarGuardar()
    {
        // TODO IMPLEMENTAR
        PrioridadRamo prioridadSeleccionada = obtenerPrioridad();
        System.out.println("prioridadSeleccionada: " + prioridadSeleccionada);
        System.out.println("GUARDADO DEBUG IMPLEMENTAME!!!!!!!!");
        System.out.println("Color: " + colorAHex(selectorColor.getValue()));
        cerrar();
    }
    private void cerrar()
    {
        if (alCerrar != null)
        {
            alCerrar.run();
        }
    }
    private String colorAHex(Color color)
    {
        return String.format("#%02X%02X%02X",
                (int) Math.round(color.getRed() * 255),
                (int) Math.round(color.getGreen() * 255),
                (int) Math.round(color.getBlue() * 255));
    }

    @FXML
    private void alPresionarPrioridad(ActionEvent event)
    {
        ToggleButton btnPulsado = (ToggleButton) event.getSource(); // Esto es para saber que boton se presiono
        if (!btnPulsado.isSelected())
        {
            btnPulsado.setSelected(true);
        }
    }

    private PrioridadRamo obtenerPrioridad()
    {
        String nombre = (String) grupoPrioridad.getSelectedToggle().getUserData();
        return PrioridadRamo.valueOf(nombre);
    }
}
