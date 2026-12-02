package Vista;

import Controlador.*;

import javax.swing.*;
import java.awt.*;

public class PanelPrioridad extends JPanel {

	public PanelPrioridad() {
		setLayout(new BorderLayout());
		setBackground(new Color(0xCF, 0xE8, 0xFF));   // azul

		JLabel etiqueta = new JLabel("Panel prioridad", SwingConstants.CENTER);
		etiqueta.setFont(new Font("SansSerif", Font.BOLD, 32));
		add(etiqueta, BorderLayout.CENTER);
	}

	private Controlador controlador;

	public void actualizar() {
		// TODO - implement PanelPrioridad.actualizar
		throw new UnsupportedOperationException();
	}

}