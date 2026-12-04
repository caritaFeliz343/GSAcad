package Vista.Dialogos;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionListener;

public class DialogoNuevoRamo extends JDialog {
    private static final String PASO_DATOS = "PASO_DATOS";
    private static final String PASO_EVALUACIONES = "PASO_EVALUACIONES";
    private static final String PASO_TAREAS = "PASO_TAREAS";

    private CardLayout cardLayout;
    private JPanel panelContenedor;
    private int pasoActual = 1;

    private PanelDatosRamo panelDatosRamo;
    private PanelActividades panelEvaluaciones;
    private PanelActividades panelTareas;

    private JButton btnAtras;
    private JButton btnSiguiente;
    private JButton btnFinalizar;
    private JButton btnCancelar;

    public DialogoNuevoRamo(Frame parent) {
        super(parent, "Nuevo Ramo", true);
        setSize(450, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        cardLayout = new CardLayout();
        panelContenedor = new JPanel(cardLayout);

        panelDatosRamo = new PanelDatosRamo();
        panelEvaluaciones = new PanelActividades("Ingrese sus evaluaciones");
        panelTareas = new PanelActividades("Ingrese sus tareas");

        panelContenedor.add(panelDatosRamo, PASO_DATOS);
        panelContenedor.add(panelEvaluaciones, PASO_EVALUACIONES);
        panelContenedor.add(panelTareas, PASO_TAREAS);

        add(panelContenedor, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnCancelar = new JButton("Cancelar");
        btnAtras = new JButton("Atrás");
        btnSiguiente = new JButton("Siguiente");
        btnFinalizar = new JButton("Finalizar");

        panelBotones.add(btnCancelar);
        panelBotones.add(btnAtras);
        panelBotones.add(btnSiguiente);
        panelBotones.add(btnFinalizar);

        add(panelBotones, BorderLayout.SOUTH);

    }
    private void actualizarEstadoBotones() {
        boolean datosRamoValidos = panelDatosRamo.tieneDatosValidos();

        btnAtras.setEnabled(pasoActual > 1);

        btnSiguiente.setVisible(pasoActual < 3);
        btnSiguiente.setEnabled(pasoActual == 1 ? datosRamoValidos : true);

        btnFinalizar.setVisible(pasoActual == 3);
        btnFinalizar.setEnabled(datosRamoValidos);
    }
    private void configurarNavegacion() {
        btnSiguiente.addActionListener(e -> {
            if (pasoActual == 1 && panelDatosRamo.tieneDatosValidos()) {
                pasoActual = 2;
                cardLayout.show(panelContenedor, PASO_EVALUACIONES);
                actualizarEstadoBotones();
            } else if (pasoActual == 2) {
                pasoActual = 3;
                cardLayout.show(panelContenedor, PASO_TAREAS);
                actualizarEstadoBotones();
            }
        });

        btnAtras.addActionListener(e -> {
            if (pasoActual == 3) {
                pasoActual = 2;
                cardLayout.show(panelContenedor, PASO_EVALUACIONES);
                actualizarEstadoBotones();
            } else if (pasoActual == 2) {
                pasoActual = 1;
                cardLayout.show(panelContenedor, PASO_DATOS);
                actualizarEstadoBotones();
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        panelDatosRamo.agregarListenerNombre(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { actualizarEstadoBotones(); }
            @Override public void removeUpdate(DocumentEvent e) { actualizarEstadoBotones(); }
            @Override public void changedUpdate(DocumentEvent e) { actualizarEstadoBotones(); }
        });
    }
    public PanelDatosRamo getPanelDatosRamo() {
        return panelDatosRamo;
    }

    public PanelActividades getPanelEvaluaciones() {
        return panelEvaluaciones;
    }

    public PanelActividades getPanelTareas() {
        return panelTareas;
    }

    public void setFinalizarListener(ActionListener listener) {
        btnFinalizar.addActionListener(listener);
    }
}
