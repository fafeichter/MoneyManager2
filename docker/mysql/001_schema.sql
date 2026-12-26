-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: mysql
-- Generation Time: Mar 29, 2026 at 05:39 PM
-- Server version: 9.6.0
-- PHP Version: 8.3.30

SET
SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET
time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT = @@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS = @@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION = @@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `moneymanager2`
--
CREATE
DATABASE IF NOT EXISTS `moneymanager2` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

--
-- Database: `keycloak`
--
CREATE
DATABASE IF NOT EXISTS `keycloak` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE
USER IF NOT EXISTS 'keycloak'@'%' IDENTIFIED BY 'keycloak';
GRANT ALL PRIVILEGES ON keycloak.* TO
'keycloak'@'%';

USE
`moneymanager2`;

-- --------------------------------------------------------

--
-- Table structure for table `import_exceptions`
--

DROP TABLE IF EXISTS `import_exceptions`;
CREATE TABLE IF NOT EXISTS `import_exceptions`
(
	`id`
	int
	UNSIGNED
	NOT
	NULL
	AUTO_INCREMENT,
	`value`
	text
	CHARACTER
	SET
	utf8mb4
	COLLATE
	utf8mb4_unicode_ci
	NOT
	NULL,
	`created_at`
	timestamp
	NOT
	NULL
	DEFAULT
	CURRENT_TIMESTAMP,
	`updated_at`
	timestamp
	NULL
	DEFAULT
	NULL
	ON
	UPDATE
	CURRENT_TIMESTAMP,
	`tenant_id`
	varchar
(
	255
) COLLATE utf8mb4_unicode_ci NOT NULL,
	PRIMARY KEY
(
	`id`
)
	) ENGINE = InnoDB
	DEFAULT CHARSET = utf8mb4
	COLLATE = utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `turnovers`
--

DROP TABLE IF EXISTS `turnovers`;
CREATE TABLE IF NOT EXISTS `turnovers`
(
	`id`
	int
	UNSIGNED
	NOT
	NULL
	AUTO_INCREMENT,
	`date`
	date
	NOT
	NULL,
	`description`
	text
	CHARACTER
	SET
	utf8mb4
	COLLATE
	utf8mb4_unicode_ci
	NOT
	NULL,
	`amount`
	decimal
(
	13,
	2
) NOT NULL,
	`created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
	`updated_at` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
	`tenant_id` varchar
(
	255
) COLLATE utf8mb4_unicode_ci NOT NULL,
	PRIMARY KEY
(
	`id`
)
	) ENGINE = InnoDB
	DEFAULT CHARSET = utf8mb4
	COLLATE = utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `turnover_description_fields`
--

DROP TABLE IF EXISTS `turnover_description_fields`;
CREATE TABLE IF NOT EXISTS `turnover_description_fields`
(
	`id`
	int
	UNSIGNED
	NOT
	NULL
	AUTO_INCREMENT,
	`value`
	text
	CHARACTER
	SET
	utf8mb4
	COLLATE
	utf8mb4_unicode_ci
	NOT
	NULL,
	`overrides`
	int
	UNSIGNED
	DEFAULT
	NULL,
	`created_at`
	timestamp
	NOT
	NULL
	DEFAULT
	CURRENT_TIMESTAMP,
	`updated_at`
	timestamp
	NULL
	DEFAULT
	NULL
	ON
	UPDATE
	CURRENT_TIMESTAMP,
	`tenant_id`
	varchar
(
	255
) COLLATE utf8mb4_unicode_ci NOT NULL,
	PRIMARY KEY
(
	`id`
),
	KEY `fk_turnover_description_fields_overrides`
(
	`overrides`
)
	) ENGINE = InnoDB
	DEFAULT CHARSET = utf8mb4
	COLLATE = utf8mb4_unicode_ci;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `turnover_description_fields`
--
ALTER TABLE `turnover_description_fields`
	ADD CONSTRAINT `fk_turnover_description_fields_overrides` FOREIGN KEY (`overrides`) REFERENCES `turnover_description_fields` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT = @OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS = @OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION = @OLD_COLLATION_CONNECTION */;