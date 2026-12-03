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


}