package Vista;

import javax.swing.*;
import java.awt.*;

public class BarraNavegacion extends JFrame{

	private VentanaPrincipal ventana;
	private BarraNavegacion barraNavegacion;

	public BarraNavegacion() {
		inicializarBarra();
	}

	public void inicializarBarra() {
		JPanel barraLateral = new JPanel();
		barraLateral.setLayout(new BoxLayout(barraLateral, BoxLayout.Y_AXIS));
		barraLateral.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 10));

		JButton btnVista1 = new JButton("1");
		JButton btnVista2 = new JButton("2");
		JButton btnVista3 = new JButton("3");

		barraLateral.add(Box.createVerticalGlue());
		barraLateral.add(btnVista1);
		barraLateral.add(Box.createRigidArea(new Dimension(0, 15)));
		barraLateral.add(btnVista2);
		barraLateral.add(Box.createRigidArea(new Dimension(0, 15)));
		barraLateral.add(btnVista3);
		barraLateral.add(Box.createVerticalGlue());

		//Aca pongo las clases dond evan a diriigir los botones
		btnVista1.addActionListener(e -> mostrarVista(VISTA_1));
		btnVista2.addActionListener(e -> mostrarVista(VISTA_2));
		btnVista3.addActionListener(e -> mostrarVista(VISTA_3));
	}

}