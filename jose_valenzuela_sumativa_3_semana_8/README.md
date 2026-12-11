# LlanquihueTourApp
Proyecto Java Swing para la actividad “Integrando interfaces, polimorfismo y estructuras dinámicas”.

## Ejecutar en IntelliJ IDEA
1. Abre la carpeta LlanquihueTourApp con **Open**.
2. Configura un JDK instalado (Java 8 o superior).
3. Abre src/ui/Main.java y ejecuta main.

No requiere dependencias externas; los registros se guardan en memoria.

## Estructura
- model/Registrable.java: contrato mostrarResumen().
- model/Persona.java: clase base abstracta.
- GuiaTuristico y ColaboradorExterno heredan de Persona; Vehiculo implementa Registrable.
- data/GestorEntidades.java: ArrayList<Registrable>, recorrido e instanceof.
- ui/VentanaPrincipal.java: GUI para ingresar y mostrar registros.
- ui/Main.java: punto de entrada.
