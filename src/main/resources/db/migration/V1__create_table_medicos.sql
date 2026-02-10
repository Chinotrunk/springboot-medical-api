CREATE TABLE medicos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    documento VARCHAR(12) NOT NULL UNIQUE,
    especialidad VARCHAR(100) NOT NULL,

    calle VARCHAR(255) NOT NULL,
    barrio VARCHAR(255) NOT NULL,
    codigo_postal VARCHAR(20) NOT NULL,
    complemento VARCHAR(255),
    numero VARCHAR(20),
    ciudad VARCHAR(100) NOT NULL,
    estado char(100) NOT NULL,

    PRIMARY KEY (id)
);
