# Phase 0 Research: CRUD de Clientes, Modelos y Monitores

## Decision 1: Seguridad de acceso
- Decision: Aplicar HTTP Basic Authentication en todos los endpoints CRUD del feature, sin restricciones por rol en esta iteracion.
- Rationale: La constitucion exige Basic Auth y la especificacion aclara que cualquier usuario autenticado puede operar CRUD.
- Alternatives considered:
  - Roles por recurso (`ADMIN`, `OPERATOR`): rechazado por no estar requerido en esta fase y aumentar complejidad.
  - Endpoints publicos de lectura: rechazado porque contradice autenticacion obligatoria del alcance actual.

## Decision 2: Persistencia y migraciones
- Decision: Usar PostgreSQL como unica fuente de verdad y versionar esquema con migraciones SQL (Flyway).
- Rationale: Alinea con constitucion y permite evolucionar tablas con trazabilidad en entornos Docker/CI.
- Alternatives considered:
  - `ddl-auto` sin migraciones: rechazado por baja trazabilidad y riesgo en ambientes compartidos.
  - Base en memoria para entorno local: rechazado porque rompe paridad con produccion.

## Decision 3: Regla de contrasena de clientes
- Decision: Persistir `clientes.contrasena` con hash no reversible (BCrypt) y omitirla de respuestas de lectura.
- Rationale: La especificacion exige no exponer texto plano y evita riesgos basicos de seguridad de credenciales.
- Alternatives considered:
  - Guardar texto plano: rechazado por incumplir requisito FR-012.
  - Cifrado reversible: rechazado por mayor superficie de riesgo sin necesidad funcional.

## Decision 4: Paginacion de listados
- Decision: Hacer paginacion obligatoria en listados con parametros `page` y `size`.
- Rationale: La especificacion lo define como obligatorio y protege la API ante crecimiento de datos.
- Alternatives considered:
  - Listar todo sin paginar: rechazado por riesgo de rendimiento y payloads no acotados.
  - Paginacion opcional: rechazado porque no cumple el criterio de clarificacion final.

## Decision 5: Manejo de `created_at`
- Decision: `created_at` se asigna solo en servidor, es inmutable y no se acepta en payload de entrada.
- Rationale: Evita inconsistencia temporal y simplifica auditoria basica.
- Alternatives considered:
  - Permitir valor cliente en create: rechazado por riesgo de datos no confiables.
  - Permitir update de timestamp: rechazado por romper trazabilidad temporal.

## Decision 6: Estrategia de borrado
- Decision: Aplicar hard delete en las tres entidades.
- Rationale: Fue aclarado por el usuario y reduce complejidad operativa inicial.
- Alternatives considered:
  - Soft delete global: rechazado por requerir filtros transversales y migraciones adicionales en esta fase.

## Decision 7: Documentacion de contrato
- Decision: Publicar contrato OpenAPI 3.0 con operaciones CRUD, paginacion y respuestas de error (`400`, `401`, `404`, `409`).
- Rationale: Cumple constitucion y reduce ambiguedad entre implementacion y consumo.
- Alternatives considered:
  - Documentacion manual no estructurada: rechazado por menor mantenibilidad.
  - Posponer contrato para fases posteriores: rechazado por gate constitucional.
