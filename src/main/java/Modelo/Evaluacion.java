package main.java.Modelo;

public class Evaluacion extends Actividad {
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

    public void setPrioridad(int prioridad) {
        if (prioridad >= 1 && prioridad <= 3) {
            this.prioridad = prioridad;
        } else {
            this.prioridad = 1;
        }
    }
}