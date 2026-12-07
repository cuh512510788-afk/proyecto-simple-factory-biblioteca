# Documentación del Flujo de Trabajo Asistido (Agéntico)

## 1. Objetivo
Diseñar, implementar, documentar y validar el caso de uso **Crear Política de Préstamo Bibliotecario según el Tipo de Lector** aplicando el patrón **Simple Factory** en Java, centralizando la creación de variantes bajo una interfaz común (`PoliticaPrestamo`), manejando explícitamente opciones inválidas (`TipoPoliticaInvalidoException`) y generando la documentación, diagramas UML en SVG e infografía del patrón.

## 2. Entradas
* **Especificación funcional:** Fábrica centralizada (`FabricaPoliticasPrestamo`) que recibe una opción de perfil de lector (`ESTUDIANTE`, `DOCENTE`, `INVESTIGADOR`, `VISITANTE`) y devuelve la interfaz común `PoliticaPrestamo`.
* **Criterios de aceptación:**
  * Centralizar la creación de los tipos admitidos y devolver una interfaz común para que el cliente no instancie clases concretas.
  * Demostrar en ejecución cada tipo admitido y el comportamiento explícito ante una opción inválida.
  * Explicar en el `README.md` cuándo conviene esta fábrica y cómo se diferencia de **Factory Method**.
* **Entregables obligatorios:** Código Java organizado en carpetas en español, `README.md`, `docs/flujo_agentico.md`, diagramas UML en `.svg` dentro de `docs/uml/` y `docs/infografia_patron.pdf`.

## 3. Pasos del Flujo de Trabajo
1. **Definición de la interfaz común y productos concretos:** Creación de `PoliticaPrestamo` y sus cuatro implementaciones (`PoliticaPrestamoEstudiante`, `PoliticaPrestamoDocente`, `PoliticaPrestamoInvestigador`, `PoliticaPrestamoVisitante`) en `dominio/`.
2. **Implementación de la Simple Factory y excepción controlada:** Codificación de `FabricaPoliticasPrestamo` y `TipoPoliticaInvalidoException` en `fabrica/`.
3. **Implementación del cliente y demostración en `Main.java`:** Desarrollo de `ServicioPrestamosBiblioteca` (sin referencias a clases concretas) y pruebas de los 4 tipos admitidos más 3 casos inválidos en `Main.java`.
4. **Generación de diagramas UML en SVG:** Creación de `diagrama_clases.svg` y `diagrama_secuencia.svg` con los roles del patrón y el flujo de selección y rechazo de opciones inválidas.
5. **Redacción de documentación e infografía:** Comparativa entre Simple Factory y Factory Method en `README.md`, registro del flujo en `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA / Agente de Codificación (LLM):** Utilizado para estructurar los paquetes Java, implementar la fábrica centralizada, generar los diagramas UML en SVG y redactar la documentación técnica.
* **Compilador y Entorno Java (JDK):** `javac` y `java` para compilar los paquetes y verificar la ejecución.
* **Generador de Documentos PDF (ReportLab / Python):** Creación de la infografía `docs/infografia_patron.pdf`.
* **Control de Versiones (Git) y Navegador Web:** Gestión del repositorio e inspección visual de los diagramas `.svg`.

## 5. Archivos Generados
* `src/mx/com/cuh/biblioteca/dominio/PoliticaPrestamo.java`
* `src/mx/com/cuh/biblioteca/dominio/PoliticaPrestamoEstudiante.java`
* `src/mx/com/cuh/biblioteca/dominio/PoliticaPrestamoDocente.java`
* `src/mx/com/cuh/biblioteca/dominio/PoliticaPrestamoInvestigador.java`
* `src/mx/com/cuh/biblioteca/dominio/PoliticaPrestamoVisitante.java`
* `src/mx/com/cuh/biblioteca/fabrica/FabricaPoliticasPrestamo.java`
* `src/mx/com/cuh/biblioteca/fabrica/TipoPoliticaInvalidoException.java`
* `src/mx/com/cuh/biblioteca/servicio/ServicioPrestamosBiblioteca.java`
* `src/mx/com/cuh/biblioteca/Main.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana del Flujo Asistido
* **Verificación de desacoplamiento del cliente:** Se comprobó que `ServicioPrestamosBiblioteca` y `Main` nunca importan ni llaman `new` sobre las clases concretas de `dominio/`.
* **Validación de tipos admitidos y opciones inválidas:** Se comprobó en ejecución la creación de las 4 políticas válidas (incluyendo normalización de mayúsculas/espacios) y el lanzamiento controlado de `TipoPoliticaInvalidoException` ante `"ALUMNO_OYENTE"`, `""` y `null`.
* **Inspección visual de UML e Infografía:** Se revisó la claridad tipográfica y estructural de `diagrama_clases.svg`, `diagrama_secuencia.svg` y `docs/infografia_patron.pdf`.
