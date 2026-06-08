# LlanquihueTour

## Descripción

Sistema de gestión orientado a objetos para la agencia de turismo **Llanquihue Tour**, ubicada en la Región de Los Lagos. Representa las personas vinculadas a la organización (clientes, empleados y guías turísticos), aplicando principios de encapsulamiento, herencia y composición de clases en Java.

---

## Estructura de paquetes y clases

```
LlanquihueTour/
└── src/
    ├── model/
    │   ├── Direccion.java       → Clase de composición (dirección física)
    │   ├── Persona.java         → Clase base general
    │   ├── Cliente.java         → Hereda de Persona
    │   ├── Empleado.java        → Hereda de Persona
    │   └── GuiaTuristico.java   → Hereda de Empleado
    └── app/
        └── Main.java            → Clase principal (punto de entrada)
```

### Relaciones entre clases

- `Persona` **usa composición** con `Direccion` (una persona tiene una dirección)
- `Cliente` **hereda** de `Persona`
- `Empleado` **hereda** de `Persona`
- `GuiaTuristico` **hereda** de `Empleado`

---

## Instrucciones para compilar y ejecutar

### En NetBeans

1. Abre NetBeans IDE.
2. Ve a **File → Open Project** y selecciona la carpeta `LlanquihueTour`.
3. Haz clic derecho sobre el proyecto → **Build** (o `F11`).
4. Haz clic derecho sobre el proyecto → **Run** (o `F6`).
5. La salida se mostrará en la consola de NetBeans.

### Desde línea de comandos

```bash
# Compilar (desde la carpeta raíz del proyecto)
javac -d out src/model/Direccion.java src/model/Persona.java src/model/Cliente.java src/model/Empleado.java src/model/GuiaTuristico.java src/app/Main.java

# Ejecutar
java -cp out app.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas  
- **Asignatura:** Desarrollo Orientado a Objetos I  
- **Institución:** DuocUC Online  
- **Semana:** 3 – Experiencia 1
