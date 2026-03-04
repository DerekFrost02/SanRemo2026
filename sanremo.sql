-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: mysql
-- Creato il: Mar 04, 2026 alle 11:35
-- Versione del server: 9.1.0
-- Versione PHP: 8.3.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `sanremo`
--

-- --------------------------------------------------------

--
-- Struttura della tabella `artists`
--

CREATE TABLE `artists` (
  `id` int NOT NULL,
  `name` varchar(50) NOT NULL,
  `genere` varchar(50) NOT NULL,
  `country` varchar(50) NOT NULL,
  `debutDate` date NOT NULL,
  `active` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dump dei dati per la tabella `artists`
--

INSERT INTO `artists` (`id`, `name`, `genere`, `country`, `debutDate`, `active`) VALUES
(1, 'Max Pezzali', 'pop', 'Italia', '1993-03-01', 0),
(2, 'Michael Jackson', 'pop', 'United States of America', '1998-03-11', 0),
(3, 'Pino Daniele', 'Neomelodico Napoletano', 'Napoli', '1988-03-17', 0);

-- --------------------------------------------------------

--
-- Struttura della tabella `songs`
--

CREATE TABLE `songs` (
  `id` int NOT NULL,
  `artist` varchar(50) NOT NULL,
  `song` varchar(50) NOT NULL,
  `duration` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dump dei dati per la tabella `songs`
--

INSERT INTO `songs` (`id`, `artist`, `song`, `duration`) VALUES
(1, 'Sal Da Vinci', 'Per sempre si', 540),
(2, 'Max Pezzali', 'Con un deca', 380),
(3, 'Kid Yughi', 'La divina Commedia', 5);

--
-- Indici per le tabelle scaricate
--

--
-- Indici per le tabelle `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indici per le tabelle `songs`
--
ALTER TABLE `songs`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT per le tabelle scaricate
--

--
-- AUTO_INCREMENT per la tabella `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT per la tabella `songs`
--
ALTER TABLE `songs`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
