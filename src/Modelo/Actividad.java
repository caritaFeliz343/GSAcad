package Modelo;

import java.time.LocalDate;

public class Actividad {

	public Actividad(String nombre, int prioridad, LocalDate fecha, TipoActividad tipoActividad)
	{
		this.nombre = nombre;
		this.prioridad = prioridad;
		this.fecha = fecha;
		this.tipoActividad = tipoActividad;
	}

	private String nombre;
	private int prioridad;
	private LocalDate fecha;
	private boolean completado = false;
	private TipoActividad tipoActividad;

	public String getNombreActividad()
	{
		return nombre;
	}
	public int getPrioridad()
	{
		return prioridad;
	}
	public boolean getCompletado()
	{
		return completado;
	}
	public TipoActividad getTipoActividad()
	{
		return tipoActividad;
	}
	public LocalDate getFecha()
	{
		return fecha;
	}
	public void marcarCompletado()
	{
		this.completado = true;
	}		// en vez de setters
	public void desmarcarCompletado()
	{
		this.completado = false;
	}
}