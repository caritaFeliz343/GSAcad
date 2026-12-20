package Controlador;

import Modelo.*;

import java.time.LocalDate;

import java.util.List;

import java.util.Map;

public class Controlador {

	private final GestorAcademico gestor = new GestorAcademico();

	public void iniciar() {
		// TODO - implement Controlador.iniciar
		throw new UnsupportedOperationException();
	}


	public void crearRamo(String nombreRamo, PrioridadRamo prioridad, String colorHex)
	{
		Ramo ramoNuevo = new Ramo(nombreRamo, prioridad, colorHex);
		gestor.agregarRamo(ramoNuevo);
	}

	public void eliminarRamo(Ramo ramo)
	{
		gestor.eliminarRamo(ramo);
	}
	public List<Ramo> obtenerListaRamos()
	{
		return gestor.getRamos();
	}


	public Actividad crearTarea(Ramo ramo, String nombre,
								PrioridadRamo prioridad, LocalDate fecha) {

		Actividad tarea = new Actividad(
				nombre, prioridad, fecha, TipoActividad.TAREA
		);

		ramo.agregarActividad(tarea);

		return tarea;
	}

	public Actividad crearEvaluacion(Ramo ramo, String nombre,
									 PrioridadRamo prioridad, LocalDate fecha) {

		Actividad evaluacion = new Actividad(
				nombre, prioridad, fecha, TipoActividad.EVALUACION
		);

		ramo.agregarActividad(evaluacion);

		return evaluacion;
	}

	public void cambiarEstado(Actividad actividad, EstadoActividad estadoNuevo)
	{
		actividad.setEstadoActividad(estadoNuevo);
	}

	public List<Map.Entry<Actividad, Ramo>> obtenerActividades()
	{
		return gestor.obtenerActividades();
	}

	public List<Actividad> obtenerActividadesRamo(Ramo ramo)
	{
		return gestor.obtenerActividadesPorRamo(ramo);
	}

	public List<Actividad> getActividadesDelDia(int fecha) {
		// TODO - implement Controlador.getActividadesDelDia
		throw new UnsupportedOperationException();
	}

}