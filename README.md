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
```

### Composición
La clase Persona contiene un objeto de tipo Direccion, representando que una persona tiene una dirección asociada.
```java
private Direccion direccion;
```

---

## Validaciones implementadas
Para asegurar la integridad de los datos se incorporó una clase utilitaria llamada Validador, la cual permite verificar:
- Formato de RUT.  
- Nombre no vacío.  
- Teléfono válido.  
- Sueldo mayor a cero.  
- Número de dirección válido.  

---

## Manejo de excepciones
El sistema utiliza una excepción personalizada llamada DatoInvalidoException, la cual se lanza cuando algún dato no cumple las validaciones establecidas.
Esto permite entregar mensajes de error más claros y específicos para cada situación.

---

## Colecciones y carga de archivos
Los empleados de la agencia se almacenan en una colección dinámica (ArrayList). Los datos se cargan automáticamente desde un archivo empleados.csv, ubicado en la raíz del proyecto, y luego se muestran por consola.

---

## Búsquedas
El sistema permite realizar búsquedas simples sobre la colección de empleados:
- Búsqueda por RUT.  
- Búsqueda por nombre.  

---

## Instrucciones de ejecución
Para ejecutar el proyecto siga estos pasos:

1. Clonar este repositorio:
   ```
   git clone https://github.com/AlopezLDUOC/LlanquihueTourv2
   ```
2. Abrir el proyecto en NetBeans (proyecto Maven).
3. Verificar que el archivo `empleados.csv` se encuentre en la raíz del proyecto, al mismo nivel que `pom.xml`.
4. Ejecutar la clase principal `com.LlanquihueTourM.app.Main`.
5. Usar el menú que aparece por consola para listar, buscar por RUT o buscar por nombre.

---

## Ejecución
La clase Main carga los empleados desde el archivo empleados.csv y presenta un menú por consola con las siguientes opciones:
1. Listar todos los empleados.  
2. Buscar empleado por RUT.  
3. Buscar empleado por nombre.  
0. Salir.  

Toda la información se muestra utilizando el método toString() de cada clase.

---

## Autor
Alessandro Lopez
