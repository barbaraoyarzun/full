CREATE TABLE citas (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       fecha_hora VARCHAR(255),
                       nombre_paciente VARCHAR(255),
                       medico_id BIGINT
);