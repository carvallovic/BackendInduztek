# BackendInduztek (Spring Boot + MySQL)

API REST para los modelos Android `Usuario`, `Equipo` y `Medicion`.

## Ejecutar
1. Tener MySQL corriendo en `localhost:3306` (la BD `app_database` se crea sola).
2. Configurar las credenciales mediante variables de entorno:
   ```powershell
   $env:DB_USER = "root"
   $env:DB_PASSWORD = "admin"
   .\mvnw.cmd spring-boot:run
   ```
   En Linux/macOS:
   ```bash
   export DB_USER=root
   export DB_PASSWORD='su-contraseña'
   ./mvnw spring-boot:run
   ```
   Las variables también pueden enviarse como argumentos: `--spring.datasource.username=root --spring.datasource.password=su-contraseña`.

Desde el emulador Android, la URL base es `http://10.0.2.2:8080/`.

## Endpoints
| Método | Ruta | Descripción |
|---|---|---|
| GET/POST | `/api/usuarios` | Listar / crear usuarios |
| GET/PUT/DELETE | `/api/usuarios/{id}` | Ver / actualizar / eliminar |
| POST | `/api/usuarios/login` | Iniciar sesión con `{ "correo": "...", "contrasena": "..." }` |
| GET/POST | `/api/equipos` | Listar / crear equipos |
| GET/PUT/DELETE | `/api/equipos/{id}` | Ver / actualizar / eliminar |
| GET/POST | `/api/mediciones` | Listar / crear mediciones |
| GET/PUT/DELETE | `/api/mediciones/{id}` | Ver / actualizar / eliminar |
| GET | `/api/mediciones/equipo/{equipoId}` | Listar mediciones de un equipo |

Las respuestas de usuario incluyen `contrasena` para ajustarse al modelo Android solicitado. No se recomienda exponer contraseñas en una API; antes de producción, deben almacenarse con hash y excluirse de las respuestas.

Al iniciar, `data.sql` crea de forma idempotente los 6 usuarios, 3 equipos y 2 mediciones de prueba si sus IDs aún no existen. Las cuentas de prueba usan la contraseña `123456`.

## Estructura
`model` → `repository` → `service` → `controller` (+ `exception` con el manejador global de errores).
