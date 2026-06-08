package model;

/**
 * Clase que representa a un cliente de la agencia Llanquihue Tour.
 *
 * **Hijo de la clase base "Persona" y agrega atributos
 * específicos del rol de cliente: nacionalidad y número de reservas
 * realizadas en la agencia.**
 *
 * @author Nicolás Vargas
 * 
 * @see Persona
 */
public class Cliente extends Persona {

    // 1.0 Atributos privados propios del Cliente
    /** 1.1 Nacionalidad del cliente */
    private String nacionalidad;

    /** 1.2 Número total de reservas realizadas por el cliente */
    private int cantidadReservas;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Llama al constructor de la superclase "Persona" con super().
     *
     * @param nombre           Nombre completo
     * @param rut              RUT de la persona
     * @param telefono         Número de teléfono
     * @param correo           Correo electrónico
     * @param direccion        Objeto "Direccion" con la ubicación
     * @param nacionalidad     Nacionalidad del cliente
     * @param cantidadReservas Número de reservas realizadas
     */
    public Cliente(String nombre, String rut, String telefono,
                   String correo, Direccion direccion,
                   String nacionalidad, int cantidadReservas) {
        // 2.1.1 Llamar al constructor de la clase padre Persona
        super(nombre, rut, telefono, correo, direccion);
        // 2.1.2 Asignar atributos propios de Cliente
        this.nacionalidad = nacionalidad;
        this.cantidadReservas = cantidadReservas;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Llama al constructor vacío del padre e inicializa atributos propios.
     */
    public Cliente() {
        // 2.2.1 Llamar al constructor vacío de la clase padre
        super();
        // 2.2.2 Valores por defecto
        this.nacionalidad = "";
        this.cantidadReservas = 0;
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna la nacionalidad del cliente.
     *
     * @return Nacionalidad
     */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /**
     * 3.2 Retorna la cantidad de reservas del cliente.
     *
     * @return Número de reservas
     */
    public int getCantidadReservas() {
        return cantidadReservas;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece la nacionalidad del cliente.
     *
     * @param nacionalidad Nacionalidad
     */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     * 4.2 Establece la cantidad de reservas del cliente.
     *
     * @param cantidadReservas Número de reservas
     */
    public void setCantidadReservas(int cantidadReservas) {
        this.cantidadReservas = cantidadReservas;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del cliente.
     * Extiende el toString() de la clase padre con datos propios.
     *
     * @return Cadena con todos los datos del cliente formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar datos propios
        return "[CLIENTE] "
             + super.toString()
             + " | Nacionalidad: " + nacionalidad
             + " | Reservas: " + cantidadReservas;
    }
}
