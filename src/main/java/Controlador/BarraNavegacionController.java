package Controlador;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

public class BarraNavegacionController {
    public static final String VISTA_PRIORIDAD = "PanelPrioridad";
    public static final String VISTA_CALENDARIO = "PanelCalendario";
    public static final String VISTA_HOY = "PanelHoy";
    public VBox barra;

    @FXML private ToggleButton btnPrioridad;
    @FXML private ToggleButton btnCalendario;
    @FXML private ToggleButton btnHoy;

    private Consumer<String> alElegirVista;

    //Esta clase recibe el click y Este es el método que se le pasa a mostrar vista para que decida cual vista mostrar
    public void setAlElegirVista(Consumer<String> accion) {
        this.alElegirVista = accion;
    }

    @FXML
    private void alPresionarPrioridad() {
        elegir(btnPrioridad, VISTA_PRIORIDAD);
    }

    @FXML
    private void alPresionarCalendario() {
        elegir(btnCalendario, VISTA_CALENDARIO);
    }

    @FXML
    private void alPresionarHoy() {
        elegir(btnHoy, VISTA_HOY);
    }

    private void elegir(ToggleButton boton, String vista) {
        boton.setSelected(true);
        if (alElegirVista != null) {
            alElegirVista.accept(vista);
        }
    }
}
