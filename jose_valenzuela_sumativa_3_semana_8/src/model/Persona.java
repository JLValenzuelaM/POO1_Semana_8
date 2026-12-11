package model;
public abstract class Persona implements Registrable {
    private final String nombre;
    private final String rut;
    protected Persona(String nombre, String rut) { this.nombre = nombre; this.rut = rut; }
    public String getNombre() { return nombre; }
    public String getRut() { return rut; }
}
