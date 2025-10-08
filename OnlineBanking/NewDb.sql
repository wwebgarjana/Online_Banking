/*
SQLyog Enterprise Trial - MySQL GUI v8.12 
MySQL - 5.5.30 : Database - movedb
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/`movedb` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `movedb`;

/*Table structure for table `acc_details` */

DROP TABLE IF EXISTS `acc_details`;

CREATE TABLE `acc_details` (
  `acc_no` int(11) NOT NULL,
  `uname` varchar(255) DEFAULT NULL,
  `acc_type` varchar(255) DEFAULT NULL,
  `details` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`acc_no`),
  KEY `uname` (`uname`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `acc_details` */

insert  into `acc_details`(`acc_no`,`uname`,`acc_type`,`details`) values (92501,'nitin','CURRENT','pune'),(582908,'chandrakant','chandrakant','fdfd'),(8257482,'admin','CURRENT','erfesrf'),(8568134,'admin','SAVING','Deccan Branch '),(9876904,'chandrakant','SAVING','Abcd');

/*Table structure for table `admin_details` */

DROP TABLE IF EXISTS `admin_details`;

CREATE TABLE `admin_details` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `uname` varchar(255) DEFAULT NULL,
  `upass` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `admin_details` */

insert  into `admin_details`(`ID`,`uname`,`upass`) values (1,'admin','admin');

/*Table structure for table `blockedipstbl` */

DROP TABLE IF EXISTS `blockedipstbl`;

CREATE TABLE `blockedipstbl` (
  `ip` varchar(100) DEFAULT NULL,
  `date` datetime DEFAULT NULL,
  `turingtest` int(11) DEFAULT '0',
  `captchatest` int(11) DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

/*Data for the table `blockedipstbl` */

/*Table structure for table `logtbl` */

DROP TABLE IF EXISTS `logtbl`;

CREATE TABLE `logtbl` (
  `id` int(15) NOT NULL AUTO_INCREMENT,
  `ipaddress` varchar(40) DEFAULT NULL,
  `logdate` varchar(500) DEFAULT NULL,
  `logs` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=426 DEFAULT CHARSET=latin1;

/*Data for the table `logtbl` */

insert  into `logtbl`(`id`,`ipaddress`,`logdate`,`logs`) values (1,'0:0:0:0:0:0:0:1','2013-06-03 13:06:58','Anomalous Probe Traffic Found'),(401,'192.168.1.155','Wed Mar 12 12:03:38 IST 2014',' Blocked Due to DDOS attack '),(402,'192.168.1.155','Wed Mar 12 12:35:29 IST 2014',' Blocked Due to DDOS attack '),(403,'192.168.1.155','Wed Mar 12 12:50:56 IST 2014',' Blocked Due to DDOS attack '),(404,'192.168.1.155','Wed Mar 12 12:51:19 IST 2014',' Blocked Due to DDOS attack '),(405,'192.168.1.155','Wed Mar 12 12:55:33 IST 2014',' Blocked Due to DDOS attack '),(406,'192.168.1.155','Wed Mar 12 13:00:33 IST 2014',' Blocked Due to DDOS attack '),(407,'192.168.1.155','Wed Mar 12 13:06:29 IST 2014',' Blocked Due to DDOS attack '),(408,'192.168.1.155','Wed Mar 12 13:09:39 IST 2014',' Blocked Due to DDOS attack '),(409,'192.168.1.155','Wed Mar 12 13:10:12 IST 2014',' Blocked Due to DDOS attack '),(410,'0:0:0:0:0:0:0:1','Wed Mar 12 13:11:55 IST 2014',' Blocked Due to DDOS attack '),(411,'192.168.1.155','Wed Mar 12 13:13:44 IST 2014',' Blocked Due to DDOS attack '),(412,'192.168.1.204','Wed Mar 12 15:31:52 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(413,'192.168.1.204','Wed Mar 12 15:36:48 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(414,'192.168.1.204','Wed Mar 12 15:38:08 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(415,'192.168.1.204','Wed Mar 12 15:38:59 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(416,'192.168.1.204','Wed Mar 12 15:39:52 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(417,'192.168.1.204','Wed Mar 12 15:41:35 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(418,'192.168.1.155','Wed Mar 12 15:58:19 IST 2014',' Blocked Due to DDOS attack '),(419,'192.168.1.155','Wed Mar 12 16:02:07 IST 2014',''),(420,'192.168.1.155','Wed Mar 12 16:06:07 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # '),(421,'192.168.1.155','Thu Mar 13 15:50:06 IST 2014',' Blocked Due to DDOS attack '),(422,'192.168.1.204','Thu Mar 13 16:16:12 IST 2014',' Blocked Due to DDOS attack '),(423,'192.168.1.204','Thu Mar 13 16:18:57 IST 2014',' Blocked Due to DDOS attack '),(424,'192.168.1.155','Thu Mar 13 16:21:25 IST 2014',' Blocked Due to DDOS attack '),(425,'192.168.1.155','Thu Mar 13 16:26:03 IST 2014',' # Anomalous Probe Traffic Found  #  # Anomalous DoS Traffic Found  # ');

/*Table structure for table `reqcounttbl` */

DROP TABLE IF EXISTS `reqcounttbl`;

CREATE TABLE `reqcounttbl` (
  `IP` varchar(100) DEFAULT NULL,
  `reqCount` varchar(100) DEFAULT NULL,
  `startdate` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

/*Data for the table `reqcounttbl` */

insert  into `reqcounttbl`(`IP`,`reqCount`,`startdate`) values ('0:0:0:0:0:0:0:1','37','2014-03-13 15:15:29'),('192.168.1.204','14','2014-03-13 16:21:58'),('192.168.1.155','10','2014-03-13 16:22:44');

/*Table structure for table `thersholdtbl` */

DROP TABLE IF EXISTS `thersholdtbl`;

CREATE TABLE `thersholdtbl` (
  `timeTH` varchar(100) DEFAULT NULL,
  `reqTH` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

/*Data for the table `thersholdtbl` */

insert  into `thersholdtbl`(`timeTH`,`reqTH`) values ('60','100');

/*Table structure for table `transfer` */

DROP TABLE IF EXISTS `transfer`;

CREATE TABLE `transfer` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `uname` varchar(255) DEFAULT NULL,
  `acc_no` int(11) DEFAULT NULL,
  `dest_acc` int(11) DEFAULT NULL,
  `amt` int(11) DEFAULT NULL,
  `details` varchar(255) DEFAULT NULL,
  `time1` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`ID`),
  KEY `uname` (`uname`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `transfer` */

/*Table structure for table `tx_details` */

DROP TABLE IF EXISTS `tx_details`;

CREATE TABLE `tx_details` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `uname` varchar(255) DEFAULT NULL,
  `acc_no` int(11) DEFAULT NULL,
  `operation` varchar(255) DEFAULT NULL,
  `amt` int(11) DEFAULT NULL,
  `balance` int(11) DEFAULT NULL,
  `time1` varchar(255) DEFAULT NULL,
  `isnew` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `uname` (`uname`)
) ENGINE=InnoDB AUTO_INCREMENT=41 DEFAULT CHARSET=utf8;

/*Data for the table `tx_details` */

insert  into `tx_details`(`id`,`uname`,`acc_no`,`operation`,`amt`,`balance`,`time1`,`isnew`) values (25,'chandrakant',582908,'DEPOSITE',100000,100000,'Tue Feb 04 11:41:00 IST 2014','NO'),(26,'chandrakant',582908,'DEPOSITE',20000,120000,'Tue Feb 04 11:45:44 IST 2014','NO'),(27,'chandrakant',582908,'WITHDRAW',30000,90000,'Tue Feb 04 11:45:54 IST 2014','NO'),(28,'chandrakant',582908,'WITHDRAW',10000,80000,'Tue Feb 04 11:47:00 IST 2014','NO'),(29,'chandrakant',582908,'DEPOSITE',20000,20000,'Wed Feb 05 11:07:38 IST 2014','NO'),(30,'chandrakant',582908,'DEPOSITE',30000,50000,'Wed Feb 05 11:07:45 IST 2014','NO'),(31,'chandrakant',582908,'DEPOSITE',70000,120000,'Wed Feb 05 11:07:51 IST 2014','NO'),(32,'chandrakant',582908,'DEPOSITE',5000,125000,'Wed Feb 05 11:07:58 IST 2014','NO'),(33,'chandrakant',582908,'WITHDRAW',90000,35000,'Wed Feb 05 11:08:22 IST 2014','NO'),(34,'chandrakant',582908,'DEPOSITE',40000,75000,'Wed Feb 05 11:08:27 IST 2014','NO'),(35,'chandrakant',582908,'DEPOSITE',20000,95000,'Wed Feb 05 11:08:32 IST 2014','NO'),(36,'chandrakant',582908,'DEPOSITE',7000,102000,'Wed Feb 05 11:08:37 IST 2014','NO'),(37,'chandrakant',582908,'DEPOSITE',400,102400,'Wed Feb 05 11:08:41 IST 2014','NO'),(38,'admin',8568134,'WITHDRAW',1000,0,'Wed Feb 05 11:46:07 IST 2014','YES'),(39,'chandrakant',9876904,'DEPOSITE',4000,4000,'Sat Feb 08 17:18:56 IST 2014','YES'),(40,'chandrakant',582908,'WITHDRAW',8,102392,'Mon Feb 10 16:08:15 IST 2014','NO');

/*Table structure for table `user_details` */

DROP TABLE IF EXISTS `user_details`;

CREATE TABLE `user_details` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `uname` varchar(255) DEFAULT NULL,
  `upass` varchar(255) DEFAULT NULL,
  `sec_question` varchar(255) DEFAULT NULL,
  `answer` varchar(255) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `mobile` varchar(255) DEFAULT NULL,
  `faildate` varchar(100) DEFAULT NULL,
  `failcount` int(10) DEFAULT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8;

/*Data for the table `user_details` */

insert  into `user_details`(`ID`,`uname`,`upass`,`sec_question`,`answer`,`address`,`email`,`mobile`,`faildate`,`failcount`) values (5,'Chandrakant','chandrakant','Your Car Number','abc','Karvenagar','mhaske.chandrakant45@gmail.com','9763985569','2014-02-21',0),(7,'nitin','nitin','Your First School Name','nmv','pune','nitin@gmail.com','1245125632','2014-02-22',3);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
