package model;

/**
 * Clase que representa la dirección física de una persona.
 *
 * **Se utiliza como composición dentro de la
 * clase "Persona". Almacena los datos de ubicación geográfica
 * de clientes, guías y empleados de Llanquihue Tour.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Direccion {

    // 1.0 Atributos privados de la clase Direccion
    /** 1.1 Calle y número del domicilio */
    private String calle;

    /** 1.2 Ciudad o localidad */
    private String ciudad;

    /** 1.3 Región del país */
    private String region;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param calle  Nombre de la calle y número
     * @param ciudad Ciudad o localidad
     * @param region Región del país
     */
    public Direccion(String calle, String ciudad, String region) {
        // 2.1.1 Asignar calle
        this.calle = calle;
        // 2.1.2 Asignar ciudad
        this.ciudad = ciudad;
        // 2.1.3 Asignar región
        this.region = region;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa los atributos con valores vacíos.
     */
    public Direccion() {
        // 2.2.1 Valores por defecto
        this.calle = "";
        this.ciudad = "";
        this.region = "";
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna la calle del domicilio.
     *
     * @return Calle y número
     */
    public String getCalle() {
        return calle;
    }

    /**
     * 3.2 Retorna la ciudad del domicilio.
     *
     * @return Ciudad o localidad
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     * 3.3 Retorna la región del domicilio.
     *
     * @return Región del país
     */
    public String getRegion() {
        return region;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece la calle del domicilio.
     *
     * @param calle Calle y número
     */
    public void setCalle(String calle) {
        this.calle = calle;
    }

    /**
     * 4.2 Establece la ciudad del domicilio.
     *
     * @param ciudad Ciudad o localidad
     */
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    /**
     * 4.3 Establece la región del domicilio.
     *
     * @param region Región del país
     */
    public void setRegion(String region) {
        this.region = region;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la dirección.
     *
     * @return Cadena con los datos de la dirección formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Formato: Calle, Ciudad, Región
        return calle + ", " + ciudad + ", " + region;
    }
}
