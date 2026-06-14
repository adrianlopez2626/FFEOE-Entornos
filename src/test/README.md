# Documentación de las Pruebas (Testing)

Este directorio contiene todas las pruebas automatizadas del proyecto **FFEOE BaseDatos**. Las pruebas garantizan que la lógica de la aplicación se ejecuta de manera correcta y que la integración entre los distintos módulos (y la base de datos) transcurre sin problemas.

## Tipos de Pruebas

En este proyecto utilizamos **JUnit 5** y **Mockito** para realizar distintos tipos de pruebas:

### 1. Pruebas Unitarias (`src/test/.../Service`)
Las pruebas unitarias validan el comportamiento de una clase en aislamiento, sin depender de repositorios, bases de datos o servicios externos. 
- **Ejemplo**: `EmpleadoServiceTest.java`. 
- **Frameworks usados**: JUnit 5, y Mockito (`@Mock`, `@InjectMocks`, `when()`, `verify()`).
- **Propósito**: Asegurarse de que toda la lógica de negocio funcione tal y como se espera, simulando la capa de persistencia. En este caso se prueba el guardado de empleados, eliminación y listado.

### 2. Pruebas de Integración (`src/test/.../Integration`)
Las pruebas de integración evalúan el funcionamiento conjunto del framework, los repositorios y la base de datos subyacente. 
- **Ejemplo**: `CambioTonerIntegrationTest.java`.
- **Anotaciones usadas**: `@SpringBootTest` y `@Autowired`.
- **Propósito**: Comprobar el correcto guardado de datos relacionales, guardando entidades relacionadas (Empleado, Impresora, Toner) y vinculándolas a la entidad principal (`CambioToner`) sin interrupciones o errores en las claves foráneas dentro de la base de datos real o simulada (H2).
- **Importante**: Este test crea los datos, realiza los `assert()` y, opcionalmente, los elimina al terminar su bloque para evitar ensuciar la base de datos.

### 3. Context Load (`FfeoeBaseDatosApplicationTests.java`)
Es la prueba por defecto generada al inicializar un proyecto Spring Boot. Confirma que el contexto de Spring (Dependency Injection, autoconfiguración o conexión a la base de datos) levanta y se inicia correctamente sin errores en la inicialización.

---

## Cómo Ejecutar las Pruebas

Tanto si usas un entorno de desarrollo integrado (IDE) como la terminal (línea de comandos), puedes ejecutar estos tests de forma sencilla.

### Usando la Terminal (Maven)

Como se trata de un proyecto con **Maven** (Spring Boot), abre la terminal en el directorio principal del proyecto (`/home/adrian/Escritorio/FFEOE-BaseDatos`) y ejecuta:

- **Para ejecutar todos los tests** (unitarios y de integración):
  ```bash
  ./mvnw test
  ```
- **Para ejecutar una clase en específico** (ej. los de EmpleadoService):
  ```bash
  ./mvnw test -Dtest=EmpleadoServiceTest
  ```
- **Si usas tu propio `mvn` instalado localmente**:
  ```bash
  mvn test
  ```

### Usando IntelliJ IDEA
1. En el panel izquierdo de proyecto (`Project`), navega dentro de la carpeta `src/test/java/`.
2. Para ejecutar **todos** los tests dentro del proyecto, haz clic derecho sobre la carpeta raíz roja (`java` o el paquete raíz) y selecciona **Run 'All Tests'**.
3. Para ejecutar un **archivo específico**, ábrelo (ej. `CambioTonerIntegrationTest.java`) y pulsa sobre las flechas verdes que aparecen a la izquierda en los márgenes frente a la declaración de la clase o cada método de prueba.

## Cobertura de Código e Importancia
Las pruebas actuales son un pilar importante para la refactorización segura y para añadir nuevas funciones sobre entidades complejas como `CambioToner`, `Toner`, `Impresora` y `Empleado`. Conforme la aplicación vaya creciendo, resulta imperativo añadir nuevos casos en estos directorios para mantener el software robusto y libre de fallos (bugs).
