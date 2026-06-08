package app;

import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;

/**
 * Clase principal del sistema de gestión de Llanquihue Tour.
 *
 * **Punto de entrada del programa. Instancia y muestra por consola
 * los distintos tipos de personas que participan en la agencia de turismo,
 * demostrando el uso de composición, herencia y encapsulamiento.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Main {

    /**
     * Método principal que ejecuta el sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   SISTEMA DE GESTIÓN - LLANQUIHUE TOUR      ");
        System.out.println("==============================================\n");

        // ======================================================
        // 1.0 Crear objeto Cliente 1 usando constructor CON parámetros
        // ======================================================
        Cliente cliente1 = new Cliente(
            "Maria Gonzalez",               // 1.1 Nombre
            "12345678-9",                 // 1.2 RUT
            "+56 9 8765 4321",              // 1.3 Teléfono
            "maria.gonzalez@mail.com",     // 1.4 Correo
            new Direccion(                  // 1.5 Dirección (composición)
                "Av. Las Calles 456",     // 1.5.1 Calle
                "Puerto Montt",             // 1.5.2 Ciudad
                "Los Lagos"                 // 1.5.3 Región
            ),
            "Chilena",                      // 1.6 Nacionalidad
            3                              // 1.7 Cantidad de reservas
        );

        // ======================================================
        // 2.0 Crear objeto Cliente 2 usando constructor SIN parámetros
        // ======================================================
        Cliente cliente2 = new Cliente();
        // 2.1 Asignar datos con Setters
        cliente2.setNombre("Carlos Plaza");
        cliente2.setRut("9876543-2");
        cliente2.setTelefono("+56 9 1234 5678");
        cliente2.setCorreo("carlos.plaza@mail.com");
        // 2.2 Crear y asignar Dirección con Setter (composición)
        Direccion dirCliente2 = new Direccion();
        dirCliente2.setCalle("Calle Sector 78");
        dirCliente2.setCiudad("Llanquihue");
        dirCliente2.setRegion("Los Lagos");
        cliente2.setDireccion(dirCliente2);
        cliente2.setNacionalidad("Chileno");
        cliente2.setCantidadReservas(7);

        // ======================================================
        // 3.0 Crear objeto Empleado usando constructor CON parámetros
        // ======================================================
        Empleado empleado1 = new Empleado(
            "Rosa Rojas",                  // 3.1 Nombre
            "15678901-3",                 // 3.2 RUT
            "+56 9 5555 6666",              // 3.3 Teléfono
            "rosa.rojas@llanquihuetour.cl",// 3.4 Correo
            new Direccion(                  // 3.5 Dirección (composición)
                "Pasaje Pueblo 12",    // 3.5.1 Calle
                "Llanquihue",              // 3.5.2 Ciudad
                "Los Lagos"                // 3.5.3 Región
            ),
            "Coordinadora de Operaciones",  // 3.6 Cargo
            850000.0                        // 3.7 Sueldo mensual
        );

        // ======================================================
        // 4.0 Crear objeto GuiaTuristico usando constructor CON parámetros
        // ======================================================
        GuiaTuristico guia1 = new GuiaTuristico(
            "Pedro Pascal",              // 4.1 Nombre
            "14321987-5",                 // 4.2 RUT
            "+56 9 7777 8888",              // 4.3 Teléfono
            "pedro.p@llanquihuetour.cl",    // 4.4 Correo
            new Direccion(                  // 4.5 Dirección (composición)
                "Camino Al Lago 890",        // 4.5.1 Calle
                "Frutillar",               // 4.5.2 Ciudad
                "Los Lagos"                // 4.5.3 Región
            ),
            "Guía Senior",                  // 4.6 Cargo
            750000.0,                       // 4.7 Sueldo mensual
            "Espanol / Ingles",             // 4.8 Idioma
            "Tours por la Naturaleza"  // 4.9 Especialidad
        );

        // ======================================================
        // 5.0 Crear objeto GuiaTuristico 2 usando constructor SIN parámetros
        // ======================================================
        GuiaTuristico guia2 = new GuiaTuristico();
        // 5.1 Asignar datos con Setters
        guia2.setNombre("Ana Alarcon");
        guia2.setRut("16543210-K");
        guia2.setTelefono("+56 9 9999 0000");
        guia2.setCorreo("ana.a@llanquihuetour.cl");
        // 5.2 Crear y asignar Dirección con Setter (composición)
        Direccion dirGuia2 = new Direccion("Los Manantiales 34", "Puerto Varas", "Los Lagos");
        guia2.setDireccion(dirGuia2);
        guia2.setCargo("Guía Especializada");
        guia2.setSueldoMensual(720000.0);
        guia2.setIdioma("Espanol / Frances");
        guia2.setEspecialidad("Rutas Gastronomicas y Culturales");

        // ======================================================
        // 6.0 Mostrar todos los objetos por consola usando toString()
        // ======================================================
        // 6.1 toString() se llama automáticamente al usar println()
        System.out.println("--- CLIENTES ---");
        System.out.println(cliente1);
        System.out.println(cliente2);

        System.out.println("\n--- EMPLEADOS ---");
        System.out.println(empleado1);

        System.out.println("\n--- GUÍAS TURÍSTICOS ---");
        System.out.println(guia1);
        System.out.println(guia2);

        System.out.println("\n==============================================");
        System.out.println("   FIN DEL SISTEMA                           ");
        System.out.println("==============================================");
    }
}
