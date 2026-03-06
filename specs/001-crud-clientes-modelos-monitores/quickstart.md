# Quickstart: CRUD de Clientes, Modelos y Monitores

## Prerequisitos
- Java 21
- Maven Wrapper (`./mvnw`)
- Docker + Docker Compose

## 1. Levantar PostgreSQL con Docker
Crear o ajustar `docker-compose.yml` en la raiz del proyecto con un servicio `postgres`.

Ejemplo minimo:

```yaml
services:
  postgres:
    image: postgres:16
    container_name: autoband-postgres
    environment:
      POSTGRES_DB: autoband
      POSTGRES_USER: autoband
      POSTGRES_PASSWORD: autoband
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

volumes:
  postgres_data:
```

Iniciar BD:

```bash
docker compose up -d postgres
```

## 2. Configurar variables de entorno
Definir variables para la aplicacion:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=autoband
export DB_USER=autoband
export DB_PASSWORD=autoband
export BASIC_AUTH_USER=admin
export BASIC_AUTH_PASSWORD=admin123
```

## 3. Ejecutar pruebas

```bash
./mvnw test
```

## 4. Levantar aplicacion

```bash
./mvnw spring-boot:run
```

## 5. Verificar Swagger y autenticacion
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Probar un endpoint con Basic Auth:

```bash
curl -u "$BASIC_AUTH_USER:$BASIC_AUTH_PASSWORD" \
  "http://localhost:8080/api/v1/clientes?page=0&size=20"
```

## 6. Validaciones funcionales minimas
- Crear cliente y confirmar que `contrasena` no aparece en respuesta.
- Crear modelo con `tipo`/`qr` unico y verificar conflicto `409` al duplicar.
- Crear monitor sin `canal` y comprobar default `'1'`.
- Probar `GET` paginados con `page` y `size` en las tres entidades.
- Eliminar recurso y confirmar hard delete con `404` posterior.
