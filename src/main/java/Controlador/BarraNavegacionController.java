package Controlador;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

public class BarraNavegacionController {
    public static final String PANEL_RAMOS = "PanelRamos";
    public static final String VISTA_CALENDARIO = "PanelCalendario";
    public static final String PANEL_PRIORIDAD = "PanelPrioridad";
    @FXML
    private VBox barra;

    @FXML private ToggleButton btnRamos;
    @FXML private ToggleButton btnCalendario;
    @FXML private ToggleButton btnPrioridad;

    private Consumer<String> alElegirVista;

    //Esta clase recibe el click y Este es el método que se le pasa a mostrar vista para que decida cual vista mostrar
    public void setAlElegirVista(Consumer<String> accion) {
        this.alElegirVista = accion;
    }

    @FXML
    private void alPresionarRamos() {
        elegir(btnRamos, PANEL_RAMOS);
    }

    @FXML
    private void alPresionarCalendario() {
        elegir(btnCalendario, VISTA_CALENDARIO);
    }

    @FXML
    private void alPresionarPrioridad() {
        elegir(btnPrioridad, PANEL_PRIORIDAD);
    }

    private void elegir(ToggleButton boton, String vista) {
        boton.setSelected(true);
        if (alElegirVista != null) {
            alElegirVista.accept(vista);
        }
    }
}
