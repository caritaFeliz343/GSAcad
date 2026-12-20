package Controlador;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import Controlador.Dialogos.DialogosNuevoRamoController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


public class VentanaPrincipalController
{
    public VBox barra;
    @FXML
    private StackPane contenido;

    @FXML
    private BarraNavegacionController barraController;

    private final Controlador controlador = new Controlador();



    private String vistaActual;
    private final Map<String, Node> vistas = new HashMap<>();
    private final Map<String, Object> controladoresDeVista = new HashMap<>();

    @FXML
    private void initialize()
    {
        // La barra avisa, la ventana decide
        barraController.setAlElegirVista(this::mostrarVista);
        mostrarVista( BarraNavegacionController.PANEL_RAMOS);
    }

    public void mostrarVista(String nombre)
    {
        Node vista = vistas.containsKey(nombre) ? vistas.get(nombre) : cargarVista(nombre);
        contenido.getChildren().setAll(vista);
        vistaActual = nombre;
        actualizarVistaActual();
    }

    private Node cargarVista(String nombre)
    {
        URL ubicacion = getClass().getResource("/Vista/" + nombre + "/" + nombre + ".fxml");

        if (ubicacion == null)
        {
            ubicacion = getClass().getResource("/Vista/" + nombre + ".fxml");
        }

        if (ubicacion == null)
        {
            throw new IllegalStateException("No existe el archivo FXML para la vista: " + nombre);
        }
        try
        {
            FXMLLoader loader = new FXMLLoader(ubicacion);
            Node vista = loader.load();
            vistas.put(nombre, vista);

            Object ctrl = loader.getController();
            controladoresDeVista.put(nombre, ctrl);

            if (ctrl instanceof Actualizable a)
            {
                a.setControlador(controlador);
            }

            return vista;
        } catch (IOException e)
        {
            throw new IllegalStateException("No se pudo cargar " + nombre + ".fxml", e);
        }
    }

    private void actualizarVistaActual()
    {
        Object ctrl = controladoresDeVista.get(vistaActual);
        if (ctrl instanceof Actualizable a)
        {
            a.actualizar();
        }
    }


}

