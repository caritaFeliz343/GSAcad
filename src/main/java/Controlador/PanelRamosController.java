package Controlador;

import Controlador.Dialogos.DialogosNuevoRamoController;
import Controlador.Dialogos.DialogoEditarRamoController;
import Modelo.PrioridadRamo;
import Modelo.Ramo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PanelRamosController implements IAlGuardarRamo, Actualizable
{

    private boolean ordenarPorPrioridad = false;

    private Controlador controlador;

    @FXML
    private Button btnAgregarRamo;

    @FXML
    private StackPane raiz;

    @FXML
    private Button btnOrganizar;

    @FXML
    private VBox contenedorTarjetas;

    @FXML
    private void initialize()
    {
        actualizarBotonOrganizar();
    }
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

    @FXML
    private void alPresionarOrganizar()
    {
        ordenarPorPrioridad = !ordenarPorPrioridad;
        actualizarBotonOrganizar();
        mostrarRamos();
    }

    private void alPresionarEditarRamo(Ramo ramo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/Vista/PanelRamos/DialogoEditarRamo.fxml"
                    )
            );

            Region dialogo = loader.load();

            dialogo.setMaxSize(
                    Region.USE_PREF_SIZE,
                    Region.USE_PREF_SIZE
            );

            DialogoEditarRamoController ctrl = loader.getController();
            ctrl.configurar(ramo, raiz, controlador);

            StackPane overlay = new StackPane(dialogo);
            overlay.getStyleClass().add("overlay");

            overlay.setOnMouseClicked(event -> {
                if (event.getTarget() == overlay) {
                    raiz.getChildren().remove(overlay);
                }
            });

            raiz.getChildren().add(overlay);

            overlay.setOnMouseClicked(event -> {
                if (event.getTarget() == overlay) {
                    raiz.getChildren().remove(overlay);
                    mostrarRamos();   // vuelve a dibujar las tarjetas con los cambios hechos
                }
            });
        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo abrir el diálogo de edición", e
            );
        }
    }

    @Override
    public void alGuardarRamo(String nombre, PrioridadRamo prioridad, String colorHex) // datos recibidos de Dialogo[...]
    {
        controlador.crearRamo(nombre, prioridad, colorHex);
        mostrarRamos();
    }

    private void mostrarRamos()
    {
        contenedorTarjetas.getChildren().clear();

        List<Ramo> ramos = new ArrayList<>(controlador.obtenerListaRamos());
        Collections.reverse(ramos);
        if (ordenarPorPrioridad)
        {
            ramos.sort(Comparator.comparing(Ramo::getPrioridad).reversed()); // Esto es para obtener la prioridad de cada ramo, como ejecutar el metodo corresponiente en cada uno
        }
        for (Ramo ramo : ramos)
        {
            try
            {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/Vista/PanelRamos/TarjetaRamo.fxml"));
                Parent tarjeta = loader.load();

                TarjetaRamoController ctrl = loader.getController();
                ctrl.setRamo(ramo, controlador.obtenerActividadesRamo(ramo));
                ctrl.setAlEditar(this::alPresionarEditarRamo);
                ctrl.setAlEliminar(this::alPresionarEliminarRamo);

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

    private void actualizarBotonOrganizar()
    {
        btnOrganizar.setText(ordenarPorPrioridad ? "Orden: prioridad" : "Orden: recientes");
        btnOrganizar.getStyleClass().remove("activo");
        if (ordenarPorPrioridad)
        {
            btnOrganizar.getStyleClass().add("activo");
        }
    }
    private void alPresionarEliminarRamo(Ramo ramo)
    {
        controlador.eliminarRamo(ramo);
        mostrarRamos();
    }
}
