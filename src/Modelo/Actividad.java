package Modelo;

import java.time.LocalDate;

public abstract class Actividad {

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