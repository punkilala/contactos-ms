# contactos-ms

Microservicio backend para la gestión de contactos.

Expone una API REST que permite consultar, crear, actualizar y eliminar contactos.
Forma parte de una arquitectura basada en microservicios.

## Responsabilidad

Este microservicio es responsable de:

- Gestión de entidades Contacto
- Exposición de endpoints REST
- Operaciones CRUD sobre contactos
- Encapsular la lógica de negocio relacionada con contactos

## Tecnologías

- Java 21
- Spring Boot
- Spring Web (REST)
- Maven
- Git / GitHub
- Eclipse IDE

## Endpoints REST

### Obtener todos los contactos

- **GET** `/contactos`
- **Produce:** `application/json`

Devuelve la lista completa de contactos.

---

### Obtener contacto por ID

- **GET** `/contacto/{idContacto}`
- **Consume:** `application/json`
- **Produce:** `application/json`

Devuelve un contacto a partir de su identificador.

---

### Obtener contacto por email

- **GET** `/contacto/{email}`
- **Produce:** `application/json`

Devuelve un contacto a partir de su email.

---

### Crear un contacto

- **POST** `/contacto`
- **Consume:** `application/json`
- **Produce:** `application/json`

Crea un nuevo contacto.

---

### Actualizar un contacto

- **PUT** `/contacto/actualizar`
- **Consume:** `application/json`
- **Produce:** `application/json`

Actualiza la información de un contacto existente.

---

### Eliminar contacto por ID

- **DELETE** `/contacto/eliminarPorId/{idContacto}`
- **Produce:** `application/json`

Elimina un contacto por su identificador.

---

### Eliminar contacto por email

- **DELETE** `/contacto/eliminarPorEmail/{email}`
- **Produce:** `application/json`

Elimina un contacto por su email.

## Ejecución

Proyecto Spring Boot estándar.

Desde la raíz del proyecto:

```bash
mvn spring-boot:run
