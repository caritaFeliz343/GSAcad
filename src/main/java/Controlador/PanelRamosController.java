package Controlador;

import Controlador.Dialogos.DialogosNuevoRamoController;
import Modelo.PrioridadRamo;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.awt.event.ActionListener;
import java.io.IOException;

public class PanelRamosController implements IAlGuardarRamo, Actualizable
{
    @FXML
    private Button btnAgregarRamo;

    @FXML
    private StackPane raiz;

    @FXML
    private VBox contenedorTarjetas;

    @FXML
    private void alPresionarAgregarRamo()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/Vista/PanelRamos/DialogoNuevoRamo.fxml"));
            Parent tarjeta = loader.load();

            if (tarjeta instanceof Region r)
            {
                r.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
            }

            StackPane overlay = new StackPane(tarjeta);
            overlay.getStyleClass().add("overlay");

            // Cerrar al hacer clic fuera de la tarjeta
            overlay.setOnMouseClicked(e -> {
                if (e.getTarget() == overlay)
                    raiz.getChildren().remove(overlay);
            });

            DialogosNuevoRamoController controller = loader.getController();
            controller.setListener(this);
            controller.setAlCerrar(() -> raiz.getChildren().remove(overlay));


            raiz.getChildren().add(overlay);


        } catch (IOException e)
        {
            throw new IllegalStateException("No se pudo abrir el diálogo", e);
        }
    }

    @Override
    public void alGuardarRamo(String nombre, PrioridadRamo prioridad, String colorHex) // datos recibidos de Dialogo[...]
    {
        System.out.println("[log]   :   "+nombre + " / " + prioridad + " / " + colorHex);
        controlador.agregarRamo(nombre, prioridad, colorHex);
        mostrarRamos();
    }

    private Controlador controlador;

    private void mostrarRamos()
    {
        contenedorTarjetas.getChildren().clear();

        for (Ramo ramo : controlador.obtenerRamos())
        {
            try
            {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/Vista/PanelRamos/TarjetaRamo.fxml"));
                Parent tarjeta = loader.load();

                TarjetaRamoController ctrl = loader.getController();
                ctrl.setRamo(ramo);

                contenedorTarjetas.getChildren().add(tarjeta);
            } catch (IOException e)
            {
                throw new IllegalStateException("No se pudo cargar la tarjeta del ramo", e);
            }
        }
    }
    @Override
    public void setControlador(Controlador controlador)
    {
        this.controlador = controlador;
    }

    @Override
    public void actualizar()
    {
        mostrarRamos();
    }
}
