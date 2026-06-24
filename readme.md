# PowerZone Backend API

Este repositorio contiene la API principal del sistema PowerZone, desarrollada con Java y Spring Boot. A continuación se detallan las instrucciones para su construcción, ejecución, configuración de base de datos, seguridad y la documentación de la estructura del proyecto.

## Construcción y Ejecución

El proyecto utiliza Maven Wrapper para gestionar la compilación y las dependencias.

*   **Construir el proyecto:** `./mvnw.cmd clean compile` (Java 21, Spring Boot 4.0.7)
*   **Ejecutar pruebas:** `./mvnw.cmd test` (ejecuta una prueba única de carga de contexto en `PowerzoneApplicationTests`)
*   **Iniciar el servidor:** `./mvnw.cmd spring-boot:run` (el servidor se iniciará en el puerto `8080`)
*   **Gestión de dependencias:** El proyecto **no utiliza archivo de bloqueo** (*lockfile*); las dependencias de Maven se resuelven directamente desde el archivo `pom.xml` en cada construcción.

## 🗄️ Configuración de la Base de Datos

*   **Instancia:** MySQL en `localhost:3306/powerzone_db` (Usuario: `root`, sin contraseña).
*   **Gestión del esquema:** El esquema de la base de datos se administra automáticamente mediante `spring.jpa.hibernate.ddl-auto=update`.
*   **Requisito previo:** Es necesario tener una instancia de MySQL en ejecución con una base de datos vacía llamada `powerzone_db`. También se puede omitir la creación manual, ya que el parámetro `createDatabaseIfNotExist=true` está activo en la configuración.
*   **Sesión de Persistencia:** Está configurado `spring.jpa.open-in-view=false`. Esto significa que la carga diferida (*lazy-loading*) fuera de un contexto `@Transactional` lanzará una excepción. Asegúrate de envolver los métodos de servicio en anotaciones `@Transactional` o realizar cargas tempranas (*fetch eagerly*).

##  Seguridad y Autenticación

El sistema implementa seguridad robusta basada en roles y tokens de acceso.

*   **JWT (JSON Web Tokens):** La autenticación JWT está activa. 
*   **Endpoints públicos:** `/api/auth/**`, `/swagger-ui/**`, `/swagger-ui.html` y `/api-docs/**`. Cualquier otra ruta requiere el encabezado `Authorization: Bearer <token>`.
*   **Cifrado:** Las contraseñas se almacenan cifradas con BCrypt a través del bean `PasswordEncoder`.
*   **Control de acceso:** Se utiliza `@PreAuthorize` a nivel de controladores para restringir las acciones por rol:
    *   `ADMIN`: Acceso total al sistema.
    *   `ENTRENADOR`: Gestión de rutinas, ejercicios y usuarios.
    *   `USUARIO`: Acceso exclusivo a sus propias rutinas y progreso.
*   **Documentación de la API:** La interfaz de Swagger está disponible en `/swagger-ui.html` y la documentación base en `/api-docs`. Swagger incluye soporte directo para ingresar el *bearer token* de prueba.
*   **Usuarios de prueba:** Creados automáticamente mediante `DataInitializer`:
    *   **Admin:** `admin@powerzone.com` / `admin123`
    *   **Entrenador:** `entrenador@powerzone.com` / `entrenador123`
    *   **Usuario:** `usuario@powerzone.com` / `usuario123`

## Estructura del Proyecto

*   **Punto de entrada principal:** `com.powerzone.PowerzoneApplication`
*   **Modelos de datos:** Ubicados en `com.powerzone.model` (se utiliza el directorio directo `model/`, evitando la subcarpeta `model/entity/`).
*   **Herencia de entidades:** Los modelos extienden de `@MappedSuperclass` (`BaseEntity`), heredando automáticamente los campos `id`, `createdAt` y `updatedAt`.
*   **Roles del sistema:** El enum `Role { ADMIN, ENTRENADOR, USUARIO }` se encuentra definido en `model/Role.java`.
*   **Estilo de código:** **No se utiliza Lombok**. Todos los métodos getters, setters y constructores se encuentran escritos de manera explícita en el código fuente.

## Endpoints de la API

| Método | Ruta (Path) | Roles Autorizados |
| :--- | :--- | :--- |
| **POST** | `/api/auth/login` | Público |
| **GET / POST / PUT / DELETE** | `/api/users` | `ADMIN` |
| **GET** | `/api/routines` | `ADMIN`, `ENTRENADOR` |
| **GET** | `/api/routines/my` | `USUARIO` |
| **POST / PUT / DELETE** | `/api/routines` | `ADMIN`, `ENTRENADOR` |
| **GET / POST / PUT** | `/api/exercises` | `ADMIN`, `ENTRENADOR` |
| **DELETE** | `/api/exercises/*` | `ADMIN` |
| **GET / POST / PUT / DELETE** | `/api/progress` | `USUARIO` (propio), `ADMIN`/`ENTRENADOR` (por usuario) |
| **GET / POST / DELETE** | `/api/assignments` | `ADMIN` |
| **GET** | `/api/assignments/trainer/*` | `ADMIN`, `ENTRENADOR` |
| **GET** | `/api/assignments/user/*` | `ADMIN`, `ENTRENADOR`, `USUARIO` |

