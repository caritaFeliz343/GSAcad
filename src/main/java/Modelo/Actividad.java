package Modelo;

import java.time.LocalDate;

public class Actividad {

	private String nombre;
	private PrioridadRamo prioridad;
	private LocalDate fecha;
	private boolean completado = false;
	private TipoActividad tipoActividad;

	public Actividad(String nombre, PrioridadRamo prioridad, LocalDate fecha, TipoActividad tipoActividad)
	{
		this.nombre = nombre;
		this.prioridad = prioridad;
		this.fecha = fecha;
		this.tipoActividad = tipoActividad;
	}


	public String getNombreActividad()
	{
		return nombre;
	}
	public PrioridadRamo getPrioridad()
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
	}		
	public void desmarcarCompletado()
	{
		this.completado = false;
	}
}