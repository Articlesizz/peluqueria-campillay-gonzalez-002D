-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Base de datos: `db_gestion`
-- Microservicio: servicio-gestion

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Estructura de tabla para la tabla `reserva`
-- Esta tabla almacena la reserva y referencia por id
-- a cliente, empleado, servicio y pago gestionados por otros microservicios.
--

DROP TABLE IF EXISTS `reserva`;

CREATE TABLE `reserva` (
  `id` bigint(20) NOT NULL,
  `fecha_reserva` date NOT NULL,
  `hora_reserva` varchar(10) NOT NULL,
  `estado_reserva` varchar(30) NOT NULL,
  `cliente_id` bigint(20) NOT NULL,
  `empleado_id` bigint(20) NOT NULL,
  `servicio_id` bigint(20) NOT NULL,
  `pago_id` bigint(20) DEFAULT NULL,
  `observaciones` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `reserva`
--

INSERT INTO `reserva` (`id`, `fecha_reserva`, `hora_reserva`, `estado_reserva`, `cliente_id`, `empleado_id`, `servicio_id`, `pago_id`, `observaciones`) VALUES
(1, '2026-05-15', '10:00', 'RESERVADA', 1, 1, 1, 1, 'Cliente solicita taper fade'),
(2, '2026-05-15', '11:30', 'CONFIRMADA', 2, 2, 2, NULL, 'Corte con asesoria de estilo'),
(3, '2026-05-16', '13:00', 'PAGADA', 3, 3, 3, 2, 'Servicio de corte y barba'),
(4, '2026-05-16', '16:00', 'PENDIENTE', 1, 2, 5, NULL, 'Agrega diseno al corte'),
(5, '2026-05-17', '18:30', 'PAGADA', 2, 1, 6, 3, 'Perfilado de cejas');

--
-- Indices de la tabla `reserva`
--

ALTER TABLE `reserva`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_reserva_cliente` (`cliente_id`),
  ADD KEY `idx_reserva_empleado` (`empleado_id`),
  ADD KEY `idx_reserva_servicio` (`servicio_id`),
  ADD KEY `idx_reserva_pago` (`pago_id`),
  ADD KEY `idx_reserva_fecha` (`fecha_reserva`),
  ADD KEY `idx_reserva_estado` (`estado_reserva`);

--
-- AUTO_INCREMENT de la tabla `reserva`
--

ALTER TABLE `reserva`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
