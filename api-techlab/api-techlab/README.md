# Entrega final - API techlab -

Desarrollamos una "API Rest" para gestionar productos de una tienda utilizando "spring boot".
La api administra productos, categorias y pedidos por medio de operaciones http
Los datos se almacenan en la base de datos(mysql)

## Programas/Tecnologias

- Visual Studio Code
- Java 17
- JDK 17
- Spring Boot(4.1.2)
- Spring Initializr
- Spring Data JPA - Hibernate
- Maven
- Xammp version 3.3.0 (solo Apache y MySQL)
- MySql
- Lombok (1.18.48) 

## Extensiones de Visual Studio Code

- Extension Pack for Java
- Spring Boot Tools
- Spring Boot Extension Pack
- REST Client
- Live Server(frontend)

## Configuracion de la base de datos 
Antes de ejecutar el proyecto, debemos crear la base de datos y las tablas en mysql.

Hibernate esta configurado con **ddl-auto=validate**, por lo que solo verifica que las tablas
coincidan con las entidades, no crea ni modifica.

En el archivo **database.sql** se encuentra el contenido sql que necesitamos para 
crear la estructura de la base de datos

## Como iniciar la base de datos con XAMPP
 1. En xaamp iniciar Apache y MySQL
 2. Ingresar a phpMyAdmin
 3. Selecciona la pestaña SQL
 4. Copiar el contenido del archivo 
 5. Ejecutar con CTRL + ENTER 

## Configuracion de `application.properties`

- El archivo esta ubicad oen src/main/resources/application.properties -

```properties
spring.application.name=api-techlab
spring.datasource.url=jdbc:mysql://localhost:3306/tienda
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=validate 
spring.jpa.show-sql=true                 
spring.web.error.include-stacktrace=never
```
### Ejecutar Java en `src/main/java/com/techlab/api_techlab/ApiTechlabApplication.java`
---
Apache y Mysql en XAMPP deben estar activos antes de ejecutar la aplicacion.

La api se puede ver en `http://localhost:8080`

## Estructura del proyecto 
- ### src/main/java/com/techlab/api_techlab/:
- **config**: configuracion de la app 
- **controller**: endpoints rest 
- **dto**: objetos que usamos para recibir y devolver datos
- **exception**: manejo de excepciones y errores
- **model**: entidades producto y categoria
- **repository**: acceso a los datos de productos y categoria
- **service**: logica de negocio
- **util**: validaciones de nombre, precio y stock 
- **ApiTechlabApplication.java**: la clase principal, ejecutamos java
- **resources/application.properties**: configuracion de la conexion a la base de datos
