package Vista;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class BarraNavegacion extends JPanel {

	private JButton btnVista1;
	private JButton btnVista2;
	private JButton btnVista3;

	public BarraNavegacion() {
		setLayout(new FlowLayout(FlowLayout.LEFT));

		btnVista1 = new JButton("Vista 1");
		btnVista2 = new JButton("Vista 2");
		btnVista3 = new JButton("Vista 3");

		add(btnVista1);
		add(btnVista2);
		add(btnVista3);
	}

	// Métodos para que VentanaPrincipal le asigne las acciones desde afuera
	public void onClickVista1(ActionListener listener) {
		btnVista1.addActionListener(listener);
	}

	public void onClickVista2(ActionListener listener) {
		btnVista2.addActionListener(listener);
	}

	public void onClickVista3(ActionListener listener) {
		btnVista3.addActionListener(listener);
	}
}