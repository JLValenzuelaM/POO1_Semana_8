package ui;
import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import javax.swing.*;
import java.awt.*;
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea areaResumen = new JTextArea(14, 64);
    public VentanaPrincipal() {
        super("Llanquihue Tour | Gestión de entidades");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JLabel titulo = new JLabel("Gestión de guías, vehículos y colaboradores", SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 8, 4, 8));
        add(titulo, BorderLayout.NORTH);
        areaResumen.setEditable(false);
        areaResumen.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(new JScrollPane(areaResumen), BorderLayout.CENTER);
        JPanel botones = new JPanel(new FlowLayout());
        JButton guia = new JButton("Ingresar guía");
        JButton vehiculo = new JButton("Ingresar vehículo");
        JButton colaborador = new JButton("Ingresar colaborador");
        JButton mostrar = new JButton("Mostrar registros");
        guia.addActionListener(e -> ingresarGuia());
        vehiculo.addActionListener(e -> ingresarVehiculo());
        colaborador.addActionListener(e -> ingresarColaborador());
        mostrar.addActionListener(e -> actualizarResumen());
        botones.add(guia); botones.add(vehiculo); botones.add(colaborador); botones.add(mostrar);
        add(botones, BorderLayout.SOUTH);
        setMinimumSize(new Dimension(760, 400));
        pack(); setLocationRelativeTo(null); actualizarResumen();
    }
    private String pedirTexto(String pregunta) {
        while (true) {
            String valor = JOptionPane.showInputDialog(this, pregunta);
            if (valor == null) return null;
            valor = valor.trim();
            if (!valor.isEmpty()) return valor;
            JOptionPane.showMessageDialog(this, "El campo no puede quedar vacío.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
        }
    }
    private Integer pedirEntero(String pregunta) {
        while (true) {
            String valor = pedirTexto(pregunta);
            if (valor == null) return null;
            try { int numero = Integer.parseInt(valor); if (numero >= 0) return numero; }
            catch (NumberFormatException ignorado) { }
            JOptionPane.showMessageDialog(this, "Ingresa un entero igual o mayor que cero.", "Dato no válido", JOptionPane.WARNING_MESSAGE);
        }
    }
    private void ingresarGuia() {
        String n = pedirTexto("Nombre del guía:"); if (n == null) return;
        String r = pedirTexto("RUT:"); if (r == null) return;
        String i = pedirTexto("Idioma:"); if (i == null) return;
        Integer a = pedirEntero("Años de experiencia:"); if (a == null) return;
        gestor.agregar(new GuiaTuristico(n, r, i, a)); actualizarResumen();
    }
    private void ingresarVehiculo() {
        String p = pedirTexto("Patente:"); if (p == null) return;
        String t = pedirTexto("Tipo de vehículo (van, bus, etc.):"); if (t == null) return;
        Integer c = pedirEntero("Capacidad de pasajeros:"); if (c == null) return;
        gestor.agregar(new Vehiculo(p, t, c)); actualizarResumen();
    }
    private void ingresarColaborador() {
        String n = pedirTexto("Nombre del colaborador:"); if (n == null) return;
        String r = pedirTexto("RUT:"); if (r == null) return;
        String s = pedirTexto("Servicio que ofrece:"); if (s == null) return;
        String c = pedirTexto("Teléfono o correo de contacto:"); if (c == null) return;
        gestor.agregar(new ColaboradorExterno(n, r, s, c)); actualizarResumen();
    }
    private void actualizarResumen() {
        areaResumen.setText(gestor.generarResumen());
        areaResumen.setCaretPosition(0);
    }
}
