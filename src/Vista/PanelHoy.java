package Vista;

import Controlador.*;

import javax.swing.*;
import java.awt.*;

public class PanelHoy extends JPanel {

	private Controlador controlador;

	public PanelHoy() {
		setLayout(new BorderLayout());
		setBackground(new Color(0xD5, 0xF5, 0xD5));   // azul

		JLabel etiqueta = new JLabel("Panel hoy", SwingConstants.CENTER);
		etiqueta.setFont(new Font("SansSerif", Font.BOLD, 32));
		add(etiqueta, BorderLayout.CENTER);
	}
	public void actualizar() {
		// TODO - implement PanelHoy.actualizar
		throw new UnsupportedOperationException();
	}

}