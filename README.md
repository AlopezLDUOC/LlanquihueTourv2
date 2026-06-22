# Llanquihue Tour

## Descripción del proyecto

Este proyecto corresponde al desarrollo de un sistema orientado a objetos para la agencia de turismo Llanquihue Tour.

El objetivo es representar de forma estructurada a las personas vinculadas a la organización mediante clases relacionadas entre sí, aplicando conceptos fundamentales de Programación Orientada a Objetos como encapsulamiento, herencia, composición, validación de datos, manejo de excepciones, uso de colecciones y lectura de archivos.

El sistema permite gestionar información de empleados, realizar búsquedas y cargar datos desde archivos CSV.

---

## Estructura del sistema

El proyecto se encuentra organizado en los siguientes paquetes:

### app
Contiene la clase Main, encargada de ejecutar el sistema, cargar los datos desde archivo y mostrar el menú principal.

### model
Contiene las clases que representan las entidades del dominio:

- Persona  
- Empleado  
- Direccion  

### service
Contiene la clase PersonaService, encargada de la lógica del sistema:

- Carga de empleados desde archivo CSV  
- Almacenamiento en colección dinámica (ArrayList)  
- Búsqueda por RUT  
- Búsqueda por nombre  
- Listado de empleados  

### util
Contiene clases de apoyo del sistema:

- Validador  
- DatoInvalidoException  

---

## Relaciones entre clases

### Herencia

La clase Empleado hereda de Persona.

```java
public class Empleado extends Persona
