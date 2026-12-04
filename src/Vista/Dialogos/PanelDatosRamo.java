package Vista.Dialogos;
import javax.swing.*;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class PanelDatosRamo extends JPanel {
    private JTextField txtNombre;
    private JButton btnElegirColor;
    private Color colorSeleccionado = Color.BLUE;

    public PanelDatosRamo() {
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Nombre del Ramo:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Color:"));
        btnElegirColor = new JButton("Seleccionar Color");
        btnElegirColor.addActionListener(e -> {
            Color nuevoColor = JColorChooser.showDialog(this, "Elige un color", colorSeleccionado);
            if (nuevoColor != null) {
                colorSeleccionado = nuevoColor;
            }
        });
        add(btnElegirColor);
    }


    public String getNombreRamo() {
        return txtNombre.getText().trim();
    }

    public Color getColorRamo() {
        return colorSeleccionado;
    }

    public boolean tieneDatosValidos() {
        return !txtNombre.getText().trim().isEmpty();
    }

    public void agregarListenerNombre(DocumentListener listener) {
        txtNombre.getDocument().addDocumentListener(listener);
    }


}