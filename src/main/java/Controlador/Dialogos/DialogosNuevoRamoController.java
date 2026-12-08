package Controlador.Dialogos;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class DialogosNuevoRamoController
{
    @FXML
    private TextField campoNombre;
    private Runnable alCerrar;
    @FXML
    private ColorPicker selectorColor;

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
}
