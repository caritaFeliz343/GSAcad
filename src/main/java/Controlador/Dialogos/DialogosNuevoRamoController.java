package Controlador.Dialogos;

import Controlador.IAlGuardarRamo;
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

    private IAlGuardarRamo listener;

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

    public void setListener(IAlGuardarRamo listener)
    {
        this.listener = listener;   // Consiste en que esto dice que esta clase puede ser escuchada, es decir, dice algo
                                    // como es listener(naranja), asi tod o lo de listener(rojo) despues pasa a la clase que esta escuchando
    }

    @FXML
    private void alPresionarGuardar()
    {
        String nombreRamo = campoNombre.getText().strip().toLowerCase();
        if (nombreRamo.isEmpty())
        {
            throw new IllegalArgumentException("El nombre del ramo es obligatorio");
        }
        PrioridadRamo prioridadSeleccionada = obtenerPrioridad();
        String colorRamo = colorAHex(selectorColor.getValue());

        if (listener != null) {
            listener.alGuardarRamo(nombreRamo, prioridadSeleccionada, colorRamo); // aqui mira que alguien si este escuchando primero, y despues guardea en listener(naranjo) lo que se indica
        }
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
