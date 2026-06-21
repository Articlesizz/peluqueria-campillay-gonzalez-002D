-- ============================================================
-- Base de datos: db_inventario
-- Microservicio: servicio-inventario (puerto 8089)
-- ============================================================

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Estructura de tabla para `producto`
CREATE TABLE IF NOT EXISTS `producto` (
  `id`           BIGINT(20)   NOT NULL AUTO_INCREMENT,
  `nombre`       VARCHAR(100) NOT NULL,
  `descripcion`  VARCHAR(255) DEFAULT NULL,
  `cantidad`     INT(11)      NOT NULL DEFAULT 0,
  `unidad`       VARCHAR(30)  NOT NULL,
  `stock_minimo` INT(11)      NOT NULL DEFAULT 5,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Datos de prueba
INSERT INTO `producto` (`id`, `nombre`, `descripcion`, `cantidad`, `unidad`, `stock_minimo`) VALUES
(1, 'Shampoo profesional',     'Shampoo para cabello tratado quimicamente', 12, 'unidades', 5),
(2, 'Tinte rubio',             'Tinte permanente rubio cenizo N7',           3,  'unidades', 5),
(3, 'Tinte negro',             'Tinte permanente negro N1',                  8,  'unidades', 5),
(4, 'Crema de peinar',         'Crema termo-protectora para planchado',      15, 'unidades', 3),
(5, 'Oxidante 20 volumenes',   'Agua oxigenada para tinte 20 vol 1000ml',    2,  'litros',   4),
(6, 'Keratina liquida',        'Keratina para alisado de cabello 500ml',     5,  'unidades', 2),
(7, 'Tijeras de corte',        'Tijeras profesionales 6 pulgadas',           4,  'unidades', 2),
(8, 'Maquina cortadora',       'Maquina inalambrica Wahl Clipper',           3,  'unidades', 1),
(9, 'Papel aluminio',          'Papel aluminio para mechas 50m',             6,  'rollos',   3),
(10,'Guantes de latex',        'Guantes desechables talla M (caja 100)',     2,  'cajas',    3);

ALTER TABLE `producto`
  MODIFY `id` BIGINT(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

COMMIT;
