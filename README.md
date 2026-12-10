# Examen - API REST de Empleados

API REST desarrollada con **Spring Boot 2.7.6** para la gestión de empleados (alta, consulta, actualización, eliminación y búsqueda por nombre).

## Requisitos previos

<table>
    <thead>
        <tr style="background-color: #343a40; color: white;">
            <th>Herramienta</th>
            <th>Versión</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>Java JDK</td>
            <td>11 o superior</td>
        </tr>
        <tr>
            <td>Maven</td>
            <td>3.6+</td>
        </tr>
        <tr>
            <td>MySQL</td>
            <td>5.7+ / 8.x</td>
        </tr>
        <tr>
            <td>Eclipse / Spring Tool Suite</td>
            <td>Opcional (IDE)</td>
        </tr>
    </tbody>
</table>

## Configuración de la base de datos

1. Instala y arranca MySQL en tu equipo (puerto por defecto `3306`).

2. Crea la base de datos:

   ```sql
   CREATE DATABASE practica;
   ```

3. Crea la tabla `empleados` (el proyecto no usa `ddl-auto`, la tabla debe existir):

   ```sql
   USE practica;

   CREATE TABLE empleados (
       id_empleado       INT AUTO_INCREMENT PRIMARY KEY,
       primer_nombre     VARCHAR(50)  NOT NULL,
       segundo_nombre    VARCHAR(50)  NULL,
       apellido_paterno  VARCHAR(50)  NOT NULL,
       apellido_materno  VARCHAR(50)  NULL,
       edad              INT          NOT NULL,
       sexo              VARCHAR(20)  NOT NULL,
       fecha_nacimiento  DATE         NOT NULL,
       puesto            VARCHAR(100) NOT NULL,
       fecha_alta        DATETIME     NULL,
       estado            TINYINT(1)   NOT NULL DEFAULT 1
   );
   ```

4. Ajusta las credenciales en `src/main/resources/application-dev.properties` si tu usuario/contraseña de MySQL son distintos:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/practica?useSSL=false&serverTimezone=America/Mexico_City&allowPublicKeyRetrieval=true
   spring.datasource.username=root
   spring.datasource.password=tu_password
   ```

   > El perfil activo es `dev` (definido en `application.properties`).

## Instalación y ejecución

### Desde la línea de comandos

```bash
# Windows
mvnw.cmd clean install
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw clean install
./mvnw spring-boot:run
```

### Desde Eclipse / STS

1. `File > Import > Existing Maven Projects` y selecciona la carpeta del proyecto.
2. Click derecho en el proyecto > `Run As > Spring Boot App`
   (o ejecuta la clase `com.practica.examen.ExamenApplication`).

La aplicación queda disponible en:

```
http://localhost:8095/examen/api
```

## Documentación Swagger

Con la aplicación en ejecución:

```
http://localhost:8095/examen/api/swagger-ui.html
```

## Endpoints principales

Base URL: `/examen/api/employees`

<table>
    <thead>
        <tr style="background-color: #343a40; color: white;">
            <th>Método</th>
            <th>Endpoint</th>
            <th>Descripción</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>GET</td>
            <td><code>/employees</code></td>
            <td>Lista todos los empleados</td>
        </tr>
        <tr>
            <td>GET</td>
            <td><code>/employees/{id}</code></td>
            <td>Obtiene un empleado por id</td>
        </tr>
        <tr>
            <td>GET</td>
            <td><code>/employees/search?name={nombre}</code></td>
            <td>Búsqueda parcial por nombre</td>
        </tr>
        <tr>
            <td>POST</td>
            <td><code>/employees</code></td>
            <td>Registra uno o varios empleados</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td><code>/employees/{id}</code></td>
            <td>Actualiza campos de un empleado</td>
        </tr>
        <tr>
            <td>DELETE</td>
            <td><code>/employees/{id}</code></td>
            <td>Elimina un empleado</td>
        </tr>
    </tbody>
</table>

### Ejemplo de body para POST `/employees`

```json
{
  "empleados": [
    {
      "primerNombre": "Juan",
      "segundoNombre": "Carlos",
      "apellidoPaterno": "Perez",
      "apellidoMaterno": "Lopez",
      "edad": 30,
      "sexo": "MASCULINO",
      "fechaNacimiento": "15-05-1995",
      "puesto": "Desarrollador"
    }
  ]
}
```

Notas:
- `sexo` admite los valores: `MASCULINO`, `FEMENINO`, `OTRO`.
- `fechaNacimiento` usa el formato `dd-MM-yyyy` y debe ser una fecha pasada.
- `edad` debe estar entre 18 y 100 años.
- Se pueden registrar hasta 50 empleados por petición.

## Ejecutar las pruebas

```bash
# Todas las pruebas unitarias
mvnw.cmd test

# Solo las pruebas unitarias (sin el test de contexto de Spring)
mvnw.cmd test -Dtest="EmployeeServiceTest,EmployeeControllerTest,EmpleadoRepositoryTest"
```

> `ExamenApplicationTests` (`@SpringBootTest`) levanta el contexto completo y requiere la base de datos disponible. Las pruebas unitarias usan Mockito y `MockMvc` standalone, por lo que no necesitan MySQL.

## Estructura del proyecto

```
src/main/java/com/practica/examen/
├── ExamenApplication.java
├── domain/
│   ├── dto/          # DTOs de request/response y ApiResponse/ApiError
│   ├── repository/   # Interfaz EmployeeRepository
│   └── service/      # Lógica de negocio (EmployeeService)
├── persistence/
│   ├── crud/         # EmpleadoCrudRepository (Spring Data)
│   ├── entity/       # Entidad JPA Empleado
│   ├── mapper/       # EmployeeMapper (MapStruct)
│   └── EmpleadoRepository.java
└── web/
    ├── config/       # Swagger, manejador global de excepciones
    ├── controller/   # EmployeeController
    └── enums/        # EnumSexo, Enumemployee (mensajes)
```

## Tecnologías

- Spring Boot 2.7.6 (Web, Data JPA, Validation)
- MySQL Connector/J
- MapStruct 1.5.5 + Lombok 1.18.30
- Springfox Swagger 2.9.2
- Log4j 1.2.17 (log en `log/examen.log`)
- JUnit 5 + Mockito + MockMvc (tests)

## Autor

Desarrollado por:`Concepción Vazquez Ballona`
