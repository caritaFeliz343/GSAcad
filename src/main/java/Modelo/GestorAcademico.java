package Modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorAcademico {

	private ArrayList<Ramo> ramos = new ArrayList<>();

	public void agregarRamo(Ramo ramo)
	{
		ramos.add(ramo);
	}

	public void eliminarRamo() {
		// TODO - implement GestorAcademico.eliminarRamo
		throw new UnsupportedOperationException();
	}

	public ArrayList<Ramo> getRamos()
	{
		return ramos;
	}
	public List<Actividad> actividadesPorPrioridad() {
		// TODO - implement GestorAcademico.actividadesPorPrioridad
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param fecha
	 */
	public List<Actividad> actividadesDelDia(int fecha) {
		// TODO - implement GestorAcademico.actividadesDelDia
		throw new UnsupportedOperationException();
	}

}