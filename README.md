# Agenda de teléfonos (archivo .dat) - Java

Programa en Java para gestionar una agenda persistente con serialización a fichero `.dat`.

Archivos añadidos:

- `Agenda.java`: implementación en Java con menú interactivo y un modo de prueba no interactivo (`--test`).

Uso interactivo:

```bash
javac Agenda.java
java Agenda
```

Uso de prueba no interactiva (añade, muestra y elimina ejemplos):

```bash
javac Agenda.java
java Agenda --test
```

Por defecto el fichero de datos es `agenda.dat` en el directorio actual. Puedes indicar otro fichero al ejecutar:

```bash
java Agenda mi_agenda.dat
```
