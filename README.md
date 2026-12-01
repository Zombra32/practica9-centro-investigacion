# Práctica 9 — Centro de Investigación

Proyecto educativo en Java (NetBeans, Java 17) que gestiona proyectos de un centro de
investigación en PostgreSQL. Implementa un CRUD sencillo desde un menú de consola.

> Este es un proyecto de práctica, no un sistema listo para producción.

## Estructura

- `src/modelo/Proyecto.java`: entidad con los datos de un proyecto.
- `src/controlador/Conexion.java`: crea la conexión JDBC a PostgreSQL.
- `src/controlador/ProyectoController.java`: operaciones `insertar`, `listar`, `actualizar` y `eliminar`.
- `src/vista/MenuProyectos.java`: menú de consola; es el punto de entrada real del programa.

La clase `Practica9CentroInvestigacion` es la principal que creó NetBeans por defecto
y está vacía. Para ejecutar el menú, configura `vista.MenuProyectos` como *Main Class*
en las propiedades del proyecto (categoría **Run**).

## Requisitos

- JDK 17 o superior (paquete de **desarrollo**, que incluye `javac`).
- PostgreSQL con una base de datos y la tabla `proyecto`.
- Driver JDBC de PostgreSQL. En Fedora:

  ```bash
  sudo dnf install postgresql-jdbc
  ```

  El proyecto referencia `/usr/share/java/postgresql.jar`, que es la ruta que crea ese paquete.

## Configuración de la base de datos

Las credenciales **no** están en el código. `Conexion.java` lee estas variables de entorno:

| Variable | Descripción | Valor por defecto |
| --- | --- | --- |
| `DB_URL` | URL JDBC de PostgreSQL | `jdbc:postgresql://localhost:5432/practica8` |
| `DB_USER` | Usuario de PostgreSQL | `postgres` |
| `DB_PASSWORD` | Contraseña del usuario (obligatoria) | ninguno |

Ejemplo:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/practica8"
export DB_USER="postgres"
read -rsp 'Contraseña de PostgreSQL: ' DB_PASSWORD && export DB_PASSWORD && echo
```

`read -s` evita que la contraseña quede visible en la pantalla ni en el historial del shell.
No guardes contraseñas reales dentro del repositorio.

El siguiente esquema está **inferido de las consultas del código**, no proviene de un script
oficial de la práctica. Ajusta los tipos y las relaciones a la base que uses:

```sql
CREATE TABLE proyecto (
    id_proyecto    SERIAL PRIMARY KEY,
    nombre_proyecto VARCHAR(100) NOT NULL,
    estado          VARCHAR(50),
    id_director     INTEGER
);
```

## Ejecución desde terminal

```bash
javac -cp /usr/share/java/postgresql.jar -d build/classes $(find src -name '*.java')
java -cp build/classes:/usr/share/java/postgresql.jar vista.MenuProyectos
```

También puedes abrir el proyecto en NetBeans, establecer `vista.MenuProyectos` como
clase principal y usar el botón **Run**.

Los directorios `build/` y `dist/` son generados por NetBeans y no se versionan.
