-- ============================================================================
-- Base de Datos: bienestar_juvenil_db
-- Proyecto: Plataforma de Monitoreo de Bienestar Juvenil
-- Evidencia: GA7-220501096-AA2-EV01 (Conexion JDBC y operaciones CRUD)
-- Aprendiz: Sebastian Gutierrez - Ficha 3336215
-- ============================================================================

CREATE DATABASE IF NOT EXISTS bienestar_juvenil_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE bienestar_juvenil_db;

CREATE TABLE IF NOT EXISTS evaluaciones_bienestar (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_joven VARCHAR(120) NOT NULL,
    edad INT NOT NULL,
    municipio VARCHAR(80) NOT NULL,
    estado_animo VARCHAR(40) NOT NULL,
    nivel_estres INT NOT NULL,
    horas_sueno INT NOT NULL,
    nivel_riesgo VARCHAR(20) NOT NULL,
    observaciones TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Datos semilla iniciales
INSERT INTO evaluaciones_bienestar (nombre_joven, edad, municipio, estado_animo, nivel_estres, horas_sueno, nivel_riesgo, observaciones)
VALUES
('Camila Restrepo', 17, 'Medellin', 'Motivado', 3, 8, 'BAJO', 'Participacion activa en actividades deportivas.'),
('Mateo Cardona', 19, 'Sabaneta', 'Estresado', 6, 6, 'MEDIO', 'Carga academica alta durante examenes finales.'),
('Valeria Gomez', 16, 'Marinilla', 'Ansioso', 9, 4, 'ALTO', 'Dificultad para conciliar el sueno y aislamiento social.');
