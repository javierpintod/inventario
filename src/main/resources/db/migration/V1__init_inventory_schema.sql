-- V1: Esquema de inventario para ambientes de formación y verificaciones periódicas

CREATE TABLE ambientes (
    id BIGSERIAL PRIMARY KEY,
    codigo_cuentadante VARCHAR(50) UNIQUE NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    regional_codigo VARCHAR(10) NOT NULL,
    centro_codigo VARCHAR(20) NOT NULL,
    centro_nombre VARCHAR(150) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    creado_en TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE instructores (
    id BIGSERIAL PRIMARY KEY,
    documento_identidad VARCHAR(20) UNIQUE NOT NULL,
    nombre_completo VARCHAR(120) NOT NULL,
    correo_institucional VARCHAR(100) UNIQUE NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE bienes (
    id BIGSERIAL PRIMARY KEY,
    ambiente_id BIGINT NOT NULL REFERENCES ambientes(id) ON DELETE RESTRICT,
    placa_sena VARCHAR(30) UNIQUE NOT NULL,
    descripcion VARCHAR(200) NOT NULL,
    modulo VARCHAR(20) NOT NULL DEFAULT 'INVE',
    bodega VARCHAR(100) NOT NULL,
    valor_ingreso NUMERIC(14, 2) NOT NULL,
    estado_fisico_actual VARCHAR(20) NOT NULL DEFAULT 'BUENO',
    creado_en TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE verificaciones (
    id BIGSERIAL PRIMARY KEY,
    ambiente_id BIGINT NOT NULL REFERENCES ambientes(id) ON DELETE RESTRICT,
    instructor_id BIGINT NOT NULL REFERENCES instructores(id) ON DELETE RESTRICT,
    fecha DATE NOT NULL DEFAULT CURRENT_DATE,
    franja VARCHAR(15) NOT NULL,
    hora_inicio TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    hora_fin TIMESTAMP WITH TIME ZONE,
    total_bienes_ambiente INT NOT NULL,
    bienes_conformes INT NOT NULL DEFAULT 0,
    bienes_con_novedad INT NOT NULL DEFAULT 0,
    observaciones_generales TEXT,
    firma_digital_instructor VARCHAR(255),
    CONSTRAINT uk_ambiente_fecha_franja UNIQUE (ambiente_id, fecha, franja)
);

CREATE TABLE detalle_verificaciones (
    id BIGSERIAL PRIMARY KEY,
    verificacion_id BIGINT NOT NULL REFERENCES verificaciones(id) ON DELETE CASCADE,
    bien_id BIGINT NOT NULL REFERENCES bienes(id) ON DELETE RESTRICT,
    estado_constatado VARCHAR(20) NOT NULL,
    tiene_novedad BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT uk_verificacion_bien UNIQUE (verificacion_id, bien_id)
);

CREATE TABLE novedades (
    id BIGSERIAL PRIMARY KEY,
    detalle_verificacion_id BIGINT NOT NULL REFERENCES detalle_verificaciones(id) ON DELETE CASCADE,
    tipo_novedad VARCHAR(30) NOT NULL,
    descripcion TEXT NOT NULL,
    severidad VARCHAR(15) NOT NULL DEFAULT 'MEDIA',
    estado_solucion VARCHAR(20) NOT NULL DEFAULT 'ABIERTA',
    creado_en TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_bienes_ambiente ON bienes(ambiente_id);
CREATE INDEX idx_verificaciones_consulta ON verificaciones(fecha, franja, ambiente_id, instructor_id);
CREATE INDEX idx_novedades_estado ON novedades(estado_solucion);
