package Modelo;

import java.util.ArrayList;

public class Ramo {

	private String nombre;
	private ArrayList<Actividad> actividades;
	public Ramo(String nombre, PrioridadRamo prioridad, String colorHex) {
		this.nombre = nombre;
		this.actividades = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public ArrayList<Actividad> getActividades() {
		return actividades;
	}

	public void agregarActividad(Actividad actividad) {
		actividades.add(actividad);
	}

	public void eliminarActvidad(int index) {
		actividades.remove(index);
	}

}