package Modelo;

import java.time.LocalDate;

public class Actividad {

	private String nombre;
	private PrioridadRamo prioridad;
	private LocalDate fecha;
	private EstadoActividad estadoActividad = EstadoActividad.POR_HACER;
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

	public EstadoActividad getEstadoActividad()
	{
		return estadoActividad;
	}
	public TipoActividad getTipoActividad()
	{
		return tipoActividad;
	}
	public LocalDate getFecha()
	{
		return fecha;
	}

	public void setEstadoActividad(EstadoActividad estadoActividad)
	{
		if (estadoActividad == null)
		{
			throw new IllegalArgumentException("El estado de actividad es obligatorio.");
		}
		this.estadoActividad = estadoActividad;
	}
	public boolean compararSiCompletado()
	{
		return estadoActividad == EstadoActividad.COMPLETADO;
	}
}