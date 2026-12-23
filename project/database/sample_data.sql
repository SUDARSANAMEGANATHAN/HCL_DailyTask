-- MySQL dump 10.13  Distrib 9.2.0, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: venue_db
-- ------------------------------------------------------
-- Server version	9.2.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Dumping data for table `venue_categories`
--

/*!40000 ALTER TABLE `venue_categories` DISABLE KEYS */;
INSERT INTO `venue_categories` VALUES (1,'Traditional Marriage Hall','Traditional wedding and ceremony halls'),(2,'Mini Function Hall','Small family celebrations'),(3,'Grand Luxury Mahal','Premium luxury wedding venues'),(4,'Hotel Banquet Hall','Hotel-based event halls'),(5,'Outdoor Lawn','Open-air celebration spaces'),(6,'Resort','Resort-based event venues'),(7,'Private Villa','Private celebration properties'),(8,'Community Hall','Community event spaces'),(9,'Rooftop','Rooftop celebration venues'),(10,'Conference and Event Centre','Corporate and professional events');
/*!40000 ALTER TABLE `venue_categories` ENABLE KEYS */;

--
-- Dumping data for table `venue_images`
--

/*!40000 ALTER TABLE `venue_images` DISABLE KEYS */;
/*!40000 ALTER TABLE `venue_images` ENABLE KEYS */;

--
-- Dumping data for table `venue_spaces`
--

/*!40000 ALTER TABLE `venue_spaces` DISABLE KEYS */;
INSERT INTO `venue_spaces` VALUES (1,1,'Grand Wedding Hall',1000,1500,150000.00),(2,1,'Mini Function Hall',250,350,45000.00),(3,1,'Outdoor Celebration Lawn',500,750,85000.00),(4,2,'Royal Wedding Hall',1200,1800,200000.00),(5,2,'Premium Mini Hall',300,450,60000.00),(6,2,'Garden Lawn',500,800,90000.00),(7,3,'Traditional Wedding Hall',600,900,75000.00),(8,3,'Family Function Hall',150,250,25000.00),(9,4,'Lotus Celebration Hall',150,220,30000.00),(10,4,'Lotus Private Hall',50,80,12000.00),(11,5,'Orchid Grand Ballroom',800,1200,180000.00),(12,5,'Executive Banquet Hall',200,300,55000.00),(13,5,'Premium Party Hall',100,150,35000.00),(14,6,'Grand Outdoor Lawn',1000,1500,120000.00),(15,6,'Garden Celebration Space',250,400,45000.00),(16,7,'Mountain View Wedding Hall',500,750,150000.00),(17,7,'Hilltop Lawn',350,500,100000.00),(18,7,'Private Celebration Hall',100,150,40000.00),(19,8,'Luxury Villa Celebration Hall',80,120,35000.00),(20,8,'Private Garden',100,150,25000.00),(21,9,'Main Community Hall',400,600,40000.00),(22,9,'Small Function Hall',100,150,15000.00),(23,10,'Skyline Rooftop',200,300,65000.00),(24,10,'Sunset Terrace',80,120,30000.00),(25,10,'Private Rooftop Lounge',40,60,20000.00),(26,11,'Emerald Grand Convention Hall',2000,3000,350000.00),(27,11,'Emerald Premium Hall',750,1000,150000.00),(28,11,'Emerald Conference Hall',300,450,70000.00);
/*!40000 ALTER TABLE `venue_spaces` ENABLE KEYS */;

--
-- Dumping data for table `venues`
--

/*!40000 ALTER TABLE `venues` DISABLE KEYS */;
INSERT INTO `venues` VALUES (1,'Saravanampatti, Coimbatore, Tamil Nadu','Coimbatore','2026-12-16 23:37:49.029332','A luxury wedding hall with modern interiors and traditional architecture.','2015-06-15','Sri Lakshmi Royal Grand Mahal',1,'PENDING_APPROVAL','Ultra Luxury','2026-12-16 23:42:54.894334',3),(2,'Peelamedu, Coimbatore, Tamil Nadu','Coimbatore','2026-12-19 10:37:21.000000','Premium wedding venue with luxury interiors.','2016-05-10','Mangala Grand Palace',1,'APPROVED','Luxury','2026-12-19 10:37:21.000000',3),(3,'Perundurai, Erode, Tamil Nadu','Erode','2026-12-19 10:37:21.000000','Traditional hall suitable for family ceremonies.','2010-03-15','Ananda Thirumana Mandapam',2,'APPROVED','Traditional','2026-12-19 10:37:21.000000',1),(4,'Avinashi Road, Tiruppur, Tamil Nadu','Tiruppur','2026-12-19 10:37:21.000000','Compact hall for small family celebrations.','2019-07-20','Lotus Mini Hall',2,'APPROVED','Elegant','2026-12-19 10:37:21.000000',2),(5,'Anna Nagar, Chennai, Tamil Nadu','Chennai','2026-12-19 10:37:21.000000','Premium hotel banquet with modern facilities.','2018-02-12','Royal Orchid Banquet',3,'PENDING_APPROVAL','Luxury','2026-12-19 10:37:21.000000',4),(6,'Thudiyalur, Coimbatore, Tamil Nadu','Coimbatore','2026-12-19 10:37:21.000000','Open-air venue for outdoor celebrations.','2020-06-18','Green Valley Lawn',1,'APPROVED','Modern','2026-12-19 10:37:21.000000',5),(7,'Fern Hill, Ooty, Tamil Nadu','Ooty','2026-12-19 10:37:21.000000','Scenic resort for destination weddings.','2017-04-25','Misty Hills Resort',4,'UNDER_MAINTENANCE','Luxury','2026-12-19 10:37:21.000000',6),(8,'Thindal, Erode, Tamil Nadu','Erode','2026-12-19 10:37:21.000000','Private luxury space for intimate celebrations.','2021-09-10','Jasmine Private Villa',2,'APPROVED','Elegant','2026-12-19 10:37:21.000000',7),(9,'Fairlands, Salem, Tamil Nadu','Salem','2026-12-19 10:37:21.000000','Affordable hall for traditional functions.','2008-01-15','Sri Murugan Community Hall',5,'INACTIVE','Simple','2026-12-19 10:37:21.000000',8),(10,'Velachery, Chennai, Tamil Nadu','Chennai','2026-12-19 10:37:21.000000','Modern rooftop venue for evening celebrations.','2022-11-05','Skyline Celebration Terrace',3,'PENDING_APPROVAL','Modern','2026-12-19 10:37:21.000000',9),(11,'KK Nagar, Madurai, Tamil Nadu','Madurai','2026-12-19 10:37:21.000000','Spacious convention centre for grand events.','2015-08-22','Emerald Convention Centre',5,'REJECTED','Ultra Luxury','2026-12-19 10:37:21.000000',10);
/*!40000 ALTER TABLE `venues` ENABLE KEYS */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-23  9:53:07
