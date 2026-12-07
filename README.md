# Sistema de Gestión de Biblioteca — Caso de Uso con Patrón Simple Factory (Fábrica Simple)

## 1. Problema y Caso de Uso
En el **Sistema de Gestión de Biblioteca**, el módulo de **Circulación y Atención en Mostrador** (`ServicioPrestamosBiblioteca`) necesita calcular las condiciones de préstamo (días permitidos de préstamo, límite de renovaciones y tarifa diaria de recargo por retraso) según el tipo de perfil del usuario que solicita el material:
1. **Estudiante (`ESTUDIANTE`):** Préstamo estándar por 7 días, hasta 2 renovaciones y recargo de $5.00 MXN por día de atraso.
2. **Docente (`DOCENTE`):** Préstamo extendido por 15 días, hasta 3 renovaciones y recargo de $3.00 MXN por día de atraso.
3. **Investigador (`INVESTIGADOR`):** Préstamo de largo plazo por 30 días, hasta 4 renovaciones y recargo de $2.00 MXN por día de atraso.
4. **Visitante Externo (`VISITANTE`):** Préstamo corto en sala o domicilio controlado por 3 días, 0 renovaciones y recargo de $10.00 MXN por día de atraso.

Si la lógica de decisión (`if / switch` con `new PrestamoEstudiante()`, `new PrestamoDocente()`, etc.) estuviera dispersa en cada formulario, controlador o ventana del sistema, agregar o modificar un tipo de préstamo obligaría a editar múltiples clases cliente y acoplaría los consumidores a todas las implementaciones concretas.

El caso de uso **Crear Política de Préstamo Bibliotecario según el Tipo de Lector** aplica el patrón **Simple Factory** para centralizar la instanciación en `FabricaPoliticasPrestamo`, devolviendo la interfaz común `PoliticaPrestamo` y manejando explícitamente cualquier opción inválida mediante `TipoPoliticaInvalidoException`.

---

## 2. Patrón Aplicado: Simple Factory (Fábrica Simple)
Se implementó el patrón **Simple Factory** con los siguientes roles:
* **Producto / Interfaz Común (`PoliticaPrestamo`):** Define el contrato uniforme que consumen los clientes (`getTipoLector()`, `getDiasPrestamo()`, `getMaxRenovaciones()`, `calcularRecargoPorRetraso(int diasRetraso)` y `resumirCondiciones()`).
* **Productos Concretos (`PoliticaPrestamoEstudiante`, `PoliticaPrestamoDocente`, `PoliticaPrestamoInvestigador`, `PoliticaPrestamoVisitante`):** Implementan la interfaz `PoliticaPrestamo` con las reglas particulares de cada perfil bibliotecario.
* **Fábrica Simple (`FabricaPoliticasPrestamo`):** Centraliza en un único método estático (`crearPolitica(String opcionTipoLector)`) la selección e instanciación de la clase concreta correspondiente, devolviendo siempre la interfaz `PoliticaPrestamo`. Si recibe una opción nula, vacía o no reconocida, lanza explícitamente `TipoPoliticaInvalidoException`.
* **Excepción de Opción Inválida (`TipoPoliticaInvalidoException`):** Informa de manera controlada qué opción fue rechazada y cuáles son los tipos válidos admitidos por la fábrica.
* **Cliente (`ServicioPrestamosBiblioteca` y `Main`):** Trabajan exclusivamente con `FabricaPoliticasPrestamo` y la interfaz `PoliticaPrestamo`, sin importar ni instanciar jamás las clases concretas con `new`.

---

## 3. ¿Cuándo conviene Simple Factory y en qué se diferencia de Factory Method?

### ¿Cuándo conviene usar Simple Factory?
* **Conjunto acotado y conocido de variantes:** Cuando los tipos de objetos a crear pertenecen a un dominio cerrado o moderado (como los perfiles de lector de una biblioteca) y se seleccionan a partir de un parámetro, código o menú.
* **Desacoplar clientes de constructores concretos:** Cuando varios módulos necesitan obtener implementaciones de una misma interfaz sin duplicar bloques `switch / if-else` ni conocer las clases concretas.
* **Lógica de creación centralizada pero directa:** Cuando instanciar cada variante no requiere familias completas de productos ni jerarquías paralelas de creadores.

### Diferencias clave entre Simple Factory y Factory Method

| Criterio | Simple Factory (Fábrica Simple) | Factory Method (Método de Fábrica — GoF) |
| :--- | :--- | :--- |
| **Mecanismo de creación** | Una **única clase fábrica** centraliza un método (usualmente `static`) con condicionales (`switch` / `Map`) que decide qué producto instanciar. | Define un **método abstracto/virtual de creación** en una superclase o interfaz creadora y delega la instanciación a **subclases concretas**. |
| **Extensibilidad (Principio Abierto/Cerrado - OCP)** | Agregar un nuevo tipo obliga a **modificar el código interno** de la fábrica existente (`FabricaPoliticasPrestamo`). | Agregar un nuevo tipo se logra **creando una nueva subclase creadora** sin modificar las clases existentes. |
| **Complejidad estructural** | Muy baja: una fábrica, una interfaz producto y sus implementaciones concretas. | Mayor: requiere una jerarquía de clases creadoras paralela a la jerarquía de productos. |
| **Uso ideal** | Cuando la lógica de selección debe vivir en un solo punto de entrada y los tipos cambian con poca frecuencia. | Cuando un framework o sistema necesita que subclases o módulos externos decidan qué clase instanciar. |

---

## 4. Estructura de Carpetas
```text
proyecto-simple-factory-biblioteca/
├── README.md
├── .gitignore
├── src/
│   └── mx/com/cuh/biblioteca/
│       ├── Main.java
│       ├── dominio/
│       │   ├── PoliticaPrestamo.java
│       │   ├── PoliticaPrestamoEstudiante.java
│       │   ├── PoliticaPrestamoDocente.java
│       │   ├── PoliticaPrestamoInvestigador.java
│       │   └── PoliticaPrestamoVisitante.java
│       ├── fabrica/
│       │   ├── FabricaPoliticasPrestamo.java
│       │   └── TipoPoliticaInvalidoException.java
│       └── servicio/
│           └── ServicioPrestamosBiblioteca.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.pdf
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## 5. Requisitos
* **Java Development Kit (JDK):** Versión 17 o superior.
* Terminal o consola de comandos (Windows PowerShell, CMD, Linux o macOS).

## 6. Instrucciones para Compilar y Ejecutar
Desde la carpeta raíz del repositorio (`proyecto-simple-factory-biblioteca/`):

1. **Compilar el proyecto:**
   ```bash
   javac -encoding UTF-8 -d out src/mx/com/cuh/biblioteca/dominio/*.java src/mx/com/cuh/biblioteca/fabrica/*.java src/mx/com/cuh/biblioteca/servicio/*.java src/mx/com/cuh/biblioteca/Main.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java -cp out mx.com.cuh.biblioteca.Main
   ```
