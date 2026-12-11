package model;
public class Vehiculo implements Registrable {
    private final String patente, tipo;
    private final int capacidad;
    public Vehiculo(String patente, String tipo, int capacidad) {
        this.patente = patente; this.tipo = tipo; this.capacidad = capacidad;
    }
    @Override public String mostrarResumen() {
        return "Vehículo: " + tipo + " | Patente: " + patente + " | Capacidad: " + capacidad + " pasajeros";
    }
}
