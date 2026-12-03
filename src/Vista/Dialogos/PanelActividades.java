package Vista.Dialogos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PanelActividades extends JPanel {
    private JTextField txtNombre;
    private JTextField txtFecha;
    private JComboBox<String> cmbPrioridad;
    private JButton btnAgregar;
    private JPanel panelListaIngresadas;

    public PanelActividades(String tituloEncabezado) {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel(tituloEncabezado);
        add(lblTitulo, BorderLayout.NORTH);


        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 5, 5));
        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Fecha:"));
        txtFecha = new JTextField();
        panelFormulario.add(txtFecha);

        panelFormulario.add(new JLabel("Prioridad:"));
        cmbPrioridad = new JComboBox<>(new String[]{"Baja", "Media", "Alta"});
        panelFormulario.add(cmbPrioridad);

        panelFormulario.add(new JLabel("")); // Espacio vacío para alinear el botón
        btnAgregar = new JButton("Agregar");
        panelFormulario.add(btnAgregar);


        panelListaIngresadas = new JPanel();
        panelListaIngresadas.setLayout(new BoxLayout(panelListaIngresadas, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(panelListaIngresadas);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Ingresadas"));

        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.add(panelFormulario, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        add(panelCentral, BorderLayout.CENTER);
    }


    public void setAgregarListener(ActionListener listener) {
        btnAgregar.addActionListener(listener);
    }

    public String getNombreIngresado() {
        return txtNombre.getText().trim();
    }

    public String getFechaIngresada() {
        return txtFecha.getText().trim();
    }

    public String getPrioridadIngresada() {
        return (String) cmbPrioridad.getSelectedItem();
    }

    public void limpiarCampos() {
        txtNombre.setText("");
        txtFecha.setText("");
        cmbPrioridad.setSelectedIndex(0);
    }

    public void agregarTarjetaVisual(String nombre, String fecha, String prioridad) {
        JPanel tarjeta = crearTarjeta(nombre, fecha, prioridad);
        panelListaIngresadas.add(tarjeta);
        panelListaIngresadas.revalidate();
        panelListaIngresadas.repaint();
    }

    private JPanel crearTarjeta(String nombre, String fecha, String prioridad) {
        JPanel tarjeta = new JPanel(new BorderLayout(10, 5));
        tarjeta.setBorder(BorderFactory.createEtchedBorder());
        tarjeta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JPanel panelInfo = new JPanel(new GridLayout(2, 1));
        panelInfo.add(new JLabel(nombre));
        panelInfo.add(new JLabel(fecha));

        tarjeta.add(panelInfo, BorderLayout.CENTER);
        tarjeta.add(new JLabel("[" + prioridad + "]"), BorderLayout.EAST);

        return tarjeta;
    }

}