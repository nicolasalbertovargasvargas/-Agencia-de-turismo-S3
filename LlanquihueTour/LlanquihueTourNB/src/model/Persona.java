package model;

/**
 * Clase base que representa a cualquier persona vinculada con Llanquihue Tour.
 *
 * **Contiene los atributos comunes de todos los tipos de personas:
 * clientes, guías turísticos y empleados. Aplica encapsulamiento mediante
 * atributos privados y métodos públicos de acceso.**
 *
 * **Compone la clase "Direccion" ya que cada persona tiene una direccion y
 * representa la ubicación física de cada persona.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Persona {
 
    // 1.0 Atributos privados de la clase Persona
    /** 1.1 Nombre completo de la persona */
    private String nombre;
 
    /** 1.2 RUT único identificador */
    private String rut;
 
    /** 1.3 Número de teléfono de contacto */
    private String telefono;
 
    /** 1.4 Correo electrónico de la persona */
    private String correo;
 
    /**
     * 1.5 Dirección de residencia (composición con la clase Direccion).
     * Una Persona TIENE UNA Direccion → relación de composición.
     */
    private Direccion direccion;
 
    // =========================================================
    // 2.0 Constructores
    // =========================================================
 
    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre    Nombre completo
     * @param rut       RUT de la persona
     * @param telefono  Número de teléfono
     * @param correo    Correo electrónico
     * @param direccion Objeto Direccion con la ubicación
     */
    public Persona(String nombre, String rut, String telefono,
                   String correo, Direccion direccion) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar RUT con validación
        if (validarRut(rut)) {
            this.rut = rut;
        } else {
            System.out.println("RUT invalido: " + rut);
            this.rut = "";
        }
        // 2.1.3 Asignar teléfono
        this.telefono = telefono;
        // 2.1.4 Asignar correo
        this.correo = correo;
        // 2.1.5 Asignar dirección (composición)
        this.direccion = direccion;
    }
 
    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa todos los atributos con valores vacíos o nulos.
     */
    public Persona() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.rut = "";
        this.telefono = "";
        this.correo = "";
        this.direccion = new Direccion();
    }
 
    // =========================================================
    // 3.0 Getters
    // =========================================================
 
    /**
     * 3.1 Retorna el nombre de la persona.
     *
     * @return Nombre completo
     */
    public String getNombre() {
        return nombre;
    }
 
    /**
     * 3.2 Retorna el RUT de la persona.
     *
     * @return RUT
     */
    public String getRut() {
        return rut;
    }
 
    /**
     * 3.3 Retorna el teléfono de la persona.
     *
     * @return Número de teléfono
     */
    public String getTelefono() {
        return telefono;
    }
 
    /**
     * 3.4 Retorna el correo de la persona.
     *
     * @return Correo electrónico
     */
    public String getCorreo() {
        return correo;
    }
 
    /**
     * 3.5 Retorna la dirección de la persona.
     *
     * @return Objeto "Direccion"
     */
    public Direccion getDireccion() {
        return direccion;
    }
 
    // =========================================================
    // 4.0 Setters
    // =========================================================
 
    /**
     * 4.1 Establece el nombre de la persona.
     *
     * @param nombre Nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    /**
     * 4.2 Establece el RUT de la persona.
     * Valida el formato antes de asignar.
     *
     * @param rut RUT
     */
    public void setRut(String rut) {
        // 4.2.1 Validar formato antes de asignar
        if (validarRut(rut)) {
            this.rut = rut;
        } else {
            System.out.println("RUT invalido: " + rut + " \n");
            this.rut = "Rut Invalido";
        }
    }
 
    /**
     * 4.3 Establece el teléfono de la persona.
     *
     * @param telefono Número de teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
 
    /**
     * 4.4 Establece el correo de la persona.
     *
     * @param correo Correo electrónico
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }
 
    /**
     * 4.5 Establece la dirección de la persona.
     *
     * @param direccion Objeto " Direccion"
     */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
 
    // =========================================================
    // 5.0 Validador de RUT
    // =========================================================
 
    /**
     * 5.1 Valida que el RUT tenga el formato chileno correcto.
     *
     * **Formato aceptado: 7 u 8 dígitos, guion y dígito verificador
     * (número del 0 al 9 o letra K mayúscula).**
     *
     * Ejemplos validos: 12345678-9 / 9876543-K
     * NO debe tener puntos, solo guion verificador. 
     *
     * @param rut RUT a validar
     * @return true si el formato es válido, false si no
     */
    public boolean validarRut(String rut) {
        // 5.1.1 Verificar formato con expresión regular
        return rut.matches("[0-9]{7,8}-[0-9K]");
    }
 
    // =========================================================
    // 6.0 Método toString
    // =========================================================
 
    /**
     * 6.1 Retorna una representación legible de la persona.
     *
     * @return Cadena con los datos principales 
     */
    @Override
    public String toString() {
        // 6.1.1 Formato con todos los campos
        return "Nombre: " + nombre
             + " | RUT: " + rut
             + " | Telefono: " + telefono
             + " | Correo: " + correo
             + " | Direccion: " + direccion;
    }
}