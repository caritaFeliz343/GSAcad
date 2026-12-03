package Modelo;

public class Evaluacion {
    private String nombre;
    private int prioridad;

    public Evaluacion(String nombre, int prioridad) {
        this.nombre = nombre;
        setPrioridad(prioridad);
    }

    public String getNombreEvaluacion() {
        return nombre;
    }

    public int getPrioridadEvaluacion() {
        return prioridad;
    }

}