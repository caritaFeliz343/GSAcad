package Controlador.Dialogos;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class DialogosNuevoRamoController
{
    @FXML
    private TextField campoNombre;
    private Runnable alCerrar;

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
        cerrar();
    }
    private void cerrar()
    {
        if (alCerrar != null)
        {
            alCerrar.run();
        }
    }
}
