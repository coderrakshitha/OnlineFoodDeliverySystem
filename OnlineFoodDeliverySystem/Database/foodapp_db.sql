-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: food_app
-- ------------------------------------------------------
-- Server version	8.4.4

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
-- Table structure for table `cart`
--

DROP TABLE IF EXISTS `cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart` (
  `cart_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `menu_id` int NOT NULL,
  `quantity` int NOT NULL DEFAULT '1',
  `added_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`cart_id`),
  KEY `fk_cart_user` (`user_id`),
  KEY `fk_cart_menu` (`menu_id`),
  CONSTRAINT `fk_cart_menu` FOREIGN KEY (`menu_id`) REFERENCES `menu` (`menu_id`),
  CONSTRAINT `fk_cart_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart`
--

LOCK TABLES `cart` WRITE;
/*!40000 ALTER TABLE `cart` DISABLE KEYS */;
/*!40000 ALTER TABLE `cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu` (
  `menu_id` int NOT NULL AUTO_INCREMENT,
  `restaurant_id` int NOT NULL,
  `menu_name` varchar(100) NOT NULL,
  `ratings` decimal(2,1) DEFAULT '0.0',
  `description` text,
  `image_url` varchar(500) DEFAULT NULL,
  `price` int DEFAULT NULL,
  PRIMARY KEY (`menu_id`),
  KEY `fk_menu_restaurant` (`restaurant_id`),
  CONSTRAINT `fk_menu_restaurant` FOREIGN KEY (`restaurant_id`) REFERENCES `restaurants` (`restaurant_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=55 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,1,'Masala Dosa',4.8,'Crispy dosa served with chutney and sambar','images/menu/masaladosa.jpg',120),(2,1,'Plain Dosa',4.5,'Traditional South Indian dosa','images/menu/plaindosa.jpg',80),(3,1,'Idli Vada',4.7,'Soft idli with crispy vada','images/menu/idlivada.jpg',100),(4,1,'Pongal',4.4,'South Indian rice and lentil dish','images/menu/pongal.jpg',90),(5,1,'Poori Sagu',4.6,'Poori served with potato curry','images/menu/purisagu.jpg',90),(6,1,'Filter Coffee',4.9,'Authentic South Indian filter coffee','images/menu/filtercoffe.jpg',80),(7,2,'Veg Burger',4.3,'Classic vegetable burger','images/menu/vegburger.jpg',150),(8,2,'Chicken Burger',4.7,'Grilled chicken burger','images/menu/chikenburger.jpg',170),(9,2,'Cheese Burger',4.8,'Burger loaded with cheese','images/menu/cheesburger.jpg',180),(10,2,'French Fries',4.4,'Crispy golden fries','images/menu/frenchfreis.jpg',120),(11,2,'Chicken Nuggets',4.6,'Crunchy chicken nuggets','images/menu/chikennuggets.jpg',160),(12,2,'Cold Coffee',4.5,'Refreshing chilled coffee','images/menu/coldcoffe.jpg',130),(13,3,'Margherita Pizza',4.7,'Classic cheese pizza','images/menu/Margherita Pizza.jpg',280),(14,3,'Farmhouse Pizza',4.8,'Loaded vegetable pizza','images/menu/FarmhousePizza.jpg',320),(15,3,'Paneer Pizza',4.6,'Paneer topped pizza','images/menu/PaneerPizza.jpg',280),(16,3,'Chicken Pizza',4.9,'Chicken loaded pizza','images/menu/ChickenPizza.jpg',300),(17,3,'Garlic Bread',4.5,'Cheesy garlic bread','images/menu/GarlicBread.jpg',140),(18,3,'Mojito',4.3,'Refreshing mint mojito','images/menu/Mojito.jpg',120),(19,4,'Veg Hakka Noodles',4.5,'Noodles with vegetables','images/menu/VegHakkaNoodles.jpg',180),(20,4,'Chicken Noodles',4.7,'Chicken hakka noodles','images/menu/ChickenNoodles.jpg',200),(21,4,'Veg Fried Rice',4.4,'Chinese veg fried rice','images/menu/VegFriedRice.jpg',170),(22,4,'Chicken Fried Rice',4.8,'Chicken fried rice','images/menu/ChickenFriedRice.jpg',220),(23,4,'Spring Rolls',4.6,'Crispy spring rolls','images/menu/SpringRolls.jpg',150),(24,4,'Manchurian',4.7,'Veg manchurian gravy','images/menu/Manchurian.jpg',180),(25,5,'Chicken Biryani',4.9,'Hyderabadi chicken biryani','images/menu/ChickenBiryani.jpg',250),(26,5,'Mutton Biryani',4.8,'Traditional mutton biryani','images/menu/MuttonBiryani.jpg',320),(27,5,'Veg Biryani',4.4,'Vegetable dum biryani','images/menu/VegBiryani.jpg',180),(28,5,'Chicken Kebab',4.7,'Grilled chicken kebab','images/menu/ChickenKebab.jpg',240),(29,5,'Mutton Kebab',4.8,'Spicy mutton kebab','images/menu/MuttonKebab.jpg',300),(30,5,'Double Ka Meetha',4.5,'Traditional Hyderabadi dessert','images/menu/DoubleKaMeetha.jpg',140),(31,6,'Cappuccino',4.8,'Freshly brewed cappuccino','images/menu/Cappuccino.jpg',150),(32,6,'Latte',4.7,'Creamy latte coffee','images/menu/Latte.jpg',140),(33,6,'Espresso',4.6,'Strong espresso shot','images/menu/Espresso.jpg',120),(34,6,'Chocolate Brownie',4.9,'Warm chocolate brownie','images/menu/ChocolateBrownie.jpg',140),(35,6,'Blueberry Muffin',4.5,'Soft blueberry muffin','images/menu/BlueberryMuffin.jpg',120),(36,6,'Club Sandwich',4.4,'Veg club sandwich','images/menu/ClubSandwich.jpg',180),(37,7,'Butter Chicken',4.9,'Creamy butter chicken curry','images/menu/ButterChicken.jpg',280),(38,7,'Paneer Butter Masala',4.7,'Rich paneer curry','images/menu/PaneerButterMasala.jpg',260),(39,7,'Dal Makhani',4.6,'Punjabi lentil curry','images/menu/DalMakhani.jpg',220),(40,7,'Butter Naan',4.8,'Soft butter naan','images/menu/ButterNaan.jpg',80),(41,7,'Tandoori Roti',4.4,'Traditional tandoori roti','images/menu/TandooriRoti.jpg',100),(42,7,'Lassi',4.5,'Sweet Punjabi lassi','images/menu/Lassi.jpg',80),(43,8,'Chicken Roll',4.7,'Spicy chicken roll','images/menu/ChickenRoll.jpg',120),(44,8,'Egg Roll',4.5,'Egg stuffed roll','images/menu/EggRoll.jpg',110),(45,8,'Paneer Roll',4.6,'Paneer wrap roll','images/menu/Paneerroll.jpg',130),(46,8,'Veg Wrap',4.3,'Fresh vegetable wrap','images/menu/VegWrap.jpg',140),(47,8,'Chicken Shawarma',4.8,'Middle eastern shawarma','images/menu/ChickenShawarma.jpg',180),(48,8,'French Fries',4.2,'Crispy fries','images/menu/french2.jpg',120),(49,9,'Chocolate Cake',4.9,'Rich chocolate cake','images/menu/ChocolateCake.jpg',320),(50,9,'Vanilla Cake',4.6,'Classic vanilla cake','images/menu/VanillaCake.jpg',300),(51,9,'Black Forest Cake',4.8,'Black forest pastry','images/menu/BlackForestCake.jpg',350),(52,9,'Vanilla Ice Cream',4.5,'Creamy vanilla ice cream','images/menu/VanillaIceCream.jpg',90),(53,9,'Chocolate Ice Cream',4.7,'Chocolate flavored ice cream','images/menu/ChocolateIceCream.jpg',100),(54,9,'Gulab Jamun',4.8,'Traditional Indian sweet','images/menu/GulabJamun.jpg',90);
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `order_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  `menu_id` int DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `total_price` double DEFAULT NULL,
  `ordered_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `restaurants`
--

DROP TABLE IF EXISTS `restaurants`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `restaurants` (
  `restaurant_id` int NOT NULL AUTO_INCREMENT,
  `restaurant_name` varchar(100) NOT NULL,
  `description` text,
  `cuisine_type` varchar(100) DEFAULT NULL,
  `rating` decimal(2,1) DEFAULT NULL,
  `delivery_time` varchar(20) DEFAULT NULL,
  `price_for_two` int DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `city` varchar(50) DEFAULT NULL,
  `contact_number` varchar(15) DEFAULT NULL,
  `opening_time` time DEFAULT NULL,
  `closing_time` time DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT '1',
  PRIMARY KEY (`restaurant_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `restaurants`
--

LOCK TABLES `restaurants` WRITE;
/*!40000 ALTER TABLE `restaurants` DISABLE KEYS */;
INSERT INTO `restaurants` VALUES (1,'Spice Garden','Authentic South Indian meals, dosa, idli and filter coffee.','South Indian',4.5,'25-30 mins',400,'MG Road','Bangalore','9876543210','07:00:00','23:00:00','https://images.unsplash.com/photo-1589302168068-964664d93dc0?w=800',1),(2,'Burger Hub','Delicious burgers, fries, wraps and refreshing beverages.','Fast Food',4.3,'20-25 mins',500,'Indiranagar','Bangalore','9876543211','10:00:00','23:59:00','https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=800',1),(3,'Pizza Palace','Wood-fired pizzas with premium toppings and cheese.','Italian',4.6,'30-35 mins',700,'Koramangala','Bangalore','9876543212','11:00:00','23:30:00','https://images.unsplash.com/photo-1513104890138-7c749659a591?w=800',1),(4,'Chinese Wok','Authentic Chinese noodles, fried rice and starters.','Chinese',4.2,'25-35 mins',600,'BTM Layout','Bangalore','9876543213','10:30:00','23:00:00','https://images.unsplash.com/photo-1585032226651-759b368d7246?w=800',1),(5,'Biryani House','Hyderabadi dum biryani with flavorful spices and kebabs.','Biryani',4.7,'30-40 mins',800,'Jayanagar','Bangalore','9876543214','11:00:00','23:59:00','https://images.unsplash.com/photo-1633945274405-b6c8069047b0?w=800',1),(6,'Cafe Delight','Fresh coffee, sandwiches, pastries and desserts.','Cafe',4.4,'15-20 mins',450,'Whitefield','Bangalore','9876543215','08:00:00','22:00:00','https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=800',1),(7,'Punjabi Dhaba','Traditional Punjabi curries, naan and tandoori dishes.','North Indian',4.5,'30-35 mins',650,'Rajajinagar','Bangalore','9876543216','11:00:00','23:00:00','https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=800',1),(8,'Rolls And Wraps','Kathi rolls, wraps and quick evening snacks.','Street Food',4.1,'20-25 mins',350,'Marathahalli','Bangalore','9876543217','10:00:00','23:00:00','https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800',1),(9,'Sweet Treats','Cakes, pastries, ice creams and traditional sweets.','Desserts',4.8,'15-25 mins',300,'HSR Layout','Bangalore','9876543218','09:00:00','22:00:00','https://images.unsplash.com/photo-1551024601-bec78aea704b?w=800',1);
/*!40000 ALTER TABLE `restaurants` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `user_name` varchar(45) DEFAULT NULL,
  `password` varchar(45) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  `address` varchar(45) DEFAULT NULL,
  `roll` enum('customer','admin') DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `last_login_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'rakshitha','rakshitha@123','rakshitha@gmail.com','btm','customer','2026-06-19 10:44:57','2026-06-19 10:44:57'),(2,'Rakshitha K N','rakshitha@456','rakshitha@gmail.com','BTM','customer','2026-06-21 12:30:08','2026-06-21 12:30:08'),(3,'Rakshitha.K.N','rakshitha@456','rakshitha@gmail.com','BTM','customer','2026-06-21 12:44:53','2026-06-21 12:44:54');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-21 20:49:01
