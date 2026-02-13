-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: sport
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `sport`
--

/*!40000 DROP DATABASE IF EXISTS `sport`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `sport` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `sport`;

--
-- Table structure for table `changguanleixing`
--

DROP TABLE IF EXISTS `changguanleixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changguanleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `changguanleixing` varchar(200) NOT NULL COMMENT '场馆类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `changguanleixing` (`changguanleixing`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356872807 DEFAULT CHARSET=utf8 COMMENT='场馆类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changguanleixing`
--

LOCK TABLES `changguanleixing` WRITE;
/*!40000 ALTER TABLE `changguanleixing` DISABLE KEYS */;
INSERT INTO `changguanleixing` VALUES (171,'2025-12-28 08:45:10','场馆类型1'),(172,'2025-12-28 08:45:10','场馆类型2'),(173,'2025-12-28 08:45:10','场馆类型3'),(174,'2025-12-28 08:45:10','场馆类型4'),(175,'2025-12-28 08:45:10','场馆类型5'),(176,'2025-12-28 08:45:10','场馆类型6'),(1711356872806,'2025-12-28 08:54:32','跑步');
/*!40000 ALTER TABLE `changguanleixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'swiper1','file/swiperPicture1.jpg'),(2,'swiper2','file/1711356597601.png'),(3,'swiper3','file/swiperPicture3.jpg');
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussyundongchangguan`
--

DROP TABLE IF EXISTS `discussyundongchangguan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussyundongchangguan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COMMENT '头像',
  `nickname` varchar(200) DEFAULT NULL COMMENT '用户名',
  `content` longtext NOT NULL COMMENT '评论内容',
  `reply` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='运动场馆评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussyundongchangguan`
--

LOCK TABLES `discussyundongchangguan` WRITE;
/*!40000 ALTER TABLE `discussyundongchangguan` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussyundongchangguan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiangpaibang`
--

DROP TABLE IF EXISTS `jiangpaibang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiangpaibang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `cansaiduiwu` varchar(200) DEFAULT NULL COMMENT '参赛队伍/国家',
  `jinpai` int(11) DEFAULT NULL COMMENT '金牌',
  `yinpai` int(11) DEFAULT NULL COMMENT '银牌',
  `tongpai` int(11) DEFAULT NULL COMMENT '铜牌',
  `zongshu` double DEFAULT NULL COMMENT '总数',
  `zongpaiming` int(11) DEFAULT NULL COMMENT '总排名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356659335 DEFAULT CHARSET=utf8 COMMENT='奖牌榜';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiangpaibang`
--

LOCK TABLES `jiangpaibang` WRITE;
/*!40000 ALTER TABLE `jiangpaibang` DISABLE KEYS */;
INSERT INTO `jiangpaibang` VALUES (101,'2025-12-28 08:45:10','参赛队伍/国家1',1,1,1,1,1),(102,'2025-12-28 08:45:10','参赛队伍/国家2',2,2,2,2,2),(103,'2025-12-28 08:45:10','参赛队伍/国家3',3,3,3,3,3),(104,'2025-12-28 08:45:10','参赛队伍/国家4',4,4,4,4,4),(105,'2025-12-28 08:45:10','参赛队伍/国家5',5,5,5,5,5),(106,'2025-12-28 08:45:10','参赛队伍/国家6',6,6,6,6,6),(1711356659334,'2025-12-28 08:50:58','中国',12,20,30,62,1);
/*!40000 ALTER TABLE `jiangpaibang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menpiaogoumai`
--

DROP TABLE IF EXISTS `menpiaogoumai`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menpiaogoumai` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(200) NOT NULL COMMENT '赛事名称',
  `saishileixing` varchar(200) DEFAULT NULL COMMENT '赛事类型',
  `jubanriqi` date NOT NULL COMMENT '举办日期',
  `jubandidian` varchar(200) NOT NULL COMMENT '举办地点',
  `menpiaojiage` double DEFAULT NULL COMMENT '门票价格',
  `goumaishuliang` int(11) DEFAULT NULL COMMENT '购买数量',
  `zongjia` varchar(200) DEFAULT NULL COMMENT '总价',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `ispay` varchar(200) DEFAULT NULL COMMENT '是否支付',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `youjidizhi` varchar(200) DEFAULT NULL COMMENT '邮寄地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356977331 DEFAULT CHARSET=utf8 COMMENT='门票购买';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menpiaogoumai`
--

LOCK TABLES `menpiaogoumai` WRITE;
/*!40000 ALTER TABLE `menpiaogoumai` DISABLE KEYS */;
INSERT INTO `menpiaogoumai` VALUES (81,'2025-12-28 08:45:10','赛事名称1','赛事类型1','2025-12-28','举办地点1',1,1,'总价1','用户账号1','用户姓名1','未支付','19819881111','邮寄地址1'),(82,'2025-12-28 08:45:10','赛事名称2','赛事类型2','2025-12-28','举办地点2',2,2,'总价2','用户账号2','用户姓名2','未支付','19819881112','邮寄地址2'),(83,'2025-12-28 08:45:10','赛事名称3','赛事类型3','2025-12-28','举办地点3',3,3,'总价3','用户账号3','用户姓名3','未支付','19819881113','邮寄地址3'),(84,'2025-12-28 08:45:10','赛事名称4','赛事类型4','2025-12-28','举办地点4',4,4,'总价4','用户账号4','用户姓名4','未支付','19819881114','邮寄地址4'),(85,'2025-12-28 08:45:10','赛事名称5','赛事类型5','2025-12-28','举办地点5',5,5,'总价5','用户账号5','用户姓名5','未支付','19819881115','邮寄地址5'),(86,'2025-12-28 08:45:10','赛事名称6','赛事类型6','2025-12-28','举办地点6',6,6,'总价6','用户账号6','用户姓名6','未支付','19819881116','邮寄地址6'),(1711356977330,'2025-12-28 08:56:17','100米单人','游泳类','2025-12-28','场馆1',50,2,'100.00','11','小张','已支付','13512312312','地址');
/*!40000 ALTER TABLE `menpiaogoumai` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2025-12-28 08:45:10','[{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-form\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"轮播图\",\"menuJump\":\"列表\",\"tableName\":\"config\"}],\"fontClass\":\"icon-common36\",\"menu\":\"轮播图管理\",\"unicode\":\"&#xee9f;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"用户\",\"menuJump\":\"列表\",\"tableName\":\"yonghu\"}],\"fontClass\":\"icon-user6\",\"menu\":\"用户管理\",\"unicode\":\"&#xef9c;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-list\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"赛事类型\",\"menuJump\":\"列表\",\"tableName\":\"saishileixing\"},{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"赛事信息\",\"menuJump\":\"列表\",\"tableName\":\"saishixinxi\"},{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"门票购买\",\"menuJump\":\"列表\",\"tableName\":\"menpiaogoumai\"}],\"fontClass\":\"icon-common26\",\"menu\":\"赛事信息管理\",\"unicode\":\"&#xee2b;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"奖牌榜\",\"menuJump\":\"列表\",\"tableName\":\"jiangpaibang\"}],\"fontClass\":\"icon-common45\",\"menu\":\"奖牌榜管理\",\"unicode\":\"&#xef3b;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-taxi\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"赛事视频\",\"menuJump\":\"列表\",\"tableName\":\"saishishipin\"}],\"fontClass\":\"icon-common32\",\"menu\":\"赛事视频管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-newshot\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"友情链接\",\"menuJump\":\"列表\",\"tableName\":\"youqinglianjie\"}],\"fontClass\":\"icon-common13\",\"menu\":\"友情链接管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vipcard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"运动员类型\",\"menuJump\":\"列表\",\"tableName\":\"yundongyuanleixing\"},{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"运动员\",\"menuJump\":\"列表\",\"tableName\":\"yundongyuan\"}],\"fontClass\":\"icon-common32\",\"menu\":\"运动员管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-time\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"亚冬会\",\"menuJump\":\"列表\",\"tableName\":\"yadongwenhua\"}],\"fontClass\":\"icon-common46\",\"menu\":\"亚冬会管理\",\"unicode\":\"&#xef3d;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\"],\"menu\":\"运动场馆\",\"menuJump\":\"列表\",\"tableName\":\"yundongchangguan\"},{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"场馆类型\",\"menuJump\":\"列表\",\"tableName\":\"changguanleixing\"}],\"fontClass\":\"icon-common17\",\"menu\":\"运动场馆管理\",\"unicode\":\"&#xedfe;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"查看\",\"删除\",\"回复\"],\"menu\":\"留言板\",\"menuJump\":\"列表\",\"tableName\":\"messages\"}],\"fontClass\":\"icon-common30\",\"menu\":\"留言板管理\",\"unicode\":\"&#xee30;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"公告信息\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"fontClass\":\"icon-common24\",\"menu\":\"公告信息管理\",\"unicode\":\"&#xee07;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"查看\",\"购买\"],\"fontClass\":\"icon-common8\",\"menu\":\"赛事信息\",\"menuJump\":\"列表\",\"tableName\":\"saishixinxi\",\"unicode\":\"&#xedb6;\"}],\"fontClass\":\"icon-common8\",\"menu\":\"赛事信息管理\",\"unicode\":\"&#xedb6;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common16\",\"menu\":\"奖牌榜\",\"menuJump\":\"列表\",\"tableName\":\"jiangpaibang\",\"unicode\":\"&#xedfd;\"}],\"fontClass\":\"icon-common16\",\"menu\":\"奖牌榜管理\",\"unicode\":\"&#xedfd;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common18\",\"menu\":\"运动员\",\"menuJump\":\"列表\",\"tableName\":\"yundongyuan\",\"unicode\":\"&#xedff;\"}],\"fontClass\":\"icon-common18\",\"menu\":\"运动员管理\",\"unicode\":\"&#xedff;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common10\",\"menu\":\"亚冬会\",\"menuJump\":\"列表\",\"tableName\":\"yadongwenhua\",\"unicode\":\"&#xedd1;\"}],\"fontClass\":\"icon-common10\",\"menu\":\"亚冬会管理\",\"unicode\":\"&#xedd1;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-time\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common6\",\"menu\":\"公告信息\",\"menuJump\":\"列表\",\"tableName\":\"news\",\"unicode\":\"&#xedad;\"}],\"fontClass\":\"icon-common6\",\"menu\":\"新闻资讯管理\",\"unicode\":\"&#xedad;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"fontClass\":\"icon-common24\",\"menu\":\"留言板\",\"menuJump\":\"列表\",\"tableName\":\"messages\",\"unicode\":\"&#xee07;\"}],\"fontClass\":\"icon-common24\",\"menu\":\"留言板管理\",\"unicode\":\"&#xee07;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common42\",\"menu\":\"赛事视频\",\"menuJump\":\"列表\",\"tableName\":\"saishishipin\",\"unicode\":\"&#xef24;\"}],\"fontClass\":\"icon-common42\",\"menu\":\"赛事回顾管理\",\"unicode\":\"&#xef24;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common31\",\"menu\":\"运动场馆\",\"menuJump\":\"列表\",\"tableName\":\"yundongchangguan\",\"unicode\":\"&#xee48;\"}],\"fontClass\":\"icon-common31\",\"menu\":\"运动场馆管理\",\"unicode\":\"&#xee48;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common15\",\"menu\":\"友情链接\",\"menuJump\":\"列表\",\"tableName\":\"youqinglianjie\",\"unicode\":\"&#xedfc;\"}],\"fontClass\":\"icon-common15\",\"menu\":\"友情链接管理\",\"unicode\":\"&#xedfc;\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\",\"删除\",\"支付\"],\"menu\":\"门票购买\",\"menuJump\":\"列表\",\"tableName\":\"menpiaogoumai\"}],\"fontClass\":\"icon-common26\",\"menu\":\"赛事信息管理\",\"unicode\":\"&#xee2b;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-goods\",\"buttons\":[\"查看\"],\"menu\":\"我的收藏\",\"menuJump\":\"1\",\"tableName\":\"storeup\"}],\"fontClass\":\"icon-common7\",\"menu\":\"我的收藏管理\",\"unicode\":\"&#xedb4;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"查看\",\"购买\"],\"fontClass\":\"icon-common8\",\"menu\":\"赛事信息\",\"menuJump\":\"列表\",\"tableName\":\"saishixinxi\",\"unicode\":\"&#xedb6;\"}],\"fontClass\":\"icon-common8\",\"menu\":\"赛事信息管理\",\"unicode\":\"&#xedb6;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common16\",\"menu\":\"奖牌榜\",\"menuJump\":\"列表\",\"tableName\":\"jiangpaibang\",\"unicode\":\"&#xedfd;\"}],\"fontClass\":\"icon-common16\",\"menu\":\"奖牌榜管理\",\"unicode\":\"&#xedfd;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common18\",\"menu\":\"运动员\",\"menuJump\":\"列表\",\"tableName\":\"yundongyuan\",\"unicode\":\"&#xedff;\"}],\"fontClass\":\"icon-common18\",\"menu\":\"运动员管理\",\"unicode\":\"&#xedff;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common10\",\"menu\":\"亚冬会\",\"menuJump\":\"列表\",\"tableName\":\"yadongwenhua\",\"unicode\":\"&#xedd1;\"}],\"fontClass\":\"icon-common10\",\"menu\":\"亚冬会管理\",\"unicode\":\"&#xedd1;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-time\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common6\",\"menu\":\"公告信息\",\"menuJump\":\"列表\",\"tableName\":\"news\",\"unicode\":\"&#xedad;\"}],\"fontClass\":\"icon-common6\",\"menu\":\"新闻资讯管理\",\"unicode\":\"&#xedad;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"fontClass\":\"icon-common24\",\"menu\":\"留言板\",\"menuJump\":\"列表\",\"tableName\":\"messages\",\"unicode\":\"&#xee07;\"}],\"fontClass\":\"icon-common24\",\"menu\":\"留言板管理\",\"unicode\":\"&#xee07;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common42\",\"menu\":\"赛事视频\",\"menuJump\":\"列表\",\"tableName\":\"saishishipin\",\"unicode\":\"&#xef24;\"}],\"fontClass\":\"icon-common42\",\"menu\":\"赛事回顾管理\",\"unicode\":\"&#xef24;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common31\",\"menu\":\"运动场馆\",\"menuJump\":\"列表\",\"tableName\":\"yundongchangguan\",\"unicode\":\"&#xee48;\"}],\"fontClass\":\"icon-common31\",\"menu\":\"运动场馆管理\",\"unicode\":\"&#xee48;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common15\",\"menu\":\"友情链接\",\"menuJump\":\"列表\",\"tableName\":\"youqinglianjie\",\"unicode\":\"&#xedfc;\"}],\"fontClass\":\"icon-common15\",\"menu\":\"友情链接管理\",\"unicode\":\"&#xedfc;\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"用户\",\"tableName\":\"yonghu\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `messages`
--

DROP TABLE IF EXISTS `messages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `messages` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '留言人id',
  `username` varchar(200) DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext COMMENT '头像',
  `content` longtext NOT NULL COMMENT '留言内容',
  `cpicture` longtext COMMENT '留言图片',
  `reply` longtext COMMENT '回复内容',
  `rpicture` longtext COMMENT '回复图片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356959367 DEFAULT CHARSET=utf8 COMMENT='留言板';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `messages`
--

LOCK TABLES `messages` WRITE;
/*!40000 ALTER TABLE `messages` DISABLE KEYS */;
INSERT INTO `messages` VALUES (151,'2025-12-28 08:45:10',1,'用户名1','file/messagesAvatarurl1.jpg','留言内容1','file/messagesCpicture1.jpg','回复内容1','file/messagesRpicture1.jpg'),(152,'2025-12-28 08:45:10',2,'用户名2','file/messagesAvatarurl2.jpg','留言内容2','file/messagesCpicture2.jpg','回复内容2','file/messagesRpicture2.jpg'),(153,'2025-12-28 08:45:10',3,'用户名3','file/messagesAvatarurl3.jpg','留言内容3','file/messagesCpicture3.jpg','回复内容3','file/messagesRpicture3.jpg'),(154,'2025-12-28 08:45:10',4,'用户名4','file/messagesAvatarurl4.jpg','留言内容4','file/messagesCpicture4.jpg','回复内容4','file/messagesRpicture4.jpg'),(155,'2025-12-28 08:45:10',5,'用户名5','file/messagesAvatarurl5.jpg','留言内容5','file/messagesCpicture5.jpg','回复内容5','file/messagesRpicture5.jpg'),(156,'2025-12-28 08:45:10',6,'用户名6','file/messagesAvatarurl6.jpg','留言内容6','file/messagesCpicture6.jpg','回复内容6','file/messagesRpicture6.jpg'),(1711356959366,'2025-12-28 08:55:58',1711356562103,'11','file/1711356557499.jpeg','<p>这里留言</p>',NULL,'<p>回复</p>',NULL);
/*!40000 ALTER TABLE `messages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `introduction` longtext COMMENT '简介',
  `picture` longtext NOT NULL COMMENT '图片',
  `content` longtext NOT NULL COMMENT '内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356940606 DEFAULT CHARSET=utf8 COMMENT='公告信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (31,'2025-12-28 08:45:10','青花瓷','素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起','file/newsPicture1.jpg','素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起， 隔江千万里，在瓶底书前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起， 晕开了局，如传世的青花瓷自顾自美丽，你眼带笑意，色白花青的锦鲤跃然于碗底，临摹宋体落款时却惦记着你，你隐藏在窑烧里千年的秘密，极细腻犹如绣花针落地，帘外芭蕉惹骤雨门环惹铜绿，而我路过那江南小镇惹了你，在泼墨山水画里，你从墨色深处被隐去，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天色等烟雨 ，而我在等你，月色被打捞起， 晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起 ，晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意。'),(32,'2025-12-28 08:45:10','理想三旬','雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在','file/newsPicture2.jpg','雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在，青春又醉倒在，籍籍无名的怀，靠嬉笑来虚度，聚散得慷慨，辗转却去不到，对的站台，如果漂泊是成长，必经的路牌，你迷醒岁月中，那贫瘠的未来，像遗憾季节里，未结果的爱，弄脏了每一页诗，吻最疼痛的告白，而风声吹到这，已不需要释怀，就老去吧，孤独别醒来，渴望的离开只是无处停摆就歌唱吧，眼睛眯起来而热泪的崩坏，只是没抵达的存在，就甜蜜地忍耐，繁星润湿窗台，光影跳动着像在，困倦里说爱，再无谓的感慨，以为明白，梦倒塌的地方，今已爬满青苔。'),(33,'2025-12-28 08:45:10','七里香','窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠','file/newsPicture3.jpg','窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，雨下整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，你是我唯一想要的了解，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，那饱满的稻穗幸福了这个季节，而你的脸颊像田里熟透的番茄，你突然对我说七里香的名字很美，我此刻却只想亲吻你倔强的嘴，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，是我唯一想要的了解。'),(34,'2025-12-28 08:45:10','江南','风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸','file/newsPicture4.jpg','风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天 抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，相信爱一天抵过永远。在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂。'),(35,'2025-12-28 08:45:10','那些你很冒险的梦','当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落','file/newsPicture5.jpg','当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心有多执着就加倍心痛，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，我不想放手 你松开的左手，你爱的放纵 我白不回天空，我输了 累了，但你再也 不回头，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，你真的不懂 我的爱已降落。'),(36,'2025-12-28 08:45:10','孤勇者','都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望','file/newsPicture6.jpg','都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望，不肯哭一场，爱你破烂的衣裳，却敢堵命运的枪，爱你和我那么像，缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，他们说 要戒了你的狂，就像擦掉了污垢，他们说 要顺台阶而上，而代价是低头，那就让我 不可 乘风，你一样骄傲着 那种孤勇，谁说对弈平凡的不算英雄，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你破烂的衣裳 却敢堵命运的枪，爱你和我那么像 缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，你的斑驳 与众不同 与众不同，你的沉默 震耳欲聋 震耳欲聋，You Are The Hero，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你来自于蛮荒 一生不借谁的光，你将造你的城邦 在废墟之上，去吗 去啊 以最卑微的梦，战吗 战啊 以最孤高的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄。'),(1711356940605,'2025-12-28 08:55:40','公告','简介','file/1711356934129.jpg','<p>详情介绍</p>');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishileixing`
--

DROP TABLE IF EXISTS `saishileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishileixing` varchar(200) NOT NULL COMMENT '赛事类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `saishileixing` (`saishileixing`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356611859 DEFAULT CHARSET=utf8 COMMENT='赛事类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishileixing`
--

LOCK TABLES `saishileixing` WRITE;
/*!40000 ALTER TABLE `saishileixing` DISABLE KEYS */;
INSERT INTO `saishileixing` VALUES (51,'2025-12-28 08:45:10','赛事类型1'),(52,'2025-12-28 08:45:10','赛事类型2'),(53,'2025-12-28 08:45:10','赛事类型3'),(54,'2025-12-28 08:45:10','赛事类型4'),(55,'2025-12-28 08:45:10','赛事类型5'),(56,'2025-12-28 08:45:10','赛事类型6'),(1711356611858,'2025-12-28 08:50:11','游泳类');
/*!40000 ALTER TABLE `saishileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishishipin`
--

DROP TABLE IF EXISTS `saishishipin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishishipin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(200) DEFAULT NULL COMMENT '赛事名称',
  `saishileixing` varchar(200) DEFAULT NULL COMMENT '赛事类型',
  `tupian` longtext COMMENT '图片',
  `saishijianjie` longtext COMMENT '赛事简介',
  `saishishipin` longtext COMMENT '赛事视频',
  `saishixiangqing` longtext COMMENT '赛事详情',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356698749 DEFAULT CHARSET=utf8 COMMENT='赛事视频';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishishipin`
--

LOCK TABLES `saishishipin` WRITE;
/*!40000 ALTER TABLE `saishishipin` DISABLE KEYS */;
INSERT INTO `saishishipin` VALUES (91,'2025-12-28 08:45:10','赛事名称1','赛事类型1','file/saishishipinTupian1.jpg,file/saishishipinTupian2.jpg,file/saishishipinTupian3.jpg','赛事简介1','','赛事详情1','2025-12-28 16:45:10'),(92,'2025-12-28 08:45:10','赛事名称2','赛事类型2','file/saishishipinTupian2.jpg,file/saishishipinTupian3.jpg,file/saishishipinTupian4.jpg','赛事简介2','','赛事详情2','2025-12-28 16:45:10'),(93,'2025-12-28 08:45:10','赛事名称3','赛事类型3','file/saishishipinTupian3.jpg,file/saishishipinTupian4.jpg,file/saishishipinTupian5.jpg','赛事简介3','','赛事详情3','2025-12-28 16:45:10'),(94,'2025-12-28 08:45:10','赛事名称4','赛事类型4','file/saishishipinTupian4.jpg,file/saishishipinTupian5.jpg,file/saishishipinTupian6.jpg','赛事简介4','','赛事详情4','2025-12-28 16:45:10'),(95,'2025-12-28 08:45:10','赛事名称5','赛事类型5','file/saishishipinTupian5.jpg,file/saishishipinTupian6.jpg,file/saishishipinTupian7.jpg','赛事简介5','','赛事详情5','2025-12-28 16:45:10'),(96,'2025-12-28 08:45:10','赛事名称6','赛事类型6','file/saishishipinTupian6.jpg,file/saishishipinTupian7.jpg,file/saishishipinTupian8.jpg','赛事简介6','','赛事详情6','2025-12-28 16:45:10'),(1711356698748,'2025-12-28 08:51:37','跳远','赛事类型1','file/1711356676251.png','简介','file/1711356691350.mp4','<p>详情介绍</p>','2025-12-28 16:51:08');
/*!40000 ALTER TABLE `saishishipin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishixinxi`
--

DROP TABLE IF EXISTS `saishixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(200) NOT NULL COMMENT '赛事名称',
  `fengmian` longtext COMMENT '封面',
  `saishileixing` varchar(200) DEFAULT NULL COMMENT '赛事类型',
  `jubanriqi` date NOT NULL COMMENT '举办日期',
  `jinchangshijian` varchar(200) DEFAULT NULL COMMENT '进场时间',
  `jubandidian` varchar(200) NOT NULL COMMENT '举办地点',
  `piaojialeixing` varchar(200) DEFAULT NULL COMMENT '票价类型',
  `menpiaojiage` double DEFAULT NULL COMMENT '门票价格',
  `saishijianjie` longtext COMMENT '赛事简介',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `storeupnum` int(11) DEFAULT NULL COMMENT '收藏数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356643689 DEFAULT CHARSET=utf8 COMMENT='赛事信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishixinxi`
--

LOCK TABLES `saishixinxi` WRITE;
/*!40000 ALTER TABLE `saishixinxi` DISABLE KEYS */;
INSERT INTO `saishixinxi` VALUES (61,'2025-12-28 08:45:10','赛事名称1','file/saishixinxiFengmian1.jpg,file/saishixinxiFengmian2.jpg,file/saishixinxiFengmian3.jpg','赛事类型1','2025-12-28','进场时间1','举办地点1','成人票',1,'赛事简介1','2025-12-28 16:45:10',2),(62,'2025-12-28 08:45:10','赛事名称2','file/saishixinxiFengmian2.jpg,file/saishixinxiFengmian3.jpg,file/saishixinxiFengmian4.jpg','赛事类型2','2025-12-28','进场时间2','举办地点2','成人票',2,'赛事简介2','2025-12-28 16:45:10',2),(63,'2025-12-28 08:45:10','赛事名称3','file/saishixinxiFengmian3.jpg,file/saishixinxiFengmian4.jpg,file/saishixinxiFengmian5.jpg','赛事类型3','2025-12-28','进场时间3','举办地点3','成人票',3,'赛事简介3','2025-12-28 16:45:10',3),(64,'2025-12-28 08:45:10','赛事名称4','file/saishixinxiFengmian4.jpg,file/saishixinxiFengmian5.jpg,file/saishixinxiFengmian6.jpg','赛事类型4','2025-12-28','进场时间4','举办地点4','成人票',4,'赛事简介4','2025-12-28 16:45:10',4),(65,'2025-12-28 08:45:10','赛事名称5','file/saishixinxiFengmian5.jpg,file/saishixinxiFengmian6.jpg,file/saishixinxiFengmian7.jpg','赛事类型5','2025-12-28','进场时间5','举办地点5','成人票',5,'赛事简介5','2025-12-28 16:45:10',5),(66,'2025-12-28 08:45:10','赛事名称6','file/saishixinxiFengmian6.jpg,file/saishixinxiFengmian7.jpg,file/saishixinxiFengmian8.jpg','赛事类型6','2025-12-28','进场时间6','举办地点6','成人票',6,'赛事简介6','2025-12-28 16:45:10',6),(1711356643688,'2025-12-28 08:50:43','100米单人','file/1711356625796.png','游泳类','2025-12-28','8.10','场馆1','成人票',50,'<p>详情介绍</p>','2025-12-28 16:50:16',0);
/*!40000 ALTER TABLE `saishixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) DEFAULT NULL COMMENT 'refid',
  `tablename` varchar(200) DEFAULT NULL COMMENT '表名',
  `name` varchar(200) NOT NULL COMMENT '名称',
  `picture` longtext NOT NULL COMMENT '图片',
  `type` varchar(200) DEFAULT NULL COMMENT '类型(1:收藏,21:赞,22:踩,31:竞拍参与,41:关注)',
  `inteltype` varchar(200) DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711357001300 DEFAULT CHARSET=utf8 COMMENT='我的收藏';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (1711357001299,'2025-12-28 08:56:41',61,'saishixinxi','赛事名称1','file/saishixinxiFengmian1.jpg','1',NULL,NULL,1711356562103);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1711356562103,'11','yonghu','用户','j20jokietpf30ymfx0y1s48ev6oeotp5','2025-12-28 08:49:27','2025-12-28 09:55:51'),(2,1,'admin','users','管理员','vuy713bpsidnnxqebkz4x1hkhs6avpgr','2025-12-28 08:49:44','2025-12-28 09:57:48');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `role` varchar(200) DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2025-12-28 08:45:10','admin','admin','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yadongwenhua`
--

DROP TABLE IF EXISTS `yadongwenhua`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yadongwenhua` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `huihui` varchar(200) DEFAULT NULL COMMENT '会徽',
  `chaoyong` varchar(200) DEFAULT NULL COMMENT '潮涌',
  `hexintuxing` longtext COMMENT '核心图形',
  `jixiangwu` longtext COMMENT '吉祥物',
  `huoju` varchar(200) DEFAULT NULL COMMENT '火炬',
  `jiangpai` varchar(200) DEFAULT NULL COMMENT '奖牌',
  `sechaxitong` longtext COMMENT '色差系统',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356861423 DEFAULT CHARSET=utf8 COMMENT='亚冬会';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yadongwenhua`
--

LOCK TABLES `yadongwenhua` WRITE;
/*!40000 ALTER TABLE `yadongwenhua` DISABLE KEYS */;
INSERT INTO `yadongwenhua` VALUES (141,'2025-12-28 08:45:10','会徽1','潮涌1','file/yadongwenhuaHexintuxing1.jpg,file/yadongwenhuaHexintuxing2.jpg,file/yadongwenhuaHexintuxing3.jpg','吉祥物1','火炬1','奖牌1','色差系统1'),(142,'2025-12-28 08:45:10','会徽2','潮涌2','file/yadongwenhuaHexintuxing2.jpg,file/yadongwenhuaHexintuxing3.jpg,file/yadongwenhuaHexintuxing4.jpg','吉祥物2','火炬2','奖牌2','色差系统2'),(143,'2025-12-28 08:45:10','会徽3','潮涌3','file/yadongwenhuaHexintuxing3.jpg,file/yadongwenhuaHexintuxing4.jpg,file/yadongwenhuaHexintuxing5.jpg','吉祥物3','火炬3','奖牌3','色差系统3'),(144,'2025-12-28 08:45:10','会徽4','潮涌4','file/yadongwenhuaHexintuxing4.jpg,file/yadongwenhuaHexintuxing5.jpg,file/yadongwenhuaHexintuxing6.jpg','吉祥物4','火炬4','奖牌4','色差系统4'),(145,'2025-12-28 08:45:10','会徽5','潮涌5','file/yadongwenhuaHexintuxing5.jpg,file/yadongwenhuaHexintuxing6.jpg,file/yadongwenhuaHexintuxing7.jpg','吉祥物5','火炬5','奖牌5','色差系统5'),(146,'2025-12-28 08:45:10','会徽6','潮涌6','file/yadongwenhuaHexintuxing6.jpg,file/yadongwenhuaHexintuxing7.jpg,file/yadongwenhuaHexintuxing8.jpg','吉祥物6','火炬6','奖牌6','色差系统6'),(1711356861422,'2025-12-28 08:54:21','徽章','潮涌','file/1711356816456.png','<p>吉祥物<img src=\"http://localhost:8080/sport/file/1711356852807.webp\" alt=\"\" data-href=\"\" style=\"\"/></p>','火炬','奖牌','<p>色差系统</p>');
/*!40000 ALTER TABLE `yadongwenhua` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(200) NOT NULL COMMENT '用户账号',
  `yonghumima` varchar(200) NOT NULL COMMENT '用户密码',
  `yonghuxingming` varchar(200) NOT NULL COMMENT '用户姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356562104 DEFAULT CHARSET=utf8 COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (41,'2025-12-28 08:45:10','用户账号1','123456','用户姓名1','file/yonghuTouxiang1.jpg','男','19819881111'),(42,'2025-12-28 08:45:10','用户账号2','123456','用户姓名2','file/yonghuTouxiang2.jpg','男','19819881112'),(43,'2025-12-28 08:45:10','用户账号3','123456','用户姓名3','file/yonghuTouxiang3.jpg','男','19819881113'),(44,'2025-12-28 08:45:10','用户账号4','123456','用户姓名4','file/yonghuTouxiang4.jpg','男','19819881114'),(45,'2025-12-28 08:45:10','用户账号5','123456','用户姓名5','file/yonghuTouxiang5.jpg','男','19819881115'),(46,'2025-12-28 08:45:10','用户账号6','123456','用户姓名6','file/yonghuTouxiang6.jpg','男','19819881116'),(1711356562103,'2025-12-28 08:49:22','11','11','小张','file/1711356557499.jpeg','女','13512312312');
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `youqinglianjie`
--

DROP TABLE IF EXISTS `youqinglianjie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `youqinglianjie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `biaoti` varchar(200) DEFAULT NULL COMMENT '标题',
  `tupian` longtext COMMENT '图片',
  `lianjie` varchar(200) DEFAULT NULL COMMENT '链接',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356739909 DEFAULT CHARSET=utf8 COMMENT='友情链接';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `youqinglianjie`
--

LOCK TABLES `youqinglianjie` WRITE;
/*!40000 ALTER TABLE `youqinglianjie` DISABLE KEYS */;
INSERT INTO `youqinglianjie` VALUES (111,'2025-12-28 08:45:10','标题1','file/youqinglianjieTupian1.jpg,file/youqinglianjieTupian2.jpg,file/youqinglianjieTupian3.jpg','链接1'),(112,'2025-12-28 08:45:10','标题2','file/youqinglianjieTupian2.jpg,file/youqinglianjieTupian3.jpg,file/youqinglianjieTupian4.jpg','链接2'),(113,'2025-12-28 08:45:10','标题3','file/youqinglianjieTupian3.jpg,file/youqinglianjieTupian4.jpg,file/youqinglianjieTupian5.jpg','链接3'),(114,'2025-12-28 08:45:10','标题4','file/youqinglianjieTupian4.jpg,file/youqinglianjieTupian5.jpg,file/youqinglianjieTupian6.jpg','链接4'),(115,'2025-12-28 08:45:10','标题5','file/youqinglianjieTupian5.jpg,file/youqinglianjieTupian6.jpg,file/youqinglianjieTupian7.jpg','链接5'),(116,'2025-12-28 08:45:10','标题6','file/youqinglianjieTupian6.jpg,file/youqinglianjieTupian7.jpg,file/youqinglianjieTupian8.jpg','链接6'),(1711356739908,'2025-12-28 08:52:19','百度','file/1711356720788.png','https://home.firefoxchina.cn/');
/*!40000 ALTER TABLE `youqinglianjie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yundongchangguan`
--

DROP TABLE IF EXISTS `yundongchangguan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yundongchangguan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `changguanmingcheng` varchar(200) DEFAULT NULL COMMENT '场馆名称',
  `changguanleixing` varchar(200) DEFAULT NULL COMMENT '场馆类型',
  `changguantupian` longtext COMMENT '场馆图片',
  `richenganpai` varchar(200) DEFAULT NULL COMMENT '日程安排',
  `changguanshebei` longtext COMMENT '场馆设备',
  `changguansheshi` varchar(200) DEFAULT NULL COMMENT '场馆设施',
  `changguanweizhi` varchar(200) DEFAULT NULL COMMENT '场馆位置',
  `changguanxiangqing` longtext COMMENT '场馆详情',
  `storeupnum` int(11) DEFAULT NULL COMMENT '收藏数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356913267 DEFAULT CHARSET=utf8 COMMENT='运动场馆';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yundongchangguan`
--

LOCK TABLES `yundongchangguan` WRITE;
/*!40000 ALTER TABLE `yundongchangguan` DISABLE KEYS */;
INSERT INTO `yundongchangguan` VALUES (161,'2025-12-28 08:45:10','场馆名称1','场馆类型1','file/yundongchangguanChangguantupian1.jpg,file/yundongchangguanChangguantupian2.jpg,file/yundongchangguanChangguantupian3.jpg','日程安排1','场馆设备1','场馆设施1','场馆位置1','场馆详情1',1),(162,'2025-12-28 08:45:10','场馆名称2','场馆类型2','file/yundongchangguanChangguantupian2.jpg,file/yundongchangguanChangguantupian3.jpg,file/yundongchangguanChangguantupian4.jpg','日程安排2','场馆设备2','场馆设施2','场馆位置2','场馆详情2',2),(163,'2025-12-28 08:45:10','场馆名称3','场馆类型3','file/yundongchangguanChangguantupian3.jpg,file/yundongchangguanChangguantupian4.jpg,file/yundongchangguanChangguantupian5.jpg','日程安排3','场馆设备3','场馆设施3','场馆位置3','场馆详情3',3),(164,'2025-12-28 08:45:10','场馆名称4','场馆类型4','file/yundongchangguanChangguantupian4.jpg,file/yundongchangguanChangguantupian5.jpg,file/yundongchangguanChangguantupian6.jpg','日程安排4','场馆设备4','场馆设施4','场馆位置4','场馆详情4',4),(165,'2025-12-28 08:45:10','场馆名称5','场馆类型5','file/yundongchangguanChangguantupian5.jpg,file/yundongchangguanChangguantupian6.jpg,file/yundongchangguanChangguantupian7.jpg','日程安排5','场馆设备5','场馆设施5','场馆位置5','场馆详情5',5),(166,'2025-12-28 08:45:10','场馆名称6','场馆类型6','file/yundongchangguanChangguantupian6.jpg,file/yundongchangguanChangguantupian7.jpg,file/yundongchangguanChangguantupian8.jpg','日程安排6','场馆设备6','场馆设施6','场馆位置6','场馆详情6',6),(1711356913266,'2025-12-28 08:55:13','跑步管','跑步','file/1711356897962.png','日程','设备','设施','位置','<p>详情介绍</p>',0);
/*!40000 ALTER TABLE `yundongchangguan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yundongyuan`
--

DROP TABLE IF EXISTS `yundongyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yundongyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmu` varchar(200) DEFAULT NULL COMMENT '项目',
  `yundongyuanleixing` varchar(200) DEFAULT NULL COMMENT '运动员类型',
  `tupian` longtext COMMENT '图片',
  `lingduiren` varchar(200) DEFAULT NULL COMMENT '领队人',
  `jiaolian` varchar(200) DEFAULT NULL COMMENT '教练',
  `yisheng` varchar(200) DEFAULT NULL COMMENT '医生',
  `fanyi` varchar(200) DEFAULT NULL COMMENT '翻译',
  `nanyundongyuan` varchar(200) DEFAULT NULL COMMENT '男运动员',
  `nvyundongyuan` varchar(200) DEFAULT NULL COMMENT '女运动员',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356798218 DEFAULT CHARSET=utf8 COMMENT='运动员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yundongyuan`
--

LOCK TABLES `yundongyuan` WRITE;
/*!40000 ALTER TABLE `yundongyuan` DISABLE KEYS */;
INSERT INTO `yundongyuan` VALUES (131,'2025-12-28 08:45:10','项目1','运动员类型1','file/yundongyuanTupian1.jpg,file/yundongyuanTupian2.jpg,file/yundongyuanTupian3.jpg','领队人1','教练1','医生1','翻译1','男运动员1','女运动员1'),(132,'2025-12-28 08:45:10','项目2','运动员类型2','file/yundongyuanTupian2.jpg,file/yundongyuanTupian3.jpg,file/yundongyuanTupian4.jpg','领队人2','教练2','医生2','翻译2','男运动员2','女运动员2'),(133,'2025-12-28 08:45:10','项目3','运动员类型3','file/yundongyuanTupian3.jpg,file/yundongyuanTupian4.jpg,file/yundongyuanTupian5.jpg','领队人3','教练3','医生3','翻译3','男运动员3','女运动员3'),(134,'2025-12-28 08:45:10','项目4','运动员类型4','file/yundongyuanTupian4.jpg,file/yundongyuanTupian5.jpg,file/yundongyuanTupian6.jpg','领队人4','教练4','医生4','翻译4','男运动员4','女运动员4'),(135,'2025-12-28 08:45:10','项目5','运动员类型5','file/yundongyuanTupian5.jpg,file/yundongyuanTupian6.jpg,file/yundongyuanTupian7.jpg','领队人5','教练5','医生5','翻译5','男运动员5','女运动员5'),(136,'2025-12-28 08:45:10','项目6','运动员类型6','file/yundongyuanTupian6.jpg,file/yundongyuanTupian7.jpg,file/yundongyuanTupian8.jpg','领队人6','教练6','医生6','翻译6','男运动员6','女运动员6'),(1711356798217,'2025-12-28 08:53:17','100米跑','跑步','file/1711356768976.png','王一','王教练','张医生','小小','张三','李四');
/*!40000 ALTER TABLE `yundongyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yundongyuanleixing`
--

DROP TABLE IF EXISTS `yundongyuanleixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yundongyuanleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yundongyuanleixing` varchar(200) NOT NULL COMMENT '运动员类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yundongyuanleixing` (`yundongyuanleixing`)
) ENGINE=InnoDB AUTO_INCREMENT=1711356749678 DEFAULT CHARSET=utf8 COMMENT='运动员类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yundongyuanleixing`
--

LOCK TABLES `yundongyuanleixing` WRITE;
/*!40000 ALTER TABLE `yundongyuanleixing` DISABLE KEYS */;
INSERT INTO `yundongyuanleixing` VALUES (121,'2025-12-28 08:45:10','运动员类型1'),(122,'2025-12-28 08:45:10','运动员类型2'),(123,'2025-12-28 08:45:10','运动员类型3'),(124,'2025-12-28 08:45:10','运动员类型4'),(125,'2025-12-28 08:45:10','运动员类型5'),(126,'2025-12-28 08:45:10','运动员类型6'),(1711356749677,'2025-12-28 08:52:29','跑步');
/*!40000 ALTER TABLE `yundongyuanleixing` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-28 21:02:55
