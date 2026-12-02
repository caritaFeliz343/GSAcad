package Vista;

import Controlador.*;

import javax.swing.*;
import java.awt.*;

public class PanelCalendario extends JPanel {

	private Controlador controlador;

	public PanelCalendario() {
		setLayout(new BorderLayout());
		setBackground(new Color(0xFF, 0xE3, 0xC2));   // azul

		JLabel etiqueta = new JLabel("Panel Calendario", SwingConstants.CENTER);
		etiqueta.setFont(new Font("SansSerif", Font.BOLD, 32));
		add(etiqueta, BorderLayout.CENTER);
	}

	public void actualizar() {
		// TODO - implement PanelCalendario.actualizar
		throw new UnsupportedOperationException();
	}

}