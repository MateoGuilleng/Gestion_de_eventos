# Event Management System

## Descripción General

El **Event Management System** es una aplicación Java que simula la gestión y procesamiento de eventos encolados. Permite al usuario agregar eventos únicos (nombre y tiempo de procesamiento), ver los eventos pendientes, procesar el siguiente evento en la cola y consultar los eventos ya procesados. El sistema asegura que no existan eventos duplicados y mantiene el orden de llegada para el procesamiento.

---

## ¿Cómo funciona el sistema?

### 1. Estructura de Datos

- **Event**: Cada evento tiene un nombre y un tiempo de procesamiento (en milisegundos). Dos eventos se consideran iguales si tienen el mismo nombre.
- **EventQueue**: 
  - Usa un `Set` para almacenar todos los eventos y evitar duplicados.
  - Usa una `Queue` para mantener el orden de los eventos pendientes.
  - Usa otro `Set` para registrar los eventos ya procesados.

### 2. Menú de Usuario

Al ejecutar el programa, se muestra un menú con las siguientes opciones:

1. **Ver eventos encolados**  
   Muestra todos los eventos pendientes de ser procesados, en el orden en que fueron agregados. El formato es:  
   `[{evento 1, 200ms}, {evento 2, 100ms}, ...]`

2. **Agregar nuevo evento**  
   Solicita al usuario el nombre del evento y el tiempo de procesamiento en milisegundos.  
   Si el evento ya existe (mismo nombre), no se agrega y se muestra un mensaje de advertencia.

3. **Ver eventos procesados**  
   Muestra la lista de eventos que ya han sido procesados, en el orden en que fueron procesados.

4. **Procesar siguiente evento**  
   Toma el primer evento en la cola, lo marca como procesado y lo mueve a la lista de procesados.  
   Muestra el evento procesado y su tiempo de procesamiento.

5. **Salir**  
   Termina la ejecución del programa.

---

## Ejemplo de Ejecución

```
Event Management System
1. View Queued Events
2. Add New Event
3. View Processed Events
4. Process Next Event
5. Exit
Enter your choice: 2
Enter event name: actualizar
Enter processing time (ms): 200
Event added: {actualizar, 200ms}

Event Management System
1. View Queued Events
...
Enter your choice: 1
Queued Events: [{actualizar, 200ms}]
```

---

## Detalles Técnicos

- **Unicidad**: No se permiten eventos duplicados (mismo nombre).
- **Orden**: Los eventos se procesan en el orden en que fueron agregados (FIFO).
- **Procesamiento**: Al procesar un evento, este se elimina de la cola y se agrega a la lista de procesados.
- **Visualización**: Los eventos se muestran en el formato `{nombre, tiempoms}` para mayor claridad.

---


## Descripcion de archivos

- **src/Main.java**: El punto de entrada de la aplicación. Contiene el método principal que simula el sistema de gestión de eventos y proporciona un menú de usuario para la interacción.

- **src/EventQueue.java**: Define la clase `EventQueue`, que implementa la estructura de datos para gestionar eventos mediante un conjunto para garantizar su unicidad. Incluye métodos para añadir, eliminar y procesar eventos.

- **src/Event.java**: Define la clase `Event`, que representa un evento individual. Cada evento tiene un nombre y un tiempo de procesamiento en milisegundos. Esta clase implementa los métodos `equals` y `hashCode` para asegurar que no existan eventos duplicados (basados en el nombre), y un método `toString` para mostrar el evento en el formato `{nombre, tiempoms}`.