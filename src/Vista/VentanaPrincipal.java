package Vista;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.io.ByteArrayInputStream;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class VentanaPrincipal extends JFrame {

	private CardLayout cardLayout;
	private JPanel panelContenedor;

	public VentanaPrincipal() {
		setTitle("GSAcad");
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		// 1. Instanciar la clase externa de navegación y ponerla arriba
		BarraNavegacion nav = new BarraNavegacion();
		add(nav, BorderLayout.WEST);

		// 2. Crear el contenedor central con CardLayout
		cardLayout = new CardLayout();
		panelContenedor = new JPanel(cardLayout);

		//panelContenedor.add(new PanelUno(), "VISTA_1");
		//panelContenedor.add(new PanelDos(), "VISTA_2");
		//panelContenedor.add(new PanelTres(), "VISTA_3");

		add(panelContenedor, BorderLayout.CENTER);

		// 3. Conectar los botones de la barra con el cambio de vista
		nav.onClickVista1(e -> cardLayout.show(panelContenedor, "VISTA_1"));
		nav.onClickVista2(e -> cardLayout.show(panelContenedor, "VISTA_2"));
		nav.onClickVista3(e -> cardLayout.show(panelContenedor, "VISTA_3"));
	}
}