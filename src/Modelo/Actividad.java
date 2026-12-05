package Modelo;

import java.time.LocalDate;

public abstract class Actividad {

	public Actividad(String nombre, int prioridad, LocalDate fecha, boolean completado, TipoActividad tipoActividad)
	{
		this.nombre = nombre;
		this.prioridad = prioridad;
		this.fecha = fecha;
		this.completado = completado;
		this.tipoActividad = tipoActividad;
	}

	private String nombre;
	private int prioridad;
	private LocalDate fecha;
	private boolean completado;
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
}