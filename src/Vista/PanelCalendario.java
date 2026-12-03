package Vista;

import Controlador.*;
import Vista.Dialogos.DialogoNuevoRamo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PanelCalendario extends JPanel {

	private Controlador controlador;
	private VentanaPrincipal ventanaPrincipal;
	private JButton btnNuevoRamo;

	public PanelCalendario() {
		setLayout(new BorderLayout());
		setBackground(new Color(0xFF, 0xE3, 0xC2));   // azul

		JLabel etiqueta = new JLabel("Panel Calendario", SwingConstants.CENTER);
		etiqueta.setFont(new Font("SansSerif", Font.BOLD, 32));
		add(etiqueta, BorderLayout.CENTER);

        btnNuevoRamo = new JButton("Nuevo Ramo");
		add(btnNuevoRamo, BorderLayout.NORTH);


	}
		public void setNuevoRamoListener(ActionListener listener) {
		btnNuevoRamo.addActionListener(listener);
	}


	public void actualizar() {
		// TODO - implement PanelCalendario.actualizar
		throw new UnsupportedOperationException();
	}

}