CREATE TABLE maquina (
    id                  BIGINT       NOT NULL AUTO_INCREMENT,
    aula                VARCHAR(50)  NOT NULL,
    laboratorio         VARCHAR(50)  NOT NULL,
    numero_mesa         INT          NOT NULL,
    fecha_mantenimiento DATE         NULL,
    CONSTRAINT pk_maquina PRIMARY KEY (id)
);
