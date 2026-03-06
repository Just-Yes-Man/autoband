# Tasks: CRUD de Clientes, Modelos y Monitores

**Input**: Design documents from `/specs/001-crud-clientes-modelos-monitores/`
**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/, quickstart.md

**Tests**: Se incluyen tareas de pruebas porque la especificacion exige cobertura unitaria/integracion en rutas de seguridad y persistencia.

**Organization**: Tasks grouped by user story para implementacion y validacion independiente.

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Preparar dependencias, estructura base y configuracion comun del proyecto.

- [X] T001 Actualizar dependencias Spring Security, springdoc-openapi y Flyway en `pom.xml`
- [X] T002 [P] Crear perfiles de configuracion base y placeholders de entorno en `src/main/resources/application.properties`
- [X] T003 [P] Crear configuracion de desarrollo para PostgreSQL en `src/main/resources/application-dev.properties`
- [X] T004 [P] Definir `docker-compose.yml` con servicio PostgreSQL 16 para entorno local en `docker-compose.yml`
- [X] T005 Crear estructura de paquetes backend (`config`, `controller`, `service`, `repository`, `model`, `dto`, `exception`) bajo `src/main/java/com/autoband/autoband/`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Capacidades transversales requeridas antes de implementar cualquier historia.

**CRITICAL**: Ninguna historia inicia hasta cerrar esta fase.

- [X] T006 Crear migracion inicial de tablas e indices (`clientes`, `modelos_producto`, `monitores_proceso`) en `src/main/resources/db/migration/V1__init_crud_tables.sql`
- [X] T007 [P] Implementar configuracion de seguridad HTTP Basic para `/api/v1/**` y acceso a Swagger en `src/main/java/com/autoband/autoband/config/SecurityConfig.java`
- [X] T008 [P] Implementar `PasswordEncoder` (BCrypt) en `src/main/java/com/autoband/autoband/config/SecurityBeansConfig.java`
- [X] T009 [P] Implementar manejo global de excepciones y mapeo de errores 400/401/404/409 en `src/main/java/com/autoband/autoband/exception/GlobalExceptionHandler.java`
- [X] T010 [P] Crear modelo de error API estandar en `src/main/java/com/autoband/autoband/dto/ErrorResponse.java`
- [X] T011 [P] Implementar soporte comun de paginacion (`page`, `size`) y validacion de rangos en `src/main/java/com/autoband/autoband/config/PaginationConfig.java`
- [X] T012 [P] Configurar OpenAPI/Swagger con esquema Basic Auth en `src/main/java/com/autoband/autoband/config/OpenApiConfig.java`
- [ ] T013 [P] Crear base de pruebas de integracion con PostgreSQL Docker/Testcontainers en `src/test/java/com/autoband/autoband/integration/BaseIntegrationTest.java`
- [X] T014 Crear test de integracion para validar seguridad global (401 sin credenciales) en `src/test/java/com/autoband/autoband/integration/SecuritySmokeIT.java`

**Checkpoint**: Seguridad, DB, errores y OpenAPI listos para historias.

---

## Phase 3: User Story 1 - Gestionar clientes (Priority: P1) MVP

**Goal**: Exponer CRUD paginado de `clientes` con `nombre` unico y contrasena hasheada/no expuesta.

**Independent Test**: CRUD completo de clientes con Basic Auth, validando paginacion, unicidad, hash y hard delete.

### Tests for User Story 1

- [ ] T015 [P] [US1] Crear pruebas de contrato de `/clientes` y `/clientes/{id}` basadas en OpenAPI en `src/test/java/com/autoband/autoband/integration/ClienteContractIT.java`
- [X] T016 [P] [US1] Crear pruebas de integracion para flujo CRUD + paginacion + hard delete en `src/test/java/com/autoband/autoband/integration/ClienteCrudIT.java`
- [X] T017 [P] [US1] Crear pruebas unitarias de servicio para hash de contrasena y conflicto por nombre en `src/test/java/com/autoband/autoband/unit/ClienteServiceTest.java`

### Implementation for User Story 1

- [X] T018 [P] [US1] Crear entidad JPA `Cliente` con restriccion de unicidad en `src/main/java/com/autoband/autoband/model/Cliente.java`
- [X] T019 [P] [US1] Crear repositorio `ClienteRepository` con consultas paginadas en `src/main/java/com/autoband/autoband/repository/ClienteRepository.java`
- [X] T020 [P] [US1] Crear DTOs request/response de clientes (sin contrasena en response) en `src/main/java/com/autoband/autoband/dto/cliente/`
- [X] T021 [US1] Implementar servicio `ClienteService` con reglas de hash, unicidad y hard delete en `src/main/java/com/autoband/autoband/service/ClienteService.java`
- [X] T022 [US1] Implementar controlador REST de clientes con endpoints paginados en `src/main/java/com/autoband/autoband/controller/ClienteController.java`
- [X] T023 [US1] Integrar mapeo de excepciones de negocio de clientes a 404/409 en `src/main/java/com/autoband/autoband/exception/`

**Checkpoint**: US1 funcional y testeable de forma independiente.

---

## Phase 4: User Story 2 - Gestionar modelos de producto (Priority: P2)

**Goal**: Exponer CRUD paginado de `modelos_producto` con unicidad de `tipo/qr`, defaults e inmutabilidad de `created_at`.

**Independent Test**: CRUD completo de modelos con filtros por `activo`, validando conflictos de unicidad y `created_at` de solo lectura.

### Tests for User Story 2

- [ ] T024 [P] [US2] Crear pruebas de contrato de `/modelos-producto` y `/modelos-producto/{id}` en `src/test/java/com/autoband/autoband/integration/ModeloProductoContractIT.java`
- [X] T025 [P] [US2] Crear pruebas de integracion para CRUD + paginacion + filtro `activo` en `src/test/java/com/autoband/autoband/integration/ModeloProductoCrudIT.java`
- [X] T026 [P] [US2] Crear pruebas unitarias de servicio para reglas de unicidad y validaciones numericas en `src/test/java/com/autoband/autoband/unit/ModeloProductoServiceTest.java`

### Implementation for User Story 2

- [X] T027 [P] [US2] Crear entidad JPA `ModeloProducto` con constraints e indices en `src/main/java/com/autoband/autoband/model/ModeloProducto.java`
- [X] T028 [P] [US2] Crear repositorio `ModeloProductoRepository` con filtrado por `activo` y paginacion en `src/main/java/com/autoband/autoband/repository/ModeloProductoRepository.java`
- [X] T029 [P] [US2] Crear DTOs request/response de modelos (sin `created_at` en entrada) en `src/main/java/com/autoband/autoband/dto/modeloproducto/`
- [X] T030 [US2] Implementar servicio `ModeloProductoService` con defaults, unicidad, inmutabilidad de `created_at` y hard delete en `src/main/java/com/autoband/autoband/service/ModeloProductoService.java`
- [X] T031 [US2] Implementar controlador REST de modelos con endpoints CRUD y filtro `activo` en `src/main/java/com/autoband/autoband/controller/ModeloProductoController.java`
- [X] T032 [US2] Integrar mapeo de conflicto por `tipo/qr` duplicado a 409 en `src/main/java/com/autoband/autoband/exception/`

**Checkpoint**: US2 funcional e independiente sin romper US1.

---

## Phase 5: User Story 3 - Gestionar monitores de proceso (Priority: P3)

**Goal**: Exponer CRUD paginado de `monitores_proceso` con defaults de `canal`, `activo` y `created_at`.

**Independent Test**: CRUD completo de monitores con filtro por `activo`, validando defaults y hard delete.

### Tests for User Story 3

- [ ] T033 [P] [US3] Crear pruebas de contrato de `/monitores-proceso` y `/monitores-proceso/{id}` en `src/test/java/com/autoband/autoband/integration/MonitorProcesoContractIT.java`
- [X] T034 [P] [US3] Crear pruebas de integracion para CRUD + paginacion + filtro `activo` en `src/test/java/com/autoband/autoband/integration/MonitorProcesoCrudIT.java`
- [X] T035 [P] [US3] Crear pruebas unitarias de servicio para defaults de `canal/activo` y validaciones en `src/test/java/com/autoband/autoband/unit/MonitorProcesoServiceTest.java`

### Implementation for User Story 3

- [X] T036 [P] [US3] Crear entidad JPA `MonitorProceso` con defaults y `created_at` inmutable en `src/main/java/com/autoband/autoband/model/MonitorProceso.java`
- [X] T037 [P] [US3] Crear repositorio `MonitorProcesoRepository` con filtrado por `activo` y paginacion en `src/main/java/com/autoband/autoband/repository/MonitorProcesoRepository.java`
- [X] T038 [P] [US3] Crear DTOs request/response de monitores (sin `created_at` en entrada) en `src/main/java/com/autoband/autoband/dto/monitorproceso/`
- [X] T039 [US3] Implementar servicio `MonitorProcesoService` con defaults, inmutabilidad de `created_at` y hard delete en `src/main/java/com/autoband/autoband/service/MonitorProcesoService.java`
- [X] T040 [US3] Implementar controlador REST de monitores con endpoints CRUD y filtro `activo` en `src/main/java/com/autoband/autoband/controller/MonitorProcesoController.java`

**Checkpoint**: US3 funcional e independiente sin romper US1/US2.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Cierre de calidad transversal, documentación y validación final del flujo.

- [ ] T041 [P] Alinear contrato definitivo OpenAPI con implementacion en `specs/001-crud-clientes-modelos-monitores/contracts/openapi.yaml`
- [X] T042 [P] Publicar copia de contrato para runtime/docs en `docs/openapi/openapi.yaml`
- [ ] T043 Validar y actualizar guia de ejecucion y pruebas en `specs/001-crud-clientes-modelos-monitores/quickstart.md`
- [ ] T044 Ejecutar suite completa (`./mvnw test`) y documentar resultado en `specs/001-crud-clientes-modelos-monitores/quickstart.md`
- [ ] T045 Ejecutar prueba de smoke de rendimiento CRUD paginado y registrar evidencia en `specs/001-crud-clientes-modelos-monitores/research.md`

---

## Dependencies & Execution Order

### Phase Dependencies

- Setup (Phase 1): Sin dependencias.
- Foundational (Phase 2): Depende de Setup; bloquea todas las historias.
- User Stories (Phase 3+): Dependen de Foundational.
- Polish (Phase 6): Depende de cierre de US1, US2 y US3.

### User Story Dependencies

- US1 (P1): Inicia despues de Phase 2; define el MVP.
- US2 (P2): Inicia despues de Phase 2; independiente de US1 salvo componentes comunes.
- US3 (P3): Inicia despues de Phase 2; independiente de US1/US2 salvo componentes comunes.

### Within Each User Story

- Tests primero (deben fallar inicialmente).
- Entidad/repositorio/DTO antes de servicio.
- Servicio antes de controlador.
- Integracion de errores y validaciones al final de cada historia.

## Parallel Opportunities

- Phase 1: T002, T003 y T004 pueden hacerse en paralelo.
- Phase 2: T007, T008, T009, T010, T011, T012 y T013 en paralelo tras T006.
- US1: T015, T016, T017 y T018-T020 en paralelo inicial.
- US2: T024, T025, T026 y T027-T029 en paralelo inicial.
- US3: T033, T034, T035 y T036-T038 en paralelo inicial.
- Polish: T041 y T042 en paralelo.

## Parallel Example: User Story 1

```bash
# Tests US1 en paralelo
Task: "T015 [US1] Contrato de clientes"
Task: "T016 [US1] Integracion CRUD clientes"
Task: "T017 [US1] Unit tests ClienteService"

# Modelado US1 en paralelo
Task: "T018 [US1] Entidad Cliente"
Task: "T019 [US1] Repositorio Cliente"
Task: "T020 [US1] DTOs Cliente"
```

## Parallel Example: User Story 2

```bash
# Tests US2 en paralelo
Task: "T024 [US2] Contrato modelos"
Task: "T025 [US2] Integracion CRUD modelos"
Task: "T026 [US2] Unit tests ModeloProductoService"

# Modelado US2 en paralelo
Task: "T027 [US2] Entidad ModeloProducto"
Task: "T028 [US2] Repositorio ModeloProducto"
Task: "T029 [US2] DTOs ModeloProducto"
```

## Parallel Example: User Story 3

```bash
# Tests US3 en paralelo
Task: "T033 [US3] Contrato monitores"
Task: "T034 [US3] Integracion CRUD monitores"
Task: "T035 [US3] Unit tests MonitorProcesoService"

# Modelado US3 en paralelo
Task: "T036 [US3] Entidad MonitorProceso"
Task: "T037 [US3] Repositorio MonitorProceso"
Task: "T038 [US3] DTOs MonitorProceso"
```

## Implementation Strategy

### MVP First (US1)

1. Completar Phase 1 (Setup).
2. Completar Phase 2 (Foundational).
3. Completar Phase 3 (US1).
4. Validar CRUD clientes + seguridad + paginacion.
5. Entregar MVP.

### Incremental Delivery

1. Base tecnica lista con Phase 1 y 2.
2. Entregar US1 (clientes).
3. Entregar US2 (modelos de producto).
4. Entregar US3 (monitores de proceso).
5. Cerrar con Polish y validaciones finales.

### Parallel Team Strategy

1. Equipo completo en Phase 1 y 2.
2. Luego dividir por historia:
   - Dev A: US1
   - Dev B: US2
   - Dev C: US3
3. Integrar y cerrar fase Polish.
