package model;

/**
 * Clase que representa a un guía turístico de la agencia Llanquihue Tour.
 *
 * **Clase Hijo de "Empleado" y agrega atributos específicos
 * del rol de guía: idioma principal que habla y especialidad turística
 * (p.ej. gastronomía, naturaleza, cultura, etc.).**
 *
 * @author Nicolás Vargas
 * 
 * @see Empleado
 * @see Persona
 */
public class GuiaTuristico extends Empleado {

    // 1.0 Atributos privados propios del GuiaTuristico
    /** 1.1 Idioma principal que domina el guía */
    private String idioma;

    /** 1.2 Especialidad turística del guía */
    private String especialidad;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Llama al constructor de la superclase "Empleado" con super().
     *
     * @param nombre        Nombre completo
     * @param rut           RUT de la persona
     * @param telefono      Número de teléfono
     * @param correo        Correo electrónico
     * @param direccion     Objeto {@link Direccion} con la ubicación
     * @param cargo         Cargo o puesto de trabajo
     * @param sueldoMensual Sueldo mensual bruto
     * @param idioma        Idioma principal del guía
     * @param especialidad  Especialidad turística
     */
    public GuiaTuristico(String nombre, String rut, String telefono,
                         String correo, Direccion direccion,
                         String cargo, double sueldoMensual,
                         String idioma, String especialidad) {
        // 2.1.1 Llamar al constructor de la clase padre Empleado
        super(nombre, rut, telefono, correo, direccion, cargo, sueldoMensual);
        // 2.1.2 Asignar atributos propios de GuiaTuristico
        this.idioma = idioma;
        this.especialidad = especialidad;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Llama al constructor vacío del padre e inicializa atributos propios.
     */
    public GuiaTuristico() {
        // 2.2.1 Llamar al constructor vacío de la clase padre
        super();
        // 2.2.2 Valores por defecto
        this.idioma = "";
        this.especialidad = "";
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el idioma del guía turístico.
     *
     * @return Idioma principal
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * 3.2 Retorna la especialidad del guía turístico.
     *
     * @return Especialidad turística
     */
    public String getEspecialidad() {
        return especialidad;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el idioma del guía turístico.
     *
     * @param idioma Idioma principal
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * 4.2 Establece la especialidad del guía turístico.
     *
     * @param especialidad Especialidad turística
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del guía turístico.
     * Extiende el toString() del padre con datos propios.
     *
     * @return Cadena con todos los datos del guía formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar datos propios
        return "[GUÍA TURÍSTICO] "
             + super.toString()
             + " | Idioma: " + idioma
             + " | Especialidad: " + especialidad;
    }
}
