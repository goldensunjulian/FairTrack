-- ==========================================
-- FairTrack - Esquema PostgreSQL v2
-- ==========================================

-- 1. ROLES (Expansible: DOCENTE, ESTUDIANTE, COORDINADOR, RECTOR...)
CREATE TABLE roles (
    id      BIGSERIAL PRIMARY KEY,
    nombre  VARCHAR(30) UNIQUE NOT NULL
);

INSERT INTO roles (nombre) VALUES ('DOCENTE'), ('ESTUDIANTE');

-- 2. USUARIOS
CREATE TABLE usuarios (
    id          BIGSERIAL PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    correo      VARCHAR(150) UNIQUE NOT NULL,
    password    VARCHAR(255) NOT NULL,
    rol_id      BIGINT NOT NULL REFERENCES roles(id) ON DELETE RESTRICT,
    creado_en   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 3. CURSOS / MATERIAS
CREATE TABLE cursos (
    id              BIGSERIAL PRIMARY KEY,
    nombre_materia  VARCHAR(100) NOT NULL,
    grado_grupo     VARCHAR(30) NOT NULL,
    docente_id      BIGINT NOT NULL REFERENCES usuarios(id) ON DELETE RESTRICT,
    creado_en       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 4. INSCRIPCIONES (Curso <-> Estudiantes)
CREATE TABLE curso_estudiantes (
    curso_id        BIGINT NOT NULL REFERENCES cursos(id) ON DELETE CASCADE,
    estudiante_id   BIGINT NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    PRIMARY KEY (curso_id, estudiante_id)
);

-- 5. ACTIVIDADES
CREATE TABLE actividades (
    id                    BIGSERIAL PRIMARY KEY,
    curso_id              BIGINT NOT NULL REFERENCES cursos(id) ON DELETE CASCADE,
    titulo                VARCHAR(150) NOT NULL,
    descripcion           TEXT,
    max_integrantes       INT NOT NULL CHECK (max_integrantes >= 1),
    modo_armado           VARCHAR(20) NOT NULL DEFAULT 'AUTOINSCRIPCION'
                          CHECK (modo_armado IN ('AUTOINSCRIPCION', 'ALEATORIO', 'MANUAL')),
    fecha_limite_grupos   TIMESTAMP NOT NULL,
    fecha_limite_entrega  TIMESTAMP NOT NULL,
    creado_en             TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 6. GRUPOS
CREATE TABLE grupos (
    id              BIGSERIAL PRIMARY KEY,
    actividad_id    BIGINT NOT NULL REFERENCES actividades(id) ON DELETE CASCADE,
    nombre          VARCHAR(80) NOT NULL,
    creado_en       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 7. MIEMBROS DEL GRUPO
CREATE TABLE grupo_miembros (
    id              BIGSERIAL PRIMARY KEY,
    grupo_id        BIGINT NOT NULL REFERENCES grupos(id) ON DELETE CASCADE,
    actividad_id    BIGINT NOT NULL REFERENCES actividades(id) ON DELETE CASCADE,
    estudiante_id   BIGINT NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    unido_en        TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (actividad_id, estudiante_id)
);

-- 8. TAREAS
CREATE TABLE tareas (
    id              BIGSERIAL PRIMARY KEY,
    grupo_id        BIGINT NOT NULL REFERENCES grupos(id) ON DELETE CASCADE,
    titulo          VARCHAR(150) NOT NULL,
    descripcion     TEXT,
    responsable_id  BIGINT REFERENCES usuarios(id) ON DELETE SET NULL,
    estado          VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE'
                    CHECK (estado IN ('PENDIENTE', 'EN_PROGRESO', 'COMPLETADA')),
    fecha_limite    TIMESTAMP,
    actualizado_en  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 9. EVIDENCIAS DE TAREA
CREATE TABLE tarea_evidencias (
    id              BIGSERIAL PRIMARY KEY,
    tarea_id        BIGINT NOT NULL REFERENCES tareas(id) ON DELETE CASCADE,
    subido_por_id   BIGINT REFERENCES usuarios(id) ON DELETE SET NULL,
    descripcion     TEXT,
    url             VARCHAR(500),
    resumen_auto    TEXT,
    creado_en       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 10. [OPCIONAL] REQUERIMIENTOS DE LA ACTIVIDAD
CREATE TABLE actividad_requerimientos (
    id              BIGSERIAL PRIMARY KEY,
    actividad_id    BIGINT NOT NULL REFERENCES actividades(id) ON DELETE CASCADE,
    titulo          VARCHAR(150) NOT NULL,
    descripcion     TEXT,
    orden           INT NOT NULL DEFAULT 1
);

-- 11. [OPCIONAL] HISTORIAL / AUDITORÍA DE TAREAS
CREATE TABLE tarea_historial (
    id              BIGSERIAL PRIMARY KEY,
    tarea_id        BIGINT NOT NULL REFERENCES tareas(id) ON DELETE CASCADE,
    usuario_id      BIGINT REFERENCES usuarios(id) ON DELETE SET NULL,
    campo           VARCHAR(50) NOT NULL,
    valor_anterior  TEXT,
    valor_nuevo     TEXT,
    cambiado_en     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);