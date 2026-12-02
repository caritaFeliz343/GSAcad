package Vista;

import Controlador.*;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

	private Controlador controlador;
	private CardLayout cartas;
	private JPanel contenedor;

	// Constantes para identificar cada vista sin errores de tipeo
	public static final String VISTA_1 = "VISTA_1";
	public static final String VISTA_2 = "VISTA_2";
	public static final String VISTA_3 = "VISTA_3";

	public VentanaPrincipal(Controlador controlador) {
		this.controlador = controlador;
		inicializarVentana();
	}

	// Constructor vacío por si necesitas probar la vista sin controlador aún
	public VentanaPrincipal() {
		inicializarVentana();
	}

	public void inicializarVentana() {
		setTitle("Gestor Académico");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10, 10));

		// 1. Barra lateral izquierda con los 3 botones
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

		cartas = new CardLayout();
		contenedor = new JPanel(cartas);

		JPanel panel1 = new JPanel();
		JPanel panel2 = new JPanel();
		JPanel panel3 = new JPanel();

		panel1.setBorder(BorderFactory.createTitledBorder("Panel 1"));
		panel2.setBorder(BorderFactory.createTitledBorder("Panel 2"));
		panel3.setBorder(BorderFactory.createTitledBorder("Panel 3"));

		contenedor.add(panel1, VISTA_1);
		contenedor.add(panel2, VISTA_2);
		contenedor.add(panel3, VISTA_3);


		btnVista1.addActionListener(e -> mostrarVista(VISTA_1));
		btnVista2.addActionListener(e -> mostrarVista(VISTA_2));
		btnVista3.addActionListener(e -> mostrarVista(VISTA_3));

		add(barraLateral, BorderLayout.WEST);
		add(contenedor, BorderLayout.CENTER);
	}


	public void mostrarVista(String nombre) {
		cartas.show(contenedor, nombre);
	}

	public void actualizar() {
		contenedor.revalidate();
		contenedor.repaint();
	}
}