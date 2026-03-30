# JWT Authentication API - Spring Boot

## Descripción

API REST que implementa autenticación mediante JWT para proteger recursos. Utiliza Spring Security, base de datos MySQL y buenas prácticas de seguridad.

## Tecnologías

* Java 17+
* Spring Boot
* Spring Security
* JWT (jjwt)
* MySQL
* JPA / Hibernate

## Configuración

### Base de datos

```sql
CREATE DATABASE autentjwt;
```

### Variables de entorno

Crear un archivo `.env` en la raíz del proyecto:

```env
JWT_SECRET=super_secret_key_12345678901234567890
```

Configurar la variable en el sistema:

Windows:

```bash
setx JWT_SECRET "super_secret_key_12345678901234567890"
```

Linux/Mac:

```bash
export JWT_SECRET=super_secret_key_12345678901234567890
```

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autentjwt
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

jwt.secret=${JWT_SECRET}
```

## Ejecución

```bash
mvn spring-boot:run
```

## Autenticación

### POST /login

```json
{
  "username": "admin",
  "password": "1234"
}
```

Respuesta:

```json
{
  "token": "jwt_token"
}
```

### GET /profile

Header:

```
Authorization: Bearer <token>
```

Respuesta:

```json
{
  "username": "admin",
  "message": "Perfil obtenido correctamente"
}
```

## Usuarios

Se crean automáticamente al iniciar la aplicación:

* admin / 1234
* user / 1234

Las contraseñas están encriptadas usando BCrypt.

## Seguridad implementada

* Autenticación stateless con JWT
* Filtro personalizado
* Validación de token en cada request
* Token enviado por header y cookies
* Expiración de 1 hora
* Uso de variables de entorno para secretos

## Endpoints

* POST /login
* GET /profile

## Estado

Proyecto funcional y listo para evaluación.

