# Feature Specification: CRUD de Clientes, Modelos y Monitores

**Feature Branch**: `001-crud-clientes-modelos-monitores`  
**Created**: 2026-03-06  
**Status**: Draft  
**Input**: User description: "Se requiere para la REST API el CRUD de clientes, modelos_producto y monitores_proceso con la estructura de tablas especificada."

## Clarifications

### Session 2026-03-06

- Q: `clientes.nombre` debe ser unico globalmente? -> A: Si, debe ser unico globalmente.
- Q: Quien puede hacer CRUD sobre `clientes`, `modelos_producto` y `monitores_proceso`? -> A: Cualquier usuario autenticado.
- Q: Tipo de eliminacion para las tres tablas? -> A: Eliminacion fisica (hard delete).
- Q: Regla de `created_at` en create/update? -> A: Inmutable, asignado solo por servidor.
- Q: Los listados deben ser paginados? -> A: Si, paginacion obligatoria en las tres entidades.

## User Scenarios & Testing *(mandatory)*

<!--
  IMPORTANT: User stories should be PRIORITIZED as user journeys ordered by importance.
  Each user story/journey must be INDEPENDENTLY TESTABLE - meaning if you implement just ONE of them,
  you should still have a viable MVP (Minimum Viable Product) that delivers value.
  
  Assign priorities (P1, P2, P3, etc.) to each story, where P1 is the most critical.
  Think of each story as a standalone slice of functionality that can be:
  - Developed independently
  - Tested independently
  - Deployed independently
  - Demonstrated to users independently
-->

### User Story 1 - Gestionar clientes (Priority: P1)

Como usuario autenticado del sistema, necesito crear, consultar, actualizar y
eliminar clientes para mantener el acceso de usuarios de negocio a la API.

**Why this priority**: Sin gestion de clientes no se puede operar la administracion
de usuarios ni mantener datos de acceso actualizados.

**Independent Test**: Puede probarse de forma aislada ejecutando operaciones CRUD
sobre clientes y verificando respuestas correctas, persistencia y manejo de errores.

**Acceptance Scenarios**:

1. **Given** que no existe un cliente con cierto nombre, **When** se crea un nuevo
  cliente con `nombre` y `contrasena`, **Then** el sistema devuelve el registro con
  `id` generado y datos persistidos.
2. **Given** que existe un cliente, **When** se actualiza su `nombre` o
  `contrasena`, **Then** el sistema devuelve el cliente actualizado y conserva su `id`.
3. **Given** que existe un cliente, **When** se solicita eliminarlo, **Then** deja de
  aparecer en consultas posteriores.

---

### User Story 2 - Gestionar modelos de producto (Priority: P2)

Como usuario autenticado del sistema, necesito administrar modelos de producto para
definir las referencias validas de tipo, QR y parametros esperados de inspeccion.

**Why this priority**: Los modelos de producto son base para validar operaciones
posteriores en planta y deben mantenerse consistentes.

**Independent Test**: Puede probarse creando, listando, actualizando y eliminando
modelos, validando unicidad de `tipo` y `qr`, y valores por defecto esperados.

**Acceptance Scenarios**:

1. **Given** que no existe un `tipo` o `qr` registrado, **When** se crea un modelo
  de producto valido, **Then** el sistema lo persiste con `activo=true` y `created_at`.
2. **Given** que existe un modelo, **When** se intenta crear o actualizar otro con el
  mismo `tipo` o `qr`, **Then** el sistema rechaza la operacion por conflicto.

---

### User Story 3 - Gestionar monitores de proceso (Priority: P3)

Como usuario autenticado del sistema, necesito administrar monitores de proceso
para habilitar o deshabilitar canales de monitoreo segun la operacion.

**Why this priority**: Permite gobernar la disponibilidad operativa de monitores sin
depender de cambios manuales fuera de la API.

**Independent Test**: Puede probarse en forma aislada validando CRUD completo,
asignacion por defecto de `canal` y `activo`, y consulta de datos persistidos.

**Acceptance Scenarios**:

1. **Given** que no existe un monitor con cierto nombre, **When** se crea uno nuevo
  sin canal explicito, **Then** se almacena con `canal='1'`, `activo=true` y `created_at`.
2. **Given** que existe un monitor, **When** se actualiza su `canal` o `activo`,
  **Then** los cambios quedan reflejados en la siguiente consulta.

### Edge Cases

- Intento de crear `modelos_producto` con `tipo` duplicado.
- Intento de crear `modelos_producto` con `qr` duplicado.
- Intento de crear `clientes` con `nombre` duplicado.
- Solicitud de actualizacion o eliminacion con `id` inexistente en cualquiera de las
  tres entidades.
- Solicitud con campos obligatorios vacios o fuera de longitud maxima definida.
- Valores negativos o no validos en `peso_esperado` y `altura_esperada`.
- Solicitud de paginacion con `page` o `size` invalidos (negativos, cero o fuera
  de rango permitido).

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: El sistema MUST exponer operaciones de crear, consultar listado,
  consultar por `id`, actualizar por `id` y eliminar por `id` para `clientes`.
- **FR-002**: El sistema MUST exponer operaciones de crear, consultar listado,
  consultar por `id`, actualizar por `id` y eliminar por `id` para `modelos_producto`.
- **FR-003**: El sistema MUST exponer operaciones de crear, consultar listado,
  consultar por `id`, actualizar por `id` y eliminar por `id` para `monitores_proceso`.
- **FR-004**: El sistema MUST rechazar operaciones de creacion y actualizacion que
  incumplan campos obligatorios en las tres entidades.
- **FR-005**: El sistema MUST garantizar unicidad de `tipo` y `qr` en
  `modelos_producto`.
- **FR-005A**: El sistema MUST garantizar unicidad global de `nombre` en `clientes`.
- **FR-006**: El sistema MUST asignar `activo=true` por defecto en
  `modelos_producto` y `monitores_proceso` cuando no se informe valor.
- **FR-007**: El sistema MUST asignar `canal='1'` por defecto en
  `monitores_proceso` cuando no se informe valor.
- **FR-008**: El sistema MUST registrar `created_at` al crear registros de
  `modelos_producto` y `monitores_proceso`.
- **FR-009**: El sistema MUST devolver un error de recurso no encontrado para
  operaciones por `id` inexistente.
- **FR-010**: El sistema MUST devolver un error de conflicto cuando se infrinja
  la unicidad de `tipo` o `qr`.
- **FR-011**: El sistema MUST permitir filtrar listados por estado `activo` para
  `modelos_producto` y `monitores_proceso`.
- **FR-012**: El sistema MUST persistir `contrasena` de clientes de manera
  no reversible y nunca devolverla en texto plano en respuestas de consulta.
- **FR-013**: El sistema MUST permitir operaciones CRUD en las tres entidades a
  cualquier usuario autenticado por HTTP Basic, sin restriccion por rol en esta fase.
- **FR-014**: El sistema MUST aplicar eliminacion fisica (hard delete) en `clientes`,
  `modelos_producto` y `monitores_proceso`.
- **FR-015**: El sistema MUST tratar `created_at` como campo inmutable y de solo
  servidor; no debe aceptarse desde cliente en create ni update.
- **FR-016**: El sistema MUST paginar los endpoints de listado de `clientes`,
  `modelos_producto` y `monitores_proceso` mediante parametros `page` y `size`.

### Constitution-Derived Requirements *(mandatory)*

- **CDR-001**: La feature MUST ejecutarse con Java 21 y Spring Boot.
- **CDR-002**: Los endpoints protegidos MUST aplicar autenticacion HTTP Basic.
- **CDR-003**: La persistencia MUST usar PostgreSQL e incluir impacto de migraciones.
- **CDR-004**: La ejecucion local MUST contemplar Docker o Docker Compose para
  dependencias de base de datos.
- **CDR-005**: Cualquier cambio de contrato API MUST actualizar OpenAPI/Swagger.
- **CDR-006**: La feature MUST definir pruebas unitarias e integracion para rutas de
  seguridad y persistencia cuando apliquen.

### Assumptions

- La API trabajara en formato JSON para peticiones y respuestas.
- Cualquier usuario autenticado es considerado autorizado para CRUD en las tres
  entidades durante esta iteracion.
- La eliminacion de registros sera fisica (hard delete), salvo que se redefina en una
  futura historia.
- Los valores de `peso_esperado` y `altura_esperada` se consideran unidades enteras
  positivas.
- `created_at` se registra en zona horaria UTC.
- `created_at` no forma parte del payload de entrada en create/update.
- Los listados usan paginacion obligatoria con `page` y `size`.

### Key Entities *(include if feature involves data)*

- **Cliente**: Representa un usuario administrable para la operacion de la API.
  Atributos: `id`, `nombre` (unico), `contrasena`.
- **ModeloProducto**: Representa una referencia de producto y sus valores esperados
  de control. Atributos: `id`, `tipo` (unico), `qr` (unico), `peso_esperado`,
  `color_esperado`, `altura_esperada`, `activo`, `created_at`.
- **MonitorProceso**: Representa un monitor operacional configurable.
  Atributos: `id`, `nombre`, `canal`, `activo`, `created_at`.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: El 100% de operaciones CRUD para las tres entidades devuelve resultado
  exitoso cuando la solicitud es valida.
- **SC-002**: El 100% de solicitudes con datos invalidos, IDs inexistentes o
  duplicidad de `tipo/qr` devuelve errores consistentes y comprensibles.
- **SC-003**: Al menos 95% de operaciones de lectura y escritura finalizan en menos
  de 2 segundos bajo carga operativa normal del entorno definido.
- **SC-004**: Al menos 90% de casos de prueba funcional para escenarios de negocio
  prioritarios pasan en la primera ejecucion de validacion.
