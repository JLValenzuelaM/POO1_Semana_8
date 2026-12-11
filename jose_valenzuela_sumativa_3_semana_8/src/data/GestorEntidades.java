package data;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();
    public void agregar(Registrable entidad) {
        if (entidad == null) throw new IllegalArgumentException("La entidad no puede ser nula.");
        entidades.add(entidad);
        System.out.println(entidad.mostrarResumen());
    }
    public List<Registrable> obtenerTodas() { return Collections.unmodifiableList(entidades); }
    public String generarResumen() {
        if (entidades.isEmpty()) return "Aún no hay entidades registradas.";
        StringBuilder resumen = new StringBuilder();
        for (Registrable entidad : entidades) {
            resumen.append(entidad.mostrarResumen());
            if (entidad instanceof GuiaTuristico) resumen.append(" [Tipo detectado: guía turístico]");
            else if (entidad instanceof Vehiculo) resumen.append(" [Tipo detectado: vehículo]");
            else if (entidad instanceof ColaboradorExterno) resumen.append(" [Tipo detectado: colaborador externo]");
            else resumen.append(" [Tipo detectado: otra entidad]");
            resumen.append(System.lineSeparator());
        }
        return resumen.toString();
    }
}
