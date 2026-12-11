package Modelo;

import java.util.ArrayList;

public class Ramo {

	private String nombre;
	private ArrayList<Actividad> actividades;
	private String colorHex;
	private PrioridadRamo prioridad;

	public Ramo(String nombre, PrioridadRamo prioridad, String colorHex) {
		if(nombre == null ||  nombre.isBlank())
		{
			throw new  IllegalArgumentException("El nombre es obligatorio");
		}
		if(prioridad == null)
		{
			throw new  IllegalArgumentException("La prioridad es obligatoria");
		}
		if(colorHex == null || !colorHex.matches("#[0-9A-Fa-f]{6}") )
		{
			throw new  IllegalArgumentException("Color invalido: " + colorHex);
		}
		this.nombre = nombre;
		this.colorHex = colorHex;
		this.prioridad = prioridad;
		this.actividades = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public String getColorHex()
	{
		return colorHex;
	}
	public PrioridadRamo getPrioridad()
	{
		return prioridad;
	}

	public ArrayList<Actividad> getActividades() {
		return actividades;
	}

	public void agregarActividad(Actividad actividad) {
		actividades.add(actividad);
	}

	public void eliminarActividad(Actividad actividad) {
		actividades.remove(actividad);
	}

}