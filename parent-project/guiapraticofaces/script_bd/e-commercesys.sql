CREATE DATABASE  IF NOT EXISTS `ecommercesys` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `ecommercesys`;
-- MySQL dump 10.13  Distrib 8.0.36, for Linux (x86_64)
--
-- Host: 127.0.0.1    Database: ecommercesys
-- ------------------------------------------------------
-- Server version	8.0.43-0ubuntu0.24.04.2

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `artigo`
--

DROP TABLE IF EXISTS `artigo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artigo` (
  `id_artigo` int NOT NULL AUTO_INCREMENT,
  `nome_artigo` varchar(45) DEFAULT NULL,
  `descricao_artigo` varchar(45) DEFAULT NULL,
  `preco_artigo` double DEFAULT NULL,
  `stock_artigo` int DEFAULT NULL,
  `id_familia_artigo` int NOT NULL,
  PRIMARY KEY (`id_artigo`),
  KEY `fk_artigo_familia_artigo1_idx` (`id_familia_artigo`),
  CONSTRAINT `fk_artigo_familia_artigo1` FOREIGN KEY (`id_familia_artigo`) REFERENCES `familia_artigo` (`id_familia_artigo`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artigo`
--

LOCK TABLES `artigo` WRITE;
/*!40000 ALTER TABLE `artigo` DISABLE KEYS */;
INSERT INTO `artigo` VALUES (1,'Abacaxi','Abacaxi',10,30,1),(2,'Amora','Amora',15,50,1),(3,'Banana','Banana',25,10,1),(4,'Caju','Caju',15,10,1),(5,'Goiaba','Goiaba',30,40,1),(6,'Trigo','trigo',10,15,3),(7,'Arroz','arroz',40,20,3),(8,'Milho','milho',60,10,3),(9,'Aveia','aveia',20,10,3),(10,'Cevada','cevada',15,20,3),(11,'Centeio','centeio',20,12,3),(12,'Abóbora','abóbora',10,10,2),(13,'Agrião','agrião',50,20,2),(17,'Beterraba','beterraba',20,20,2),(18,'Cenoura','cenoura',15,15,2);
/*!40000 ALTER TABLE `artigo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cartao_cliente`
--

DROP TABLE IF EXISTS `cartao_cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cartao_cliente` (
  `id_cartao_cliente` int NOT NULL AUTO_INCREMENT,
  `data_emissao` datetime DEFAULT CURRENT_TIMESTAMP,
  `id_cliente` int DEFAULT NULL,
  PRIMARY KEY (`id_cartao_cliente`),
  KEY `fk_cartao_cliente_cliente1_idx` (`id_cliente`),
  CONSTRAINT `fk_cartao_cliente_cliente1` FOREIGN KEY (`id_cliente`) REFERENCES `cliente` (`id_cliente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cartao_cliente`
--

LOCK TABLES `cartao_cliente` WRITE;
/*!40000 ALTER TABLE `cartao_cliente` DISABLE KEYS */;
/*!40000 ALTER TABLE `cartao_cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `id_cliente` int NOT NULL AUTO_INCREMENT,
  `nome_cliente` varchar(45) DEFAULT NULL,
  `sobrenome_cliente` varchar(45) DEFAULT NULL,
  `data_nascimento` date DEFAULT NULL,
  PRIMARY KEY (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES (1,'Luzia','Hangalo',NULL),(2,'Rosa','Hangalo',NULL),(3,'Bartolomeu','Hangalo',NULL),(4,'Josefina','Kwayela','1945-02-02'),(5,'Maria da Conceição','Sapalo','1945-02-02');
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `familia_artigo`
--

DROP TABLE IF EXISTS `familia_artigo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `familia_artigo` (
  `id_familia_artigo` int NOT NULL AUTO_INCREMENT,
  `familia_artigo` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id_familia_artigo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `familia_artigo`
--

LOCK TABLES `familia_artigo` WRITE;
/*!40000 ALTER TABLE `familia_artigo` DISABLE KEYS */;
INSERT INTO `familia_artigo` VALUES (1,'Frutas'),(2,'Legumes'),(3,'Cereais');
/*!40000 ALTER TABLE `familia_artigo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `item_pedido`
--

DROP TABLE IF EXISTS `item_pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `item_pedido` (
  `numero_pedido` int NOT NULL,
  `id_artigo` int NOT NULL,
  `preco_artigo` double DEFAULT NULL,
  `quantidade_artigo` int DEFAULT NULL,
  PRIMARY KEY (`numero_pedido`,`id_artigo`),
  KEY `fk_item_pedido_artigo1_idx` (`id_artigo`),
  KEY `fk_item_pedido_pedido1_idx` (`numero_pedido`),
  CONSTRAINT `fk_item_pedido_artigo1` FOREIGN KEY (`id_artigo`) REFERENCES `artigo` (`id_artigo`),
  CONSTRAINT `fk_item_pedido_pedido1` FOREIGN KEY (`numero_pedido`) REFERENCES `pedido` (`numero_pedido`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `item_pedido`
--

LOCK TABLES `item_pedido` WRITE;
/*!40000 ALTER TABLE `item_pedido` DISABLE KEYS */;
INSERT INTO `item_pedido` VALUES (1,1,20,4),(1,2,40,2),(1,4,30,6),(2,4,30,4),(2,6,10,4),(3,1,20,6),(3,2,40,8),(3,6,10,2),(3,7,15,4),(7,12,10,3),(7,13,50,1),(7,17,20,1);
/*!40000 ALTER TABLE `item_pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedido`
--

DROP TABLE IF EXISTS `pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedido` (
  `numero_pedido` int NOT NULL AUTO_INCREMENT,
  `data_pedido` datetime DEFAULT CURRENT_TIMESTAMP,
  `id_cliente` int NOT NULL,
  PRIMARY KEY (`numero_pedido`),
  KEY `fk_pedido_cliente1_idx` (`id_cliente`),
  CONSTRAINT `fk_pedido_cliente1` FOREIGN KEY (`id_cliente`) REFERENCES `cliente` (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedido`
--

LOCK TABLES `pedido` WRITE;
/*!40000 ALTER TABLE `pedido` DISABLE KEYS */;
INSERT INTO `pedido` VALUES (1,'2025-01-01 00:00:00',1),(2,'2025-02-02 00:00:00',2),(3,'2025-03-03 00:00:00',1),(4,NULL,1),(5,'2025-07-20 18:10:06',3),(6,'2025-07-20 19:11:33',3),(7,'2025-07-20 19:13:12',3),(8,'2025-10-26 18:20:47',5),(9,'2025-10-26 18:20:52',5);
/*!40000 ALTER TABLE `pedido` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-02 21:43:39
