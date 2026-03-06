# Data Model: CRUD de Clientes, Modelos y Monitores

## Entity: Cliente (`clientes`)
- Purpose: Administrar cuentas de acceso operativo a la API.

### Fields
- `id`: serial, primary key, generado por base de datos.
- `nombre`: varchar(120), not null, unico globalmente.
- `contrasena`: varchar(255), not null, hash no reversible (BCrypt).

### Validation Rules
- `nombre` obligatorio, longitud 1..120.
- `nombre` unico (conflicto `409` al duplicar).
- `contrasena` obligatoria en create; en update se permite cambiar con nuevo hash.
- `contrasena` nunca se expone en respuestas de lectura.

### State Transitions
- Create -> Active record persisted.
- Update -> Record updated preserving `id`.
- Delete -> Hard delete (record removed).

## Entity: ModeloProducto (`modelos_producto`)
- Purpose: Definir referencia de producto y atributos esperados de control.

### Fields
- `id`: serial, primary key.
- `tipo`: varchar(80), not null, unique, indexed.
- `qr`: varchar(120), not null, unique, indexed.
- `peso_esperado`: int, not null.
- `color_esperado`: varchar(40), not null.
- `altura_esperada`: int, not null.
- `activo`: boolean, not null, default `true`.
- `created_at`: timestamptz, not null, default `now()`, inmutable.

### Validation Rules
- `tipo` obligatorio, unico, longitud 1..80.
- `qr` obligatorio, unico, longitud 1..120.
- `peso_esperado` entero positivo.
- `altura_esperada` entero positivo.
- `color_esperado` obligatorio, longitud 1..40.
- `created_at` solo lectura en API.

### State Transitions
- Create -> persisted with defaults (`activo=true`, `created_at=now()`).
- Update -> mutable fields updated (`tipo`, `qr`, `peso_esperado`, `color_esperado`, `altura_esperada`, `activo`).
- Delete -> Hard delete.

## Entity: MonitorProceso (`monitores_proceso`)
- Purpose: Configurar disponibilidad de monitores de proceso.

### Fields
- `id`: serial, primary key.
- `nombre`: varchar(100), not null.
- `canal`: varchar(30), not null, default `'1'`.
- `activo`: boolean, not null, default `true`.
- `created_at`: timestamptz, not null, default `now()`, inmutable.

### Validation Rules
- `nombre` obligatorio, longitud 1..100.
- `canal` obligatorio, longitud 1..30; default `'1'`.
- `activo` default `true`.
- `created_at` solo lectura en API.

### State Transitions
- Create -> persisted with defaults (`canal='1'`, `activo=true`, `created_at=now()`).
- Update -> mutable fields updated (`nombre`, `canal`, `activo`).
- Delete -> Hard delete.

## Relationships
- No hay relaciones foraneas obligatorias entre las tres entidades en este alcance.

## Cross-Cutting API Rules
- List endpoints son paginados (`page`, `size`) para las tres entidades.
- `page >= 0` y `size > 0`; valores invalidos devuelven `400`.
- `id` inexistente en get/update/delete devuelve `404`.
- Conflictos de unicidad devuelven `409`.
