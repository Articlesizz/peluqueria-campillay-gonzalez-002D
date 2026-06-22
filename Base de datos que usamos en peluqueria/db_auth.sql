-- ============================================================
-- Base de datos: db_auth
-- Microservicio: servicio-auth (puerto 8081)
-- ============================================================

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Estructura de tabla para `usuario`
CREATE TABLE IF NOT EXISTS `usuario` (
  `id`       BIGINT(20)   NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50)  NOT NULL,
  `password` VARCHAR(255) NOT NULL,
  `rol`      VARCHAR(30)  NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_usuario_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Datos de prueba
-- Contraseñas encriptadas con BCrypt (cost 10):
--   admin123    -> hash del usuario admin
--   empleado123 -> hash del usuario empleado1
--   cliente123  -> hash del usuario cliente1
INSERT INTO `usuario` (`id`, `username`, `password`, `rol`) VALUES
(1, 'admin',     '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN'),
(2, 'empleado1', '$2a$10$TKh8H1.PfQx37YgCzwiKb.KjNyWgaHb3sHLexqhjfPAGRLUPIEavy', 'EMPLEADO'),
(3, 'cliente1',  '$2a$10$EblZqNptyYvcLm/VwDptluAkPR6JhMxpLKiVLarZ5R7QA8p3jqGwC', 'CLIENTE');

ALTER TABLE `usuario`
  MODIFY `id` BIGINT(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

COMMIT;
