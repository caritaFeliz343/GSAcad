package Controlador;

import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import javafx.geometry.Pos;

import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import Modelo.Actividad;
import Modelo.Ramo;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

import java.io.IOException;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

import Controlador.Dialogos.DialogoActividadesDiaController;
import javafx.scene.layout.StackPane;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class PanelCalendarioController implements Actualizable {

    @FXML
    private StackPane raiz;

    @FXML
    private GridPane contenedorCalendario;

    @FXML
    private Button btnMesAnterior;

    @FXML
    private Button btnMesSiguiente;

    @FXML
    private Label lblMes;

    @FXML
    private PanelProximasEvaluacionesController
            panelProximasEvaluacionesController;

    @FXML
    private PanelTareasPendientesController
            panelTareasPendientesController;

    private Map<LocalDate, List<Map.Entry<Actividad, Ramo>>>
            actividadesPorFecha = new HashMap<>();

    private Controlador controlador;

    private YearMonth mesActual = YearMonth.now();

    private final List<CeldaCalendarioController> celdas =
            new ArrayList<>();

    private static final DateTimeFormatter FORMATO_MES =
            DateTimeFormatter.ofPattern(
                    "MMMM uuuu",
                    Locale.forLanguageTag("es-CL")
            );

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

    @FXML
    private void initialize()
    {
        configurarCuadricula();

        generarEncabezado();

        generarCeldas();

        btnMesAnterior.setOnAction(
                evento -> alPresionarMesAnterior()
        );

        btnMesSiguiente.setOnAction(
                evento -> alPresionarMesSiguiente()
        );

        panelProximasEvaluacionesController
                .establecerAlSeleccionarDia(
                        this::alSeleccionarDia
                );

        panelTareasPendientesController
                .establecerAlSeleccionarDia(
                        this::alSeleccionarDia
                );
    }

    @Override
    public void setControlador(Controlador controlador)
    {
        this.controlador = controlador;
    }

    @Override
    public void actualizar()
    {
        List<Map.Entry<Actividad, Ramo>> actividades =
                controlador.obtenerActividades();

        actividadesPorFecha =
                agruparActividadesPorFecha(actividades);

        actualizarCalendario();

        panelProximasEvaluacionesController.actualizar(
                actividades
        );

        panelTareasPendientesController.actualizar(
                actividades
        );
    }

    private void configurarCuadricula()
    {
        for (int i = 0; i < 7; i++)
        {
            ColumnConstraints columna = new ColumnConstraints();

            columna.setPercentWidth(100.0 / 7);

            contenedorCalendario.getColumnConstraints().add(columna);
        }

        contenedorCalendario.getRowConstraints().add(
                new RowConstraints()
        );

        for (int i = 0; i < 6; i++)
        {
            RowConstraints fila = new RowConstraints();

            fila.setVgrow(Priority.ALWAYS);

            contenedorCalendario.getRowConstraints().add(fila);
        }
    }

    private void generarCeldas()
    {
        for (int fila = 1; fila <= 6; fila++)
        {
            for (int columna = 0; columna < 7; columna++)
            {
                try
                {
                    FXMLLoader loader = new FXMLLoader(
                            getClass().getResource(
                                    "/Vista/PanelCalendario/"
                                            + "CeldaCalendario.fxml"
                            )
                    );

                    Parent celda = loader.load();

                    CeldaCalendarioController ctrl =
                            loader.getController();

                    ctrl.establecerAlSeleccionarDia(
                            this::alSeleccionarDia
                    );

                    celdas.add(ctrl);

                    contenedorCalendario.add(
                            celda, columna, fila
                    );
                }
                catch (IOException e)
                {
                    throw new IllegalStateException(
                            "No se pudo cargar la celda", e
                    );
                }
            }
        }
    }

    private Map<LocalDate, List<Map.Entry<Actividad, Ramo>>>
    agruparActividadesPorFecha(
            List<Map.Entry<Actividad, Ramo>> actividades)
    {
        Map<LocalDate, List<Map.Entry<Actividad, Ramo>>> grupos =
                new HashMap<>();

        for (Map.Entry<Actividad, Ramo> pareja : actividades)
        {
            Actividad actividad = pareja.getKey();

            LocalDate fecha = actividad.getFecha();

            if (!grupos.containsKey(fecha))
            {
                grupos.put(fecha, new ArrayList<>());
            }

            grupos.get(fecha).add(pareja);
        }

        return grupos;
    }

    private void actualizarCalendario()
    {
        actualizarTituloMes();

        LocalDate primerDiaMes = mesActual.atDay(1);

        int desplazamiento = primerDiaMes
                .getDayOfWeek()
                .getValue() % 7;

        LocalDate primeraFecha =
                primerDiaMes.minusDays(desplazamiento);

        for (int i = 0; i < celdas.size(); i++)
        {
            CeldaCalendarioController celda = celdas.get(i);

            LocalDate fecha = primeraFecha.plusDays(i);

            boolean perteneceAlMes =
                    YearMonth.from(fecha).equals(mesActual);

            List<Map.Entry<Actividad, Ramo>> actividadesDelDia =
                    actividadesPorFecha.getOrDefault(
                            fecha,
                            List.of()
                    );

            celda.configurar(
                    fecha,
                    perteneceAlMes,
                    actividadesDelDia
            );
        }
    }

    private void actualizarTituloMes()
    {
        String mes = mesActual.format(FORMATO_MES);

        mes = Character.toUpperCase(mes.charAt(0))
                + mes.substring(1);

        lblMes.setText(mes);
    }

    private void alPresionarMesAnterior()
    {
        mesActual = mesActual.minusMonths(1);

        actualizarCalendario();
    }

    private void alPresionarMesSiguiente()
    {
        mesActual = mesActual.plusMonths(1);

        actualizarCalendario();
    }
    private void alSeleccionarDia(LocalDate fecha)
    {
        List<Map.Entry<Actividad, Ramo>> actividades =
                actividadesPorFecha.getOrDefault(
                        fecha,
                        List.of()
                );

        DialogoActividadesDiaController.abrir(
                raiz,
                fecha,
                actividades
        );
    }
}