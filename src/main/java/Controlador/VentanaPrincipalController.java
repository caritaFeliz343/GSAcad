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

    @FXML
    private Button btnAgregarRamo;

    @FXML
    private StackPane raiz;


    private String vistaActual;

    private final Map<String, Node> vistas = new HashMap<>();
    private final Map<String, Object> controladoresDeVista = new HashMap<>();

    @FXML
    private void initialize()
    {
        // La barra avisa, la ventana decide
        barraController.setAlElegirVista(this::mostrarVista);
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
        URL ubicacion = getClass().getResource("/Vista/" + nombre + ".fxml");
        if (ubicacion == null)
        {
            throw new IllegalStateException("No existe el archivo /vista/" + nombre + ".fxml");
        }
        try
        {
            FXMLLoader loader = new FXMLLoader(ubicacion);
            Node vista = loader.load();
            vistas.put(nombre, vista);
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

    @FXML
    private void alPresionarAgregarRamo()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Vista/Dialogos/DialogoNuevoRamo.fxml"));
            Parent tarjeta = loader.load();

            StackPane overlay = new StackPane(tarjeta);
            overlay.getStyleClass().add("overlay");

            DialogosNuevoRamoController controller = loader.getController();
            controller.setAlCerrar(()-> raiz.getChildren().remove(overlay));

            raiz.getChildren().add(overlay);

        } catch (IOException e)
        {
            throw new IllegalStateException("No se pudo abrir el diálogo", e);
        }
    }
}

