package Controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;

public class PanelCalendarioController {

    @FXML
    private GridPane contenedorCalendario;

    @FXML
    private void initialize() {
        configurarCuadricula();
        generarEncabezado();
        generarCeldas();

    }

    private void generarEncabezado() {

        String[] dias = {
                "Dom", "Lun", "Mar", "Mié",
                "Jue", "Vie", "Sáb"
        };

        for (int columna = 0; columna < 7; columna++) {

            Label encabezado = new Label(dias[columna]);

            encabezado.getStyleClass().add("encabezado-dia");

            encabezado.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

            encabezado.setAlignment(Pos.CENTER);

            contenedorCalendario.add(encabezado, columna, 0);
        }
    }

    private void generarCeldas() {

        for (int fila = 1; fila <= 5; fila++) {

            for (int columna = 0; columna < 7; columna++) {

                Label celda = new Label("--");

                celda.getStyleClass().add("celda-calendario");

                celda.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

                celda.setAlignment(Pos.CENTER);

                contenedorCalendario.add(celda, columna, fila);
            }
        }
    }

    private void configurarCuadricula() {
        for (int i = 0; i < 7; i++) {
            ColumnConstraints columna = new ColumnConstraints();
            columna.setPercentWidth(100.0 / 7);
            contenedorCalendario.getColumnConstraints().add(columna);
        }

        contenedorCalendario.getRowConstraints().add(new RowConstraints());

        for (int i = 0; i < 5; i++) {
            RowConstraints fila = new RowConstraints();
            fila.setVgrow(Priority.ALWAYS);
            contenedorCalendario.getRowConstraints().add(fila);
        }
    }
}