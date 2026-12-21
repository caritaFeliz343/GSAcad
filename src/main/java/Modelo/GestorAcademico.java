package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Map;

public class GestorAcademico {

	private ArrayList<Ramo> ramos = new ArrayList<>();

	private static final Comparator<Actividad> ORDEN_ACTIVIDADES =
			Comparator.comparing(Actividad::getPrioridad)
					.reversed()
					.thenComparing(Actividad::getFecha);

	public void agregarRamo(Ramo ramo)
	{
		ramos.add(ramo);
	}

	public void eliminarRamo(Ramo ramo)
	{
		ramos.remove(ramo);
	}

	public ArrayList<Ramo> getRamos()
	{
		return ramos;
	}
	public List<Map.Entry<Actividad, Ramo>> obtenerActividades()
	{
		List<Map.Entry<Actividad, Ramo>> actividades =
				new ArrayList<>();

		for (Ramo ramo : ramos)
		{
			for (Actividad actividad : ramo.getActividades())
			{
				actividades.add(Map.entry(actividad, ramo));
			}
		}

		actividades.sort(
				Map.Entry.comparingByKey(ORDEN_ACTIVIDADES)
		);

		return actividades;
	}

	public List<Actividad> obtenerActividadesPorRamo(Ramo ramo)
	{
		List<Actividad> actividades =
				new ArrayList<>(ramo.getActividades());

		actividades.sort(ORDEN_ACTIVIDADES);

		return actividades;
	}


	public List<Actividad> actividadesDelDia(int fecha) {
		// TODO - implement GestorAcademico.actividadesDelDia
		throw new UnsupportedOperationException();
	}

}