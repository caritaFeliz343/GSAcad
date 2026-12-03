package Modelo;

import java.awt.*;
import java.util.ArrayList;

public class Ramo {

	private String nombre;
	private Color color;
	private ArrayList<Actividad> actividades;
	private ArrayList<Evaluacion> evaluaciones;
	public Ramo(String nombre) {
		this.nombre = nombre;
		this.evaluaciones = new ArrayList<>();
	}

	public String getNombreRamo() {
		return nombre;
	}

	public void agregarActividad() {
		// TODO - implement Ramo.agregarActividad
		throw new UnsupportedOperationException();
	public ArrayList<Evaluacion> getEvaluaciones() {
		return evaluaciones;
	}
	}

	/**
	 * 
	 * @param index
	 */
	public void eliminarActividad(int index) {
		// TODO - implement Ramo.eliminarActividad
		throw new UnsupportedOperationException();
	}

	public void getActividades() {
		// TODO - implement Ramo.getActividades
		throw new UnsupportedOperationException();
	}

}