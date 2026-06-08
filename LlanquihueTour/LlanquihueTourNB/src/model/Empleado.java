package model;

/**
 * Clase que representa a un empleado de la agencia Llanquihue Tour.
 *
 * **Clase Hijo de "Persona}" y agrega atributos
 * específicos del rol laboral: cargo dentro de la empresa y
 * sueldo mensual bruto.**
 *
 * @author Nicolás Vargas
 * 
 * @see Persona
 */
public class Empleado extends Persona {

    // 1.0 Atributos privados propios del Empleado
    /** 1.1 Cargo o puesto de trabajo en la agencia */
    private String cargo;

    /** 1.2 Sueldo mensual bruto en pesos chilenos */
    private double sueldoMensual;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Llama al constructor de la superclase  "Persona" con super().
     *
     * @param nombre        Nombre completo
     * @param rut           RUT de la persona
     * @param telefono      Número de teléfono
     * @param correo        Correo electrónico
     * @param direccion     Objeto "Direccion" con la ubicación
     * @param cargo         Cargo o puesto de trabajo
     * @param sueldoMensual Sueldo mensual bruto
     */
    public Empleado(String nombre, String rut, String telefono,
                    String correo, Direccion direccion,
                    String cargo, double sueldoMensual) {
        // 2.1.1 Llamar al constructor de la clase padre Persona
        super(nombre, rut, telefono, correo, direccion);
        // 2.1.2 Asignar atributos propios de Empleado
        this.cargo = cargo;
        this.sueldoMensual = sueldoMensual;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Llama al constructor vacío del padre e inicializa atributos propios.
     */
    public Empleado() {
        // 2.2.1 Llamar al constructor vacío de la clase padre
        super();
        // 2.2.2 Valores por defecto
        this.cargo = "";
        this.sueldoMensual = 0.0;
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el cargo del empleado.
     *
     * @return Cargo o puesto de trabajo
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * 3.2 Retorna el sueldo mensual del empleado.
     *
     * @return Sueldo mensual bruto
     */
    public double getSueldoMensual() {
        return sueldoMensual;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el cargo del empleado.
     *
     * @param cargo Cargo o puesto de trabajo
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * 4.2 Establece el sueldo mensual del empleado.
     *
     * @param sueldoMensual Sueldo mensual bruto
     */
    public void setSueldoMensual(double sueldoMensual) {
        this.sueldoMensual = sueldoMensual;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del empleado.
     * Extiende el toString() de la clase padre con datos propios.
     *
     * @return Cadena con todos los datos del empleado formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar datos propios
        return "[EMPLEADO] "
             + super.toString()
             + " | Cargo: " + cargo
             + " | Sueldo: $" + sueldoMensual;
    }
}
