-- =============================================================================
-- Migración V1: Tabla Persona
-- Sistema relacional (MySQL) — Ecosistema de Inventario Seguro (EGI)
-- =============================================================================

CREATE TABLE persona (
    id        BIGINT        NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(100)  NOT NULL,
    apellido  VARCHAR(100)  NOT NULL,
    categoria VARCHAR(20)   NOT NULL,
    CONSTRAINT pk_persona PRIMARY KEY (id),
    CONSTRAINT ck_persona_categoria
        CHECK (categoria IN ('RESPONSABLE_TECNICO', 'ALUMNO', 'DOCENTE'))
);
