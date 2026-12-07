package Controlador;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class VentanaPrincipalController {
    @FXML
    private StackPane contenido;

    @FXML private BarraNavegacionController barraController;

    private String vistaActual;

    private final Map<String, Node> vistas = new HashMap<>();
    private final Map<String, Object> controladoresDeVista = new HashMap<>();
}
