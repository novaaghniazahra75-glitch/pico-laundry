-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: pico_laundry
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `admin` (
  `id_admin` varchar(10) NOT NULL,
  `nama_admin` varchar(100) NOT NULL,
  `no_hp` varchar(15) NOT NULL,
  `alamat` text NOT NULL,
  `status` enum('T','H') NOT NULL,
  PRIMARY KEY (`id_admin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES ('ADM01','Zulaikha','0875479967568','Kramatsari Gg.8','T'),('ADM02','Mustika','085854336779','Jalan Perintis Kemerdekaan','T'),('ADM03','Nurjanah','079648338484','Kramatsari','T'),('ADM04','Siti','086958558486','Jalan Patriot','T'),('ADM05','Jule','098765438765','Pekalongan','T'),('ADM06','Supriyanti','0987654567','Pekalongan','T');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detail_transaksi`
--

DROP TABLE IF EXISTS `detail_transaksi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `detail_transaksi` (
  `id_detail` varchar(10) NOT NULL,
  `id_transaksi` varchar(10) NOT NULL,
  `id_paket` varchar(10) NOT NULL,
  `jumlah` decimal(5,2) NOT NULL,
  `harga` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_detail`),
  KEY `idx_transaksi` (`id_transaksi`),
  KEY `idx_paket` (`id_paket`),
  CONSTRAINT `detail_transaksi_ibfk_1` FOREIGN KEY (`id_transaksi`) REFERENCES `transaksi` (`id_transaksi`),
  CONSTRAINT `detail_transaksi_ibfk_2` FOREIGN KEY (`id_paket`) REFERENCES `master_paket` (`id_paket`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detail_transaksi`
--

LOCK TABLES `detail_transaksi` WRITE;
/*!40000 ALTER TABLE `detail_transaksi` DISABLE KEYS */;
INSERT INTO `detail_transaksi` VALUES ('DT001','TRX001','CS01',3.00,10000.00,30000.00),('DT002','TRX002','cs01',4.00,10000.00,40000.00),('DT003','TRX003','ST02',4.00,6500.00,26000.00),('DT004','TRX004','ST03',7.00,6000.00,42000.00),('DT005','TRX005','BB01',7.00,25000.00,175000.00),('DT006','TRX005','BC01',1.00,35000.00,35000.00),('DT007','TRX006','CL03',7.00,6000.00,42000.00),('DT008','TRX006','CS01',3.00,10000.00,30000.00),('DT009','TRX007','CL01',4.00,8500.00,34000.00),('DT010','TRX007','CS03',2.00,7000.00,21000.00),('DT011','TRX008','CS03',10.00,7000.00,70000.00),('DT012','TRX009','CS03',1.00,7000.00,21000.00),('DT013','TRX009','ST01',4.00,7500.00,30000.00),('DT014','TRX010','JS01',1.00,35000.00,35000.00),('DT015','TRX011','ST01',3.00,7500.00,22500.00),('DT016','TRX011','BB01',4.00,25000.00,100000.00),('DT017','TRX012','CKP01',3.00,7000.00,21000.00),('DT018','TRX013','CKP01',5.00,7000.00,35000.00),('DT019','TRX013','CS03',6.00,7000.00,42000.00),('DT020','TRX014','BB01',2.00,25000.00,50000.00),('DT021','TRX015','GD01',7.00,10000.00,70000.00),('DT022','TRX016','BC01',1.00,35000.00,35000.00),('DT023','TRX016','BB01',3.00,25000.00,75000.00),('DT024','TRX017','BC01',3.00,35000.00,105000.00),('DT025','TRX018','CL03',5.00,6000.00,30000.00),('DT026','TRX018','GD01',5.00,10000.00,50000.00),('DT027','TRX019','SP01',3.00,12000.00,36000.00),('DT028','TRX020','ST03',10.00,6000.00,60000.00),('DT029','TRX020','BC01',1.00,35000.00,35000.00),('DT030','TRX020','BB01',10.00,25000.00,250000.00),('DT031','TRX021','CS03',15.00,7000.00,105000.00),('DT032','TRX021','GD01',5.00,10000.00,50000.00),('DT033','TRX022','ST03',5.00,6000.00,30000.00),('DT034','TRX022','JS01',1.00,35000.00,35000.00),('DT035','TRX023','BK01',2.00,10000.00,20000.00),('DT036','TRX023','CS03',4.00,7000.00,28000.00),('DT037','TRX024','ST03',2.00,6000.00,18000.00),('DT038','TRX025','ST03',3.00,6000.00,18000.00),('DT039','TRX026','ST03',3.00,6000.00,18000.00),('DT040','TRX027','CKBY01',1.00,50000.00,50000.00),('DT041','TRX029','CT01',3.00,30000.00,90000.00),('DT042','TRX030','CT01',2.00,25000.00,50000.00);
/*!40000 ALTER TABLE `detail_transaksi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `master_paket`
--

DROP TABLE IF EXISTS `master_paket`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `master_paket` (
  `id_paket` varchar(10) NOT NULL,
  `nama_paket` varchar(100) NOT NULL,
  `harga` decimal(10,2) NOT NULL,
  `satuan` enum('Kg','Pcs','Biji') NOT NULL,
  `status` enum('T','H') NOT NULL,
  `lama_hari` int(2) NOT NULL,
  PRIMARY KEY (`id_paket`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `master_paket`
--

LOCK TABLES `master_paket` WRITE;
/*!40000 ALTER TABLE `master_paket` DISABLE KEYS */;
INSERT INTO `master_paket` VALUES ('BB01','Boneka Besar',25000.00,'Biji','T',3),('BC01','Bed Cover',35000.00,'Pcs','T',3),('BK01','Boneka Kecil',10000.00,'Biji','T',3),('CK01','Cuci Karpet',50000.00,'Pcs','T',3),('CKBY01','Cuci Kebaya',50000.00,'Pcs','T',3),('CKK01','Cuci Kaos Kaki',2000.00,'Pcs','H',2),('CKP01','Cuci Kerudung Pashmina ',6500.00,'Pcs','H',3),('CKPU01','Cuci Kemeja Putih01',15000.00,'Pcs','H',2),('CL01','Cuci lipat 1 hari',8500.00,'Kg','T',1),('CL02','Cuci lipat 2 hari',6500.00,'Kg','T',2),('CL03','Cuci lipat 3 hari',6000.00,'Kg','T',3),('CS01','Cuci setrika 1 hari',10000.00,'Kg','T',1),('CS02','Cuci setrika 2 hari',8000.00,'Kg','T',2),('CS03','Cuci setrika 3 hari',7000.00,'Kg','T',3),('CT01','Cuci Tas',30000.00,'Pcs','T',3),('GD01','Gorden',10000.00,'Pcs','T',3),('JS01','Jas 1 hari',35000.00,'Pcs','T',1),('JS02','Jas 2 hari',30000.00,'Pcs','T',2),('JS03','Jas 3 hari',25000.00,'Pcs','T',3),('SP01','Seprei',12000.00,'Pcs','T',3),('SP02','Selimut',13000.00,'Pcs','T',3),('ST01','Setrika 1 hari',7500.00,'Kg','T',1),('ST02','Setrika 2 hari',6500.00,'Kg','T',2),('ST03','Setrika 3 hari',6000.00,'Kg','T',3);
/*!40000 ALTER TABLE `master_paket` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `master_pelanggan`
--

DROP TABLE IF EXISTS `master_pelanggan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `master_pelanggan` (
  `id_pelanggan` varchar(10) NOT NULL,
  `nama_pelanggan` varchar(100) NOT NULL,
  `no_hp` varchar(15) NOT NULL,
  `alamat` text NOT NULL,
  PRIMARY KEY (`id_pelanggan`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `master_pelanggan`
--

LOCK TABLES `master_pelanggan` WRITE;
/*!40000 ALTER TABLE `master_pelanggan` DISABLE KEYS */;
INSERT INTO `master_pelanggan` VALUES ('001','nova','09875676978585','pkl'),('002','nia','976546770','pkl'),('003','Hani','098754','Pkl'),('004','marita','0876457585575','btg'),('005','Aisha','088675470796','Batang'),('006','Bela','089765791259','Pekalongan'),('007','Fadiln Jaidi','086786553078','Kramatsari'),('008','Tristan','98574593690364','Jalan Diponegoro'),('009','Fitri Hasanah','089758564438','Jl. Bandung'),('010','Mosses','085876614385','Pekalongan'),('011','Anna','086953663518','Jalan Kemerdekaan'),('012','Mohan','08976586367587','Jalan Bandung'),('013','Aqeela','0985953387539','Jalan Manunggal'),('014','Agus','086948448596','Jalan Patriot'),('015','Halimah','089796548689','Jalan Manunggal'),('016','Zora','7654322890','Pekalongan'),('017','Bassam','0987654321','Pekalongan');
/*!40000 ALTER TABLE `master_pelanggan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `transaksi`
--

DROP TABLE IF EXISTS `transaksi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `transaksi` (
  `id_transaksi` varchar(10) NOT NULL,
  `tanggal_masuk` date NOT NULL,
  `tanggal_selesai` date NOT NULL,
  `id_pelanggan` varchar(10) NOT NULL,
  `total` decimal(10,2) NOT NULL,
  `status_bayar` enum('Lunas','Belum Lunas') NOT NULL,
  `id_admin` varchar(10) NOT NULL,
  PRIMARY KEY (`id_transaksi`),
  KEY `idx_pelanggan` (`id_pelanggan`),
  KEY `idx_admin` (`id_admin`),
  CONSTRAINT `transaksi_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `master_pelanggan` (`id_pelanggan`),
  CONSTRAINT `transaksi_ibfk_2` FOREIGN KEY (`id_admin`) REFERENCES `admin` (`id_admin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transaksi`
--

LOCK TABLES `transaksi` WRITE;
/*!40000 ALTER TABLE `transaksi` DISABLE KEYS */;
INSERT INTO `transaksi` VALUES ('TRX001','2026-07-10','2026-07-13','001',30000.00,'Lunas','ADM01'),('TRX002','2026-07-10','2026-07-11','002',40000.00,'Lunas','ADM01'),('TRX003','2026-07-10','2026-07-12','003',26000.00,'Lunas','ADM01'),('TRX004','2026-07-10','2026-07-13','004',42000.00,'Lunas','ADM01'),('TRX005','2026-07-10','2026-07-13','001',210000.00,'Lunas','ADM01'),('TRX006','2026-07-12','2026-07-15','005',72000.00,'Lunas','ADM01'),('TRX007','2026-07-12','2026-07-15','004',55000.00,'Lunas','ADM01'),('TRX008','2026-07-13','2026-07-16','006',70000.00,'Lunas','ADM01'),('TRX009','2026-07-13','2026-07-16','006',51000.00,'Lunas','ADM01'),('TRX010','2026-07-13','2026-07-14','007',35000.00,'Lunas','ADM01'),('TRX011','2026-07-13','2026-07-16','008',122500.00,'Lunas','ADM01'),('TRX012','2026-07-13','2026-07-16','001',21000.00,'Lunas','ADM01'),('TRX013','2026-07-13','2026-07-16','002',77000.00,'Lunas','ADM01'),('TRX014','2026-07-13','2026-07-16','001',50000.00,'Lunas','ADM01'),('TRX015','2026-07-14','2026-07-17','006',70000.00,'Lunas','ADM01'),('TRX016','2026-07-14','2026-07-17','009',110000.00,'Lunas','ADM01'),('TRX017','2026-07-14','2026-07-17','005',105000.00,'Lunas','ADM01'),('TRX018','2026-07-14','2026-07-17','010',80000.00,'Lunas','ADM01'),('TRX019','2026-07-14','2026-07-17','007',36000.00,'Lunas','ADM01'),('TRX020','2026-08-01','2026-08-04','008',345000.00,'Lunas','ADM02'),('TRX021','2026-08-02','2026-08-05','011',30000.00,'Lunas','ADM02'),('TRX022','2026-08-02','2026-08-05','012',35000.00,'Lunas','ADM02'),('TRX023','2026-08-02','2026-08-05','013',48000.00,'Lunas','ADM02'),('TRX024','2026-08-03','2026-08-06','012',18000.00,'Lunas','ADM01'),('TRX025','2026-08-03','2026-08-06','012',18000.00,'Lunas','ADM03'),('TRX026','2026-08-04','2026-08-07','010',18000.00,'Lunas','ADM02'),('TRX027','2026-08-04','2026-08-07','014',50000.00,'Lunas','ADM01'),('TRX028','2026-08-04','2026-08-07','013',18000.00,'Lunas','ADM01'),('TRX029','2026-08-04','2026-08-07','016',90000.00,'Lunas','ADM05'),('TRX030','2026-08-04','2026-08-07','001',50000.00,'Lunas','ADM04');
/*!40000 ALTER TABLE `transaksi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-16 21:06:22
