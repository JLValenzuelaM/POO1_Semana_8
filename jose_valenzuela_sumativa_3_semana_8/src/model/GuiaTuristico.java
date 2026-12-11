package model;
public class GuiaTuristico extends Persona {
    private final String idioma;
    private final int aniosExperiencia;
    public GuiaTuristico(String nombre, String rut, String idioma, int aniosExperiencia) {
        super(nombre, rut); this.idioma = idioma; this.aniosExperiencia = aniosExperiencia;
    }
    @Override public String mostrarResumen() {
        return "Guía turístico: " + getNombre() + " (RUT " + getRut() + ") | Idioma: " + idioma
                + " | Experiencia: " + aniosExperiencia + " años";
    }
}
