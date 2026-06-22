-- ============================================================
-- Base de datos: db_notificaciones
-- Microservicio: servicio-notificacion (puerto 8088)
-- ============================================================

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Estructura de tabla para `notificacion`
CREATE TABLE IF NOT EXISTS `notificacion` (
  `id`          BIGINT(20)   NOT NULL AUTO_INCREMENT,
  `reserva_id`  BIGINT(20)   NOT NULL,
  `tipo`        VARCHAR(50)  NOT NULL,
  `mensaje`     VARCHAR(255) NOT NULL,
  `fecha_envio` DATETIME     NOT NULL,
  `enviada`     TINYINT(1)   NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Datos de prueba (reserva_id referencia a db_gestion)
INSERT INTO `notificacion` (`id`, `reserva_id`, `tipo`, `mensaje`, `fecha_envio`, `enviada`) VALUES
(1, 1, 'CONFIRMACION',  'Su reserva del lunes ha sido confirmada',             '2026-06-21 09:00:00', 1),
(2, 2, 'RECORDATORIO',  'Recuerde su cita manana a las 10:00',                 '2026-06-21 18:00:00', 1),
(3, 3, 'CONFIRMACION',  'Su reserva ha sido registrada exitosamente',          '2026-06-21 10:30:00', 1),
(4, 1, 'RECORDATORIO',  'Le recordamos su proxima cita en Peluqueria CG',      '2026-06-22 08:00:00', 0),
(5, 4, 'CANCELACION',   'Su reserva ha sido cancelada. Contactenos para reagendar', '2026-06-21 15:00:00', 0);

ALTER TABLE `notificacion`
  MODIFY `id` BIGINT(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

COMMIT;
