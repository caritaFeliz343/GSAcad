package main.java.Controlador;

import main.java.Modelo.*;
import Vista.VentanaPrincipal;

import java.util.List;

public class Controlador {

	private GestorAcademico gestor;
	private VentanaPrincipal ventana;

	public void iniciar() {
		// TODO - implement Controlador.iniciar
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param nombre
	 */
	public void agregarRamo(String nombre) {
		// TODO - implement Controlador.agregarRamo
		throw new UnsupportedOperationException();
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
	 * @param tarea
	 * @param completada
	 */
	public void marcarTarea(Tarea tarea, boolean completada) {
		// TODO - implement Controlador.marcarTarea
		throw new UnsupportedOperationException();
	}

	public List<Ramo> getRamos() {
		// TODO - implement Controlador.getRamos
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