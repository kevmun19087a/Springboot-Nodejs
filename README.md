# Sistema de Gestión de Biblioteca (Arquitectura Fullstack Desacoplada)

Proyecto académico que implementa un sistema web para administrar el catálogo de una
biblioteca y sus préstamos, con **arquitectura de tres capas separadas**:

- **Backend**: API REST con Spring Boot + MySQL
- **Frontend**: Node.js + Express + EJS (consume la API vía HTTP)
- **Base de datos**: MySQL 8.0

Todo orquestado con **Docker Compose**.

## Arquitectura

```
┌─────────────────┐        HTTP/JSON        ┌──────────────────┐        JDBC        ┌───────────┐
│  Frontend (Node) │ ───────────────────────▶ │ Backend (Spring) │ ──────────────────▶ │  MySQL    │
│  Express + EJS   │ ◀─────────────────────── │   API REST       │ ◀────────────────── │           │
│  puerto 3000      │                          │  puerto 8080     │                     │ puerto 3306│
└─────────────────┘                          └──────────────────┘                     └───────────┘
```

El frontend **no habla con la base de datos**: solo consume la API REST del backend
usando `axios`. El backend no sabe nada de HTML/vistas: solo expone endpoints JSON.

## Estructura del proyecto

```
biblioteca-app-fullstack/
├── docker-compose.yml          # Orquesta los 3 servicios
├── backend/                    # API REST (Spring Boot)
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/example/biblioteca/
│       ├── BibliotecaApplication.java
│       ├── model/               # Entidades JPA (Libro, Prestamo)
│       ├── dto/                 # DTOs expuestos por la API
│       ├── repository/          # Repositorios Spring Data JPA
│       ├── controller/          # Controladores REST (@RestController)
│       ├── exception/           # Manejo global de errores
│       └── config/              # CORS y carga de datos de ejemplo
└── frontend/                   # Interfaz web (Node.js + Express)
    ├── Dockerfile
    ├── package.json
    └── src/
        ├── app.js               # Punto de entrada de Express
        ├── routes/               # Rutas (index, libros, prestamos)
        ├── services/apiClient.js # Cliente axios hacia el backend
        ├── views/                # Plantillas EJS
        └── public/css/           # Hoja de estilos
```

## Cómo ejecutar

Requisitos: **Docker** y **Docker Compose**.

Desde la carpeta raíz (`biblioteca-app-fullstack/`, donde está `docker-compose.yml`):

```bash
docker compose up --build
```

Esto construye y levanta los 3 contenedores:
1. **mysql**: base de datos `biblioteca_db`.
2. **backend**: API REST de Spring Boot en `http://localhost:8080/api`.
3. **frontend**: interfaz web Node/Express en `http://localhost:3000`.

Abre en el navegador:

```
http://localhost:3000
```

Para detener todo:

```bash
docker compose down
```

Para borrar también los datos de MySQL:

```bash
docker compose down -v
```

## Endpoints de la API REST (backend)

| Método | Ruta                          | Descripción                          |
|--------|-------------------------------|---------------------------------------|
| GET    | `/api/libros`                 | Listar todos los libros              |
| GET    | `/api/libros/{id}`            | Obtener un libro                     |
| POST   | `/api/libros`                 | Crear un libro                       |
| PUT    | `/api/libros/{id}`            | Actualizar un libro                  |
| DELETE | `/api/libros/{id}`            | Eliminar un libro                    |
| GET    | `/api/prestamos`              | Listar todos los préstamos           |
| POST   | `/api/prestamos`              | Registrar un préstamo                |
| PUT    | `/api/prestamos/{id}/devolver`| Marcar un préstamo como devuelto     |
| DELETE | `/api/prestamos/{id}`         | Eliminar un préstamo                 |
| GET    | `/api/estadisticas`           | Estadísticas para el dashboard       |

Puedes probar la API directamente, por ejemplo:

```bash
curl http://localhost:8080/api/libros
```

## Variables de entorno relevantes

**Backend** (`docker-compose.yml`):

| Variable      | Valor por defecto (Docker) | Descripción                      |
|---------------|-----------------------------|-----------------------------------|
| DB_HOST       | mysql                       | Host de MySQL                     |
| DB_PORT       | 3306                        | Puerto de MySQL                   |
| DB_NAME       | biblioteca_db               | Nombre de la base de datos        |
| DB_USER       | biblioteca_user             | Usuario de MySQL                  |
| DB_PASSWORD   | biblioteca_pass             | Contraseña de MySQL               |
| FRONTEND_URL  | http://localhost:3000       | Origen permitido para CORS        |

**Frontend** (`docker-compose.yml`):

| Variable | Valor por defecto (Docker)     | Descripción                          |
|----------|----------------------------------|----------------------------------------|
| API_URL  | http://backend:8080/api          | URL de la API que consume el frontend |
| PORT     | 3000                              | Puerto donde corre Express            |

## ¿Por qué esta arquitectura es más adaptable?

- **Cambiar de tema/dominio**: solo se tocan las entidades y DTOs del backend, y las
  vistas EJS + rutas del frontend. La comunicación entre ambos siempre es JSON sobre HTTP,
  así que el "contrato" no cambia de forma.
- **Reemplazar el frontend**: como el backend es una API REST pura, en el futuro se
  podría cambiar Node/EJS por React, Vue, otra app Node, o incluso una app móvil,
  sin tocar el backend.
- **Escalar por separado**: cada servicio (frontend, backend, base de datos) se
  construye, despliega y escala de forma independiente.

## Notas académicas

Este proyecto fue diseñado con fines educativos para demostrar:
- Separación de responsabilidades entre frontend y backend (arquitectura desacoplada).
- Diseño de una API REST con Spring Boot (`@RestController`, DTOs, manejo de errores).
- Consumo de una API externa desde Node.js con `axios`.
- Renderizado del lado del servidor (SSR) con Express + EJS.
- Orquestación de múltiples servicios con Docker Compose y comunicación entre
  contenedores por nombre de servicio (red interna de Docker).
