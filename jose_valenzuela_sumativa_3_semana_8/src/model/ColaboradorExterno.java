package model;
public class ColaboradorExterno extends Persona {
    private final String servicio, contacto;
    public ColaboradorExterno(String nombre, String rut, String servicio, String contacto) {
        super(nombre, rut); this.servicio = servicio; this.contacto = contacto;
    }
    @Override public String mostrarResumen() {
        return "Colaborador externo: " + getNombre() + " (RUT " + getRut() + ") | Servicio: "
                + servicio + " | Contacto: " + contacto;
    }
}
