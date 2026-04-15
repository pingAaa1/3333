/*
 Navicat Premium Dump SQL

 Source Server         : mysql8.0
 Source Server Type    : MySQL
 Source Server Version : 80040 (8.0.40)
 Source Host           : localhost:3308
 Source Schema         : 033

 Target Server Type    : MySQL
 Target Server Version : 80040 (8.0.40)
 File Encoding         : 65001

 Date: 07/12/2025 18:02:14
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS `033` ;
USE `033`;
-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `adminid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '管理员表主键编号',
  `username` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '密码',
  `realname` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `contact` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`adminid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '管理员表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES ('A20220210165543904', 'admin', '123456', 'admin', '13888888888', '2025-12-05');
INSERT INTO `admin` VALUES ('A20220404140940141', 'aaa', 'aaa', 'aaa', '13666666666', '2025-12-05');
INSERT INTO `admin` VALUES ('A20220404140946480', 'bbb', 'bbb', 'bbb', '13777777777', '2025-12-05');

-- ----------------------------
-- Table structure for article
-- ----------------------------
DROP TABLE IF EXISTS `article`;
CREATE TABLE `article`  (
  `articleid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '公告信息表主键编号',
  `title` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标题',
  `bannerid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '栏目',
  `image` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '图片',
  `istop` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '是否置顶',
  `isflv` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '是否轮播',
  `contents` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '内容',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '发布日期',
  `hits` int NULL DEFAULT 0 COMMENT '点击数',
  PRIMARY KEY (`articleid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '公告信息表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of article
-- ----------------------------
INSERT INTO `article` VALUES ('A20241005163856381', '《社区公告：知识讲座》', 'B20220210225333265', '20241005163942.jpg', '是', '是', '尊敬的居民们，本社区将于本周五下午两点，在社区活动中心举办"垃圾分类知识讲座"。特邀环保专家现场讲解，旨在提升居民环保意识，促进垃圾分类工作。请各位居民准时参加，共同为创建绿色、美好社区环境贡献力量。期待您的到来！', '2025-12-05', 6);
INSERT INTO `article` VALUES ('A20241005164009483', '《社区服务：构建和谐社区》', 'B20220210225345308', '20241005164116.jpg', '是', '是', '社区服务涵盖日常生活方方面面，包括家政服务、养老照护、医疗咨询、教育辅导、法律援助及心理咨询等。我们致力于提供便捷、专业、贴心的服务，满足居民多样化需求，营造安全、舒适、和谐的社区环境，让每一位居民都能感受到家的温暖与关怀。', '2025-12-05', 8);
INSERT INTO `article` VALUES ('A20241005164049658', '《社区活动：邻里文化节》', 'B20220211161140181', '20241005164100.jpg', '是', '是', '本社区将于周六举办"邻里文化节"，活动包括才艺展示、亲子游戏、手工艺制作及美食分享等环节。居民们可借此机会增进邻里情谊，展示个人才艺，享受亲子时光，体验手工艺乐趣，并品尝地道美食。期待您的参与，共同营造温馨和谐的社区氛围！', '2025-12-05', 11);
INSERT INTO `article` VALUES ('A20241008161421829', '《社区咨询：居民咨询服务台》', 'B20220211161154244', '20241005163942.jpg', '是', '是', '本社区特设"居民咨询服务台"，每周一至周五上午9点至11点开放。涵盖物业问题、活动报名、政策咨询等多方面服务。专业团队为您解答疑问，提供一站式便捷服务。欢迎居民们前来咨询，共建和谐美好社区。', '2025-12-05', 5);
INSERT INTO `article` VALUES ('A20241008161609782', '《社区公告：美化家园》', 'B20220210225333265', '20241008161604.jpg', '否', '否', '尊敬的居民们，为提升社区环境，本月起将开展"美化家园"行动，包括绿化种植、墙面刷新等。同时，周六上午9点将在社区广场举办启动仪式及环保知识讲座。期待您的参与，共同打造宜居宜业的美丽社区！', '2025-12-05', 3);
INSERT INTO `article` VALUES ('A20241008161813593', '《社区服务：服务速递》', 'B20220210225345308', '20241008161907.jpg', '否', '否', '我们提供全方位社区服务，涵盖家政、维修、健康咨询、教育辅导等，旨在满足居民生活所需。专业团队，快速响应，贴心服务，让您的生活更加便捷舒适。选择我们，让社区成为您温馨的家！\n\n', '2025-12-05', 1);

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `bannerid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '公告类型表主键编号',
  `bannername` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '公告类型名称',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '创建日期',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`bannerid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '公告类型表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES ('B20220210225333265', '社区公告', '2025-12-05', '社区公告');
INSERT INTO `banner` VALUES ('B20220210225345308', '社区服务', '2025-12-05', '社区服务');
INSERT INTO `banner` VALUES ('B20220211161140181', '社区活动', '2025-12-05', '社区活动');
INSERT INTO `banner` VALUES ('B20220211161154244', '社区咨询', '2025-12-05', '社区咨询');

-- ----------------------------
-- Table structure for builds
-- ----------------------------
DROP TABLE IF EXISTS `builds`;
CREATE TABLE `builds`  (
  `buildsid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '社区表主键编号',
  `buildsname` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '社区名称',
  `address` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '社区位置',
  `num` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '单元数',
  `floor` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '楼层数',
  `manager` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `contact` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`buildsid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '社区表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of builds
-- ----------------------------
INSERT INTO `builds` VALUES ('B20220210225222348', '阳光小区001', '阳光小区', '3', '10', '周德力', '15888888888', '负责人');
INSERT INTO `builds` VALUES ('B20220210225246187', '阳光小区002', '阳光小区', '3', '10', '李德标', '15888888888', '负责人');
INSERT INTO `builds` VALUES ('B20220211161042747', '阳光小区003', '阳光小区', '3', '10', '里德标', '15888888888', '负责人');
INSERT INTO `builds` VALUES ('B20241005155758629', '阳光小区004', '阳光小区', '3', '10', '林德华', '15888888888', '负责人');

-- ----------------------------
-- Table structure for cate
-- ----------------------------
DROP TABLE IF EXISTS `cate`;
CREATE TABLE `cate`  (
  `cateid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '收费类型表主键编号',
  `catename` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '类型名称',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '创建日期',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`cateid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '收费类型表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of cate
-- ----------------------------
INSERT INTO `cate` VALUES ('C20220211000131849', '物业费', '2025-12-05', '物业费');
INSERT INTO `cate` VALUES ('C20220211000137794', '电费', '2025-12-05', '电费');
INSERT INTO `cate` VALUES ('C20220211161331614', '水费', '2025-12-05', '水费');

-- ----------------------------
-- Table structure for charge
-- ----------------------------
DROP TABLE IF EXISTS `charge`;
CREATE TABLE `charge`  (
  `chargeid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '物业收费表主键编号',
  `cno` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '收费单号',
  `buildsid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '楼栋',
  `usersid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '业主',
  `cateid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '收费类型',
  `total` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '总计',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '创建日期',
  `status` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '状态',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`chargeid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '物业收费表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of charge
-- ----------------------------
INSERT INTO `charge` VALUES ('C20241005161002751', 'C20241005160950', 'B20220210225222348', 'U20220818083247954', 'C20220211161331614', '100', '2025-12-04', '欠费', '水费100');
INSERT INTO `charge` VALUES ('C20241005161033947', 'C20241005161014', 'B20220210225246187', 'U20220211161117568', 'C20220211000137794', '100', '2025-12-05', '欠费', '电费100');
INSERT INTO `charge` VALUES ('C20241008195751436', 'C20241008195736', 'B20220210225222348', 'U20220818083247954', 'C20220211000131849', '100', '2025-12-05', '已缴费', '物业费100');
INSERT INTO `charge` VALUES ('C20241008195823185', 'C20241008195810', 'B20220210225222348', 'U20220818083247954', 'C20220211000137794', '100', '2025-12-05', '已缴费', '电费100');

-- ----------------------------
-- Table structure for complains
-- ----------------------------
DROP TABLE IF EXISTS `complains`;
CREATE TABLE `complains`  (
  `complainsid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '意见反馈表主键编号',
  `usersid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '业主用户',
  `title` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标题',
  `contents` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '内容',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '日期',
  `status` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '状态',
  `reps` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '回复内容',
  PRIMARY KEY (`complainsid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '意见反馈表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of complains
-- ----------------------------
INSERT INTO `complains` VALUES ('C20241005164727530', 'U20220818083247954', '《关于社区意见》', '希望社区多增加一些健康活动设备', '2025-12-05', '已回复', ' 好的');
INSERT INTO `complains` VALUES ('C20241008162740346', 'U20220818083247954', '《关于活动意见》', '希望社区多增加一些公益活动！', '2025-12-05', '已回复', ' 会的');
INSERT INTO `complains` VALUES ('C20241008162812704', 'U20220818083247954', '《关于服务意见》', '希望社区多增加一些公共服务以改善民生！', '2025-12-05', '未回复', ' ');

-- ----------------------------
-- Table structure for parks
-- ----------------------------
DROP TABLE IF EXISTS `parks`;
CREATE TABLE `parks`  (
  `parksid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '停车位表主键编号',
  `pno` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '车位号',
  `address` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '位置',
  `square` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '车位面积',
  `status` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '状态',
  `usersid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '业主',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`parksid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '停车位表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of parks
-- ----------------------------
INSERT INTO `parks` VALUES ('P20220211000533569', '004', '阳光小区', '10m2', '空闲', '', '阳光小区停车位');
INSERT INTO `parks` VALUES ('P20220211000547860', '003', '阳光小区', '10m2', '使用', 'U20220210225315590', '阳光小区停车位');
INSERT INTO `parks` VALUES ('P20220211161258207', '002', '阳光小区', '10m2', '使用', 'U20220211161117568', '阳光小区停车位');
INSERT INTO `parks` VALUES ('P20241005160103885', '001', '阳光小区', '10m2', '使用', 'U20220818083247954', '阳光小区停车位');

-- ----------------------------
-- Table structure for repair
-- ----------------------------
DROP TABLE IF EXISTS `repair`;
CREATE TABLE `repair`  (
  `repairid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '业主报修表主键编号',
  `rno` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '维修单号',
  `usersid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '报修业主',
  `reason` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '保修原因',
  `contents` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '故障描述',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '报修日期',
  `status` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '状态',
  `employ` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '维修人',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`repairid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '业主报修表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of repair
-- ----------------------------
INSERT INTO `repair` VALUES ('R20241005164503952', 'R20241005164429', 'U20220818083247954', '社区停水', '社区停水，从早上到晚上', '2025-12-04', '确认维修', '张师傅', '维修完毕');
INSERT INTO `repair` VALUES ('R20241005164530598', 'R20241005164511', 'U20220818083247954', '社区停电', '社区停电，从早上到晚上', '2025-12-05', '确认维修', '李师傅', '维修完毕');
INSERT INTO `repair` VALUES ('R20241008162653160', 'R20241008162548', 'U20220818083247954', '设备故障', '社区公共设备损坏', '2025-12-05', '待维修', '', '');

-- ----------------------------
-- Table structure for users（新增 usertype/status/ai_count/last_ai_date 字段）
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `usersid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '社区用户表主键编号',
  `username` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '密码',
  `realname` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sex` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '性别',
  `birthday` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '出生日期',
  `buildsid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '楼栋',
  `address` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '地址',
  `contact` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '创建日期',
  `memo` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '备注',
  `usertype` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '业主' COMMENT '用户类型：业主/租客',
  `status` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '已通过' COMMENT '审核状态：待审核/已通过/已拒绝',
  `ai_count` int NULL DEFAULT 0 COMMENT '今日已提问AI次数',
  `last_ai_date` date NULL DEFAULT NULL COMMENT '最后一次调用AI的日期',
  PRIMARY KEY (`usersid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '社区用户表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES ('U20220210225315590', 'user3', '123456', '李冰', '女', '2025-12-05', 'B20220211161042747', '3-315', '15888888888', '2025-12-05', '普通用户', '业主', '已通过', 0, NULL);
INSERT INTO `users` VALUES ('U20220211161117568', 'user2', '123456', '刘杰', '男', '2025-12-05', 'B20220210225246187', '2-315', '15888888888', '2025-12-05', '普通用户', '业主', '已通过', 0, NULL);
INSERT INTO `users` VALUES ('U20220818083247954', 'user', '123456', '周德华', '男', '2025-12-05', 'B20220210225222348', '1-315', '15888888888', '2025-12-05', '普通用户', '业主', '已通过', 0, NULL);
INSERT INTO `users` VALUES ('U20241005160236302', 'user4', '123456', '张杰伦', '男', '2025-12-05', 'B20241005155758629', '4-315', '15888888888', '2025-12-05', '普通用户', '租客', '已通过', 0, NULL);

-- ----------------------------
-- Table structure for ai_config（AI客服配置表）
-- ----------------------------
DROP TABLE IF EXISTS `ai_config`;
CREATE TABLE `ai_config`  (
  `configid` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT 'AI配置主键',
  `apikey` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT 'API密钥',
  `apiurl` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT 'https://api.deepseek.com/chat/completions' COMMENT 'API请求地址',
  `modelname` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT 'deepseek-chat' COMMENT '模型名称',
  `dailylimit` int NULL DEFAULT 5 COMMENT '每用户每日限额次数',
  `addtime` varchar(28) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '最后更新时间',
  PRIMARY KEY (`configid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = 'AI客服配置表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Procedure structure for add_gu_memory
-- ----------------------------
DROP PROCEDURE IF EXISTS `add_gu_memory`;
delimiter ;;
CREATE PROCEDURE `add_gu_memory`()
BEGIN
  DECLARE i INT DEFAULT 1;
	SET i = 2;
    WHILE (i <= 60 ) DO
			INSERT into `car`(`name`,`type`,`status` ) VALUEs (CONCAT('车位',i),0,0);
			set i=i+1;
    END WHILE;
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
