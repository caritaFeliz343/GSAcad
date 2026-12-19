package Controlador;

import Modelo.Actividad;
import Modelo.GestorAcademico;
import Modelo.PrioridadRamo;
import Modelo.Ramo;

import java.util.List;

public class Controlador {

	private final GestorAcademico gestor = new GestorAcademico();

	public void iniciar() {
		// TODO - implement Controlador.iniciar
		throw new UnsupportedOperationException();
	}


	public void agregarRamo(String nombreRamo, PrioridadRamo prioridad, String colorHex)
	{
		Ramo ramoNuevo = new Ramo(nombreRamo, prioridad, colorHex);
		gestor.agregarRamo(ramoNuevo);
	}

	public List<Ramo> obtenerRamos()
	{
		return gestor.getRamos();
	}
	/**
	 * 
	 * @param ramo
	 * @param nombre
	 * @param prioridad
	 * @param fecha
	 */
	public void agregarTarea(int ramo, int nombre, int prioridad, int fecha) {
		// TODO - implement Controlador.agregarTarea
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param ramo
	 * @param nombre
	 * @param prioridad
	 * @param fecha
	 */
	public void agregarEvaluacion(int ramo, int nombre, int prioridad, int fecha) {
		// TODO - implement Controlador.agregarEvaluacion
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param actividad
	 * @param completada
	 */
	public void marcarActividad(Actividad actividad, boolean completada) {
		// TODO - implement Controlador.marcarActividad
		throw new UnsupportedOperationException();
	}


	public List<Actividad> getActividadesPorPrioridad() {
		// TODO - implement Controlador.getActividadesPorPrioridad
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param fecha
	 */
	public List<Actividad> getActividadesDelDia(int fecha) {
		// TODO - implement Controlador.getActividadesDelDia
		throw new UnsupportedOperationException();
	}

}