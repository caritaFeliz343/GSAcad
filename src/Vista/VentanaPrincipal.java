package Vista;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class VentanaPrincipal extends JFrame {
	public static final String PANELPRIORIDAD = "PANELPRIORIDAD";
	public static final String PANELCALENDARIO = "PANELCALENDARIO";
	public static final String PANELHOY = "PANELHOY"
			;
	private CardLayout cardLayout;
	private JPanel panelContenedor;

	public VentanaPrincipal() {
		setTitle("GSAcad");
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		BarraNavegacion nav = new BarraNavegacion();
		add(nav, BorderLayout.WEST);

		// contenedor central
		cardLayout = new CardLayout();
		panelContenedor = new JPanel(cardLayout);

		panelContenedor.add(new PanelPrioridad(), PANELPRIORIDAD);
		panelContenedor.add(new PanelCalendario(), PANELCALENDARIO);
		panelContenedor.add(new PanelHoy(), PANELHOY);

		nav.onClickVista1(e -> mostrarVista(PANELPRIORIDAD));
		nav.onClickVista2(e -> mostrarVista(PANELCALENDARIO));
		nav.onClickVista3(e -> mostrarVista(PANELHOY));
	}

	public void mostrarVista(String nombre) {
		System.out.println("Mostrando: " + nombre);   // para comprobar en la consola
		cardLayout.show(panelContenedor, nombre)
	}
}