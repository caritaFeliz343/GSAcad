package Controlador;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;

public class BarraNavegacionController {
    public static final String VISTA_PRIORIDAD = "PanelPrioridad";
    public static final String VISTA_CALENDARIO = "PanelCalendario";
    public static final String VISTA_HOY = "PanelHoy";

    @FXML private ToggleButton btnPrioridad;
    @FXML private ToggleButton btnCalendario;
    @FXML private ToggleButton btnHoy;


}
