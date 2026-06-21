-- ============================================================
-- Base de datos: db_horarios
-- Microservicio: servicio-horario (puerto 8087)
-- ============================================================

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Estructura de tabla para `horario`
CREATE TABLE IF NOT EXISTS `horario` (
  `id`          BIGINT(20)  NOT NULL AUTO_INCREMENT,
  `empleado_id` BIGINT(20)  NOT NULL,
  `dia_semana`  VARCHAR(15) NOT NULL,
  `hora_inicio` VARCHAR(10) NOT NULL,
  `hora_fin`    VARCHAR(10) NOT NULL,
  `disponible`  TINYINT(1)  NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Datos de prueba (empleado_id referencia a db_empleados)
INSERT INTO `horario` (`id`, `empleado_id`, `dia_semana`, `hora_inicio`, `hora_fin`, `disponible`) VALUES
(1, 1, 'LUNES',     '09:00', '18:00', 1),
(2, 1, 'MARTES',    '09:00', '18:00', 1),
(3, 1, 'MIERCOLES', '09:00', '18:00', 1),
(4, 2, 'LUNES',     '10:00', '19:00', 1),
(5, 2, 'JUEVES',    '10:00', '19:00', 1),
(6, 2, 'VIERNES',   '10:00', '19:00', 1),
(7, 3, 'SABADO',    '09:00', '14:00', 1),
(8, 3, 'MARTES',    '14:00', '20:00', 0);

ALTER TABLE `horario`
  MODIFY `id` BIGINT(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

COMMIT;
