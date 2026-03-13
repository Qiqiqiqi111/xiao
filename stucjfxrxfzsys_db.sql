/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80040
 Source Host           : localhost:3306
 Source Schema         : stucjfxrxfzsys_db

 Target Server Type    : MySQL
 Target Server Version : 80040
 File Encoding         : 65001

 Date: 30/11/2025 00:22:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for about
-- ----------------------------
DROP TABLE IF EXISTS `about`;
CREATE TABLE `about`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `filename` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '图片',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '内容',
  `type` int NULL DEFAULT NULL COMMENT '类型，1:关于我们，2:帮助中心',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '关于我们、帮助中心' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of about
-- ----------------------------
INSERT INTO `about` VALUES (1, '38d18e91-f178-487c-97c4-2c4ea55053a7.png', '<p style=\"text-indent:2em;\">\n	平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况\n</p>\n<p style=\"text-indent:2em;\">\n	平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况<span>平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况</span> \n</p>\n<p style=\"text-indent:2em;\">\n	<span><span>平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况</span><span>平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况平台概况</span><br />\n</span> \n</p>', 1);

-- ----------------------------
-- Table structure for actionrecord
-- ----------------------------
DROP TABLE IF EXISTS `actionrecord`;
CREATE TABLE `actionrecord`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `dataid` int NULL DEFAULT NULL COMMENT '对象ID',
  `memberid` int NULL DEFAULT NULL COMMENT '用户ID',
  `type` int NULL DEFAULT NULL COMMENT '数据类型 1课件收藏 2课件学习 3课程收藏',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `dataid`(`dataid` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '用户行为' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of actionrecord
-- ----------------------------
INSERT INTO `actionrecord` VALUES (1, 6, 15, 3);
INSERT INTO `actionrecord` VALUES (2, 6, 16, 3);
INSERT INTO `actionrecord` VALUES (3, 6, 17, 3);
INSERT INTO `actionrecord` VALUES (4, 8, 18, 3);
INSERT INTO `actionrecord` VALUES (5, 6, 18, 3);
INSERT INTO `actionrecord` VALUES (6, 8, 19, 3);
INSERT INTO `actionrecord` VALUES (7, 8, 20, 3);
INSERT INTO `actionrecord` VALUES (8, 7, 20, 3);
INSERT INTO `actionrecord` VALUES (9, 6, 20, 3);
INSERT INTO `actionrecord` VALUES (10, 6, 22, 3);
INSERT INTO `actionrecord` VALUES (11, 7, 22, 3);
INSERT INTO `actionrecord` VALUES (12, 8, 22, 3);
INSERT INTO `actionrecord` VALUES (13, 6, 23, 3);
INSERT INTO `actionrecord` VALUES (14, 7, 28, 3);
INSERT INTO `actionrecord` VALUES (15, 7, 33, 3);
INSERT INTO `actionrecord` VALUES (16, 7, 34, 3);
INSERT INTO `actionrecord` VALUES (17, 9, 33, 3);
INSERT INTO `actionrecord` VALUES (18, 7, 35, 3);
INSERT INTO `actionrecord` VALUES (19, 7, 36, 3);
INSERT INTO `actionrecord` VALUES (20, 7, 37, 3);
INSERT INTO `actionrecord` VALUES (21, 7, 38, 3);
INSERT INTO `actionrecord` VALUES (22, 7, 39, 3);
INSERT INTO `actionrecord` VALUES (23, 7, 40, 3);
INSERT INTO `actionrecord` VALUES (24, 1, 28, 2);
INSERT INTO `actionrecord` VALUES (25, 1, 28, 1);
INSERT INTO `actionrecord` VALUES (26, 7, 41, 3);
INSERT INTO `actionrecord` VALUES (27, 1, 41, 2);
INSERT INTO `actionrecord` VALUES (29, 8, 2, 3);

-- ----------------------------
-- Table structure for api_call_history
-- ----------------------------
DROP TABLE IF EXISTS `api_call_history`;
CREATE TABLE `api_call_history`  (
  `call_id` bigint NOT NULL AUTO_INCREMENT COMMENT '调用ID',
  `provider_id` bigint NOT NULL COMMENT '提供商ID',
  `call_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调用类型(TEXT/IMAGE/AUDIO/MULTIMODAL)',
  `input_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '输入内容',
  `sentiment_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '情感分析结果(POSITIVE/NEGATIVE/NEUTRAL)',
  `confidence` decimal(5, 2) NULL DEFAULT NULL COMMENT '置信度',
  `call_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '调用时间',
  `duration` int NULL DEFAULT NULL COMMENT '调用耗时(毫秒)',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'SUCCESS' COMMENT '调用状态(SUCCESS/FAILED)',
  `response_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '响应内容',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`call_id`) USING BTREE,
  INDEX `idx_provider_id`(`provider_id` ASC) USING BTREE,
  INDEX `idx_call_type`(`call_type` ASC) USING BTREE,
  INDEX `idx_call_time`(`call_time` ASC) USING BTREE,
  CONSTRAINT `fk_call_history_provider` FOREIGN KEY (`provider_id`) REFERENCES `api_provider` (`provider_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'API调用历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of api_call_history
-- ----------------------------

-- ----------------------------
-- Table structure for api_key
-- ----------------------------
DROP TABLE IF EXISTS `api_key`;
CREATE TABLE `api_key`  (
  `key_id` bigint NOT NULL AUTO_INCREMENT COMMENT '密钥ID',
  `provider_id` bigint NOT NULL COMMENT '提供商ID',
  `key_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密钥名称',
  `api_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'API Key',
  `api_secret` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'API Secret',
  `usage_count` int NULL DEFAULT 0 COMMENT '使用次数',
  `last_used_time` datetime NULL DEFAULT NULL COMMENT '最后使用时间',
  `is_active` tinyint(1) NULL DEFAULT 1 COMMENT '是否激活(0-禁用,1-激活)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`key_id`) USING BTREE,
  INDEX `idx_provider_id`(`provider_id` ASC) USING BTREE,
  CONSTRAINT `fk_api_key_provider` FOREIGN KEY (`provider_id`) REFERENCES `api_provider` (`provider_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'API密钥表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of api_key
-- ----------------------------

-- ----------------------------
-- Table structure for api_provider
-- ----------------------------
DROP TABLE IF EXISTS `api_provider`;
CREATE TABLE `api_provider`  (
  `provider_id` bigint NOT NULL AUTO_INCREMENT COMMENT '提供商ID',
  `provider_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '提供商名称',
  `provider_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '提供商类型(BAIDU/TENCENT/ALIYUN/IFLYTEK)',
  `api_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'API Key',
  `api_secret` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'API Secret',
  `is_active` tinyint(1) NULL DEFAULT 1 COMMENT '是否激活(0-禁用,1-激活)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`provider_id`) USING BTREE,
  UNIQUE INDEX `uk_provider_type`(`provider_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'API提供商表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of api_provider
-- ----------------------------
INSERT INTO `api_provider` VALUES (1, 'demo', 'TENCENT', 'ddddd', 'dddd', 1, NULL, NULL);

-- ----------------------------
-- Table structure for banners
-- ----------------------------
DROP TABLE IF EXISTS `banners`;
CREATE TABLE `banners`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `filename` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = 'banner图' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banners
-- ----------------------------
INSERT INTO `banners` VALUES (1, 'c3ce9ff4-83d4-4d15-9445-598d37e18325.jpg');
INSERT INTO `banners` VALUES (2, 'f0478096-315a-4cfa-9879-2dc0f5099fb0.jpg');
INSERT INTO `banners` VALUES (3, 'a5bf7966-0c29-4c3d-957f-0a87327fc0cd.gif');
INSERT INTO `banners` VALUES (4, 'e7526624-a379-495b-91d2-43ab1161fa11.jpg');

-- ----------------------------
-- Table structure for bbs
-- ----------------------------
DROP TABLE IF EXISTS `bbs`;
CREATE TABLE `bbs`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '内容',
  `memberid` int NULL DEFAULT NULL COMMENT '发表人',
  `savetime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '主帖表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bbs
-- ----------------------------
INSERT INTO `bbs` VALUES (19, '测试测试测试测试', '<p style=\"text-indent:2em;\">\n	测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试\n</p>\n<p style=\"text-indent:2em;\">\n	测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试\n</p>', 20, '2025-03-01 11:52:42');
INSERT INTO `bbs` VALUES (20, '搞两句', '<p style=\"text-indent:2em;\">\n	搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句\n</p>\n<p style=\"text-indent:2em;\">\n	搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句搞两句\n</p>', 21, '2025-03-01 18:07:55');
INSERT INTO `bbs` VALUES (21, '87878', '879846846', 22, '2025-03-01 15:59:50');
INSERT INTO `bbs` VALUES (22, '345643', '536453', 23, '2025-03-01 18:22:52');
INSERT INTO `bbs` VALUES (23, '234', '234234', 28, '2025-03-01 17:30:46');
INSERT INTO `bbs` VALUES (24, '发个话题111', '发个话题111发个话题111发个话题111', 33, '2025-03-01 21:11:52');
INSERT INTO `bbs` VALUES (25, '讨论区测试', '<p style=\"text-indent:2em;\">\n	讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区讨论区\n</p>', 34, '2025-03-01 20:31:32');
INSERT INTO `bbs` VALUES (26, '聊聊', '聊聊聊聊聊聊聊聊', 35, '2025-03-01 16:44:02');
INSERT INTO `bbs` VALUES (27, 'aaaaaaaaaaaaaaa', 'bbbbbbbbbbbbbbb', 36, '2025-03-01 23:36:08');
INSERT INTO `bbs` VALUES (28, 'wr', 'werwer', 37, '2025-03-01 22:59:18');
INSERT INTO `bbs` VALUES (29, '134', '234', 38, '2025-03-01 22:51:52');
INSERT INTO `bbs` VALUES (30, '3234', '234234', 39, '2025-03-01 17:11:27');
INSERT INTO `bbs` VALUES (31, '3453', '453453', 41, '2025-03-11 13:23:03');
INSERT INTO `bbs` VALUES (32, '2222', '22222', 2, '2025-11-29 11:14:19');

-- ----------------------------
-- Table structure for bbsreply
-- ----------------------------
DROP TABLE IF EXISTS `bbsreply`;
CREATE TABLE `bbsreply`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '回复内容',
  `bbsid` int NULL DEFAULT NULL COMMENT '主题ID',
  `fid` int NULL DEFAULT NULL COMMENT '父级ID',
  `memberid` int NULL DEFAULT NULL COMMENT '用户ID',
  `savetime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '回复时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `bbsid`(`bbsid` ASC) USING BTREE,
  CONSTRAINT `bbsreply_ibfk_1` FOREIGN KEY (`bbsid`) REFERENCES `bbs` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '帖子回复表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bbsreply
-- ----------------------------
INSERT INTO `bbsreply` VALUES (1, '2234', 30, 0, 41, '2025-03-11 13:23:07');

-- ----------------------------
-- Table structure for category
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '名称',
  `fatherid` int NULL DEFAULT NULL COMMENT '父类ID',
  `delstatus` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '类别表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of category
-- ----------------------------

-- ----------------------------
-- Table structure for courses
-- ----------------------------
DROP TABLE IF EXISTS `courses`;
CREATE TABLE `courses`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '名称',
  `filename` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '课程图片',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '介绍',
  `teacherid` int NULL DEFAULT NULL COMMENT '老师ID，对应sysuser表ID',
  `majorid` int NULL DEFAULT NULL COMMENT '课程ID，对应majors表ID',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  `books` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '课程表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of courses
-- ----------------------------
INSERT INTO `courses` VALUES (7, 'CCNA', '5fdb4cb0-b36c-4018-bdcb-b0b4268abcd8.jpg', '<p style=\"text-indent:2em;\">\n	民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍\n</p>\n<p style=\"text-indent:2em;\">\n	<br />\n</p>', 10, 2, 0, '《111》，《222》，《333》');
INSERT INTO `courses` VALUES (8, 'java编程实战', 'e36bf89c-2185-44c6-91b8-42aa45368e48.jpg', 'java编程实战java编程实战java编程实战java编程实战', 11, 2, 0, '123123123');
INSERT INTO `courses` VALUES (9, '可以自己加课程', 'c1766eef-c6e1-4525-ae33-32a50b0bc018.jpg', '121212', 10, 2, 1, '1212');

-- ----------------------------
-- Table structure for courseszsd
-- ----------------------------
DROP TABLE IF EXISTS `courseszsd`;
CREATE TABLE `courseszsd`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '知识点标题',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '知识点内容',
  `courseid` int NULL DEFAULT NULL COMMENT '课程ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '老师ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '课程知识点表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of courseszsd
-- ----------------------------
INSERT INTO `courseszsd` VALUES (24, '知识点一', '<p style=\"text-indent:2em;\">\n	知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一知识点一\n</p>', 7, 10);
INSERT INTO `courseszsd` VALUES (25, '知识点二', '<p style=\"text-indent:2em;\">\n	知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二知识点二\n</p>', 7, 10);
INSERT INTO `courseszsd` VALUES (26, '知识点三', '<p style=\"text-indent:2em;\">\n	知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识\n</p>\n<p style=\"text-indent:2em;\">\n	<img src=\"/vuefsstsysboot/attached/image/20240315/20240315163914_322.jpg\" alt=\"\" width=\"300\" height=\"426\" title=\"\" align=\"\" /> \n</p>\n<p style=\"text-indent:2em;\">\n	点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三知识点三\n</p>', 7, 10);
INSERT INTO `courseszsd` VALUES (27, '知识点四', '<p style=\"text-indent:2em;\">\n	知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四知识点四\n</p>', 7, 10);
INSERT INTO `courseszsd` VALUES (28, '知识点五', '<p style=\"text-indent:2em;\">\n	知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五\n</p>\n<p style=\"text-indent:2em;\">\n	知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五知识点五\n</p>', 7, 10);

-- ----------------------------
-- Table structure for coursewares
-- ----------------------------
DROP TABLE IF EXISTS `coursewares`;
CREATE TABLE `coursewares`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标题',
  `filename` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '附件',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '内容',
  `courseid` int NULL DEFAULT NULL COMMENT '课程ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '老师ID',
  `type` int NULL DEFAULT NULL COMMENT '类型,1:视频，2:文档，3:作业',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  `lovenum` int NULL DEFAULT NULL COMMENT '关注数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '课件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coursewares
-- ----------------------------
INSERT INTO `coursewares` VALUES (1, '测试课件', '3fe8f782-2e9c-4812-bf14-3d82199250fd.xlsx', '测试课件测试课件测试课件测试课件', 7, 10, 2, 0, 2);

-- ----------------------------
-- Table structure for erroqst
-- ----------------------------
DROP TABLE IF EXISTS `erroqst`;
CREATE TABLE `erroqst`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `memberid` int NULL DEFAULT NULL COMMENT '用户ID',
  `questionid` int NULL DEFAULT NULL COMMENT '错题ID',
  `istrue` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '是否正确',
  `note` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 744 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '错题表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of erroqst
-- ----------------------------
INSERT INTO `erroqst` VALUES (633, 33, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (634, 33, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (635, 33, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (636, 37, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (637, 37, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (638, 37, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (639, 38, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (640, 38, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (641, 38, 348, 'n', NULL);
INSERT INTO `erroqst` VALUES (642, 38, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (643, 38, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (644, 38, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (645, 38, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (646, 38, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (647, 38, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (648, 38, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (649, 38, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (650, 38, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (651, 38, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (652, 38, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (653, 38, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (654, 38, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (655, 38, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (656, 38, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (657, 38, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (658, 38, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (659, 38, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (660, 38, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (661, 38, 350, 'n', NULL);
INSERT INTO `erroqst` VALUES (662, 28, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (663, 28, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (664, 28, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (666, 28, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (667, 28, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (668, 39, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (669, 39, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (670, 39, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (672, 39, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (673, 39, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (674, 39, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (675, 39, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (676, 39, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (677, 39, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (680, 39, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (681, 39, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (682, 39, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (683, 39, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (689, 39, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (690, 39, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (691, 28, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (692, 28, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (693, 28, 346, 'n', NULL);
INSERT INTO `erroqst` VALUES (694, 28, 347, 'n', NULL);
INSERT INTO `erroqst` VALUES (695, 28, 346, 'n', NULL);
INSERT INTO `erroqst` VALUES (696, 28, 347, 'y', NULL);
INSERT INTO `erroqst` VALUES (697, 28, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (698, 28, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (699, 28, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (700, 28, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (701, 28, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (702, 28, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (703, 28, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (704, 28, 348, 'n', NULL);
INSERT INTO `erroqst` VALUES (705, 28, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (706, 28, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (707, 28, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (708, 28, 350, 'n', NULL);
INSERT INTO `erroqst` VALUES (709, 28, 364, 'y', NULL);
INSERT INTO `erroqst` VALUES (710, 28, 351, 'n', NULL);
INSERT INTO `erroqst` VALUES (711, 41, 365, 'y', NULL);
INSERT INTO `erroqst` VALUES (712, 41, 364, 'y', NULL);
INSERT INTO `erroqst` VALUES (713, 41, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (714, 41, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (715, 41, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (716, 41, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (717, 41, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (718, 41, 346, 'y', NULL);
INSERT INTO `erroqst` VALUES (719, 41, 365, 'y', NULL);
INSERT INTO `erroqst` VALUES (720, 41, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (721, 41, 347, 'n', NULL);
INSERT INTO `erroqst` VALUES (722, 41, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (723, 41, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (724, 41, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (725, 41, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (726, 41, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (727, 41, 350, 'n', NULL);
INSERT INTO `erroqst` VALUES (728, 2, 346, 'n', NULL);
INSERT INTO `erroqst` VALUES (729, 2, 365, 'n', NULL);
INSERT INTO `erroqst` VALUES (730, 2, 351, 'n', NULL);
INSERT INTO `erroqst` VALUES (731, 2, 347, 'n', NULL);
INSERT INTO `erroqst` VALUES (732, 2, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (733, 2, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (734, 2, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (735, 2, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (736, 2, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (737, 2, 350, 'n', NULL);
INSERT INTO `erroqst` VALUES (738, 2, 365, 'y', NULL);
INSERT INTO `erroqst` VALUES (739, 2, 364, 'y', NULL);
INSERT INTO `erroqst` VALUES (740, 2, 351, 'y', NULL);
INSERT INTO `erroqst` VALUES (741, 2, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (742, 2, 353, 'y', NULL);
INSERT INTO `erroqst` VALUES (743, 2, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (744, 2, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (745, 43, 365, 'y', NULL);
INSERT INTO `erroqst` VALUES (746, 43, 364, 'n', NULL);
INSERT INTO `erroqst` VALUES (747, 43, 351, 'n', NULL);
INSERT INTO `erroqst` VALUES (748, 43, 352, 'n', NULL);
INSERT INTO `erroqst` VALUES (749, 43, 353, 'n', NULL);
INSERT INTO `erroqst` VALUES (750, 43, 348, 'y', NULL);
INSERT INTO `erroqst` VALUES (751, 43, 354, 'n', NULL);
INSERT INTO `erroqst` VALUES (752, 43, 349, 'n', NULL);
INSERT INTO `erroqst` VALUES (753, 43, 355, 'n', NULL);
INSERT INTO `erroqst` VALUES (754, 43, 350, 'n', NULL);

-- ----------------------------
-- Table structure for exam
-- ----------------------------
DROP TABLE IF EXISTS `exam`;
CREATE TABLE `exam`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `paperid` int NULL DEFAULT NULL COMMENT '试卷ID',
  `studentid` int NULL DEFAULT NULL COMMENT '学生ID',
  `score` decimal(10, 2) NULL DEFAULT NULL COMMENT '得分',
  `savetime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '答题时间',
  `pj` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  `pgstatus` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '批改状态',
  `type` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '对应试卷的类别',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 133 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '考试主表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exam
-- ----------------------------
INSERT INTO `exam` VALUES (111, 74, 33, 6.00, '2024-03-25 21:28:45', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (112, 74, 37, 6.00, '2024-03-25 22:38:27', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (113, 74, 38, 5.00, '2024-03-25 22:40:58', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (114, 75, 38, 9.00, '2024-03-25 22:49:58', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (115, 77, 38, 20.00, '2024-03-25 22:50:13', '666', '已批改', '3');
INSERT INTO `exam` VALUES (116, 76, 38, 34.00, '2024-03-25 22:50:24', '111', '已批改', '3');
INSERT INTO `exam` VALUES (117, 75, 28, 9.00, '2024-04-02 16:41:27', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (118, 75, 39, 9.00, '2024-04-02 17:05:11', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (119, 77, 39, 7.00, '2024-04-02 17:05:37', NULL, '未批改', '3');
INSERT INTO `exam` VALUES (120, 76, 39, 8.00, '2024-04-02 17:05:57', NULL, '已批改', '3');
INSERT INTO `exam` VALUES (121, 74, 39, 4.00, '2024-04-02 17:06:12', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (123, 80, 28, 0.00, '2024-04-08 00:11:25', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (124, 81, 28, 5.00, '2024-04-21 21:18:42', '44', '已批改', '2');
INSERT INTO `exam` VALUES (125, 77, 28, 5.00, '2024-04-21 21:18:57', NULL, '未批改', '3');
INSERT INTO `exam` VALUES (126, 76, 28, 3.00, '2024-04-21 21:19:22', NULL, '未批改', '3');
INSERT INTO `exam` VALUES (127, 83, 40, 5.00, '2024-04-21 21:25:21', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (128, 85, 28, 2.00, '2025-03-10 17:20:21', '11', '已批改', '3');
INSERT INTO `exam` VALUES (129, 83, 41, 0.00, '2025-03-11 13:20:54', NULL, '已批改', '2');
INSERT INTO `exam` VALUES (130, 86, 41, 8.00, '2025-03-11 13:25:37', NULL, '已批改', '3');
INSERT INTO `exam` VALUES (131, 87, 41, 28.00, '2025-03-11 13:26:52', '6666', '已批改', '3');
INSERT INTO `exam` VALUES (132, 87, 2, 2.00, '2025-04-19 18:18:31', NULL, '未批改', '3');
INSERT INTO `exam` VALUES (133, 86, 2, 8.00, '2025-04-19 19:08:14', NULL, '已批改', '3');
INSERT INTO `exam` VALUES (134, 88, 43, 3.00, '2025-11-29 23:41:16', NULL, '未批改', '3');

-- ----------------------------
-- Table structure for exam_detail
-- ----------------------------
DROP TABLE IF EXISTS `exam_detail`;
CREATE TABLE `exam_detail`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `examid` int NULL DEFAULT NULL COMMENT '考试主表ID',
  `questionid` int NULL DEFAULT NULL COMMENT '试题ID',
  `answer` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '选择答案',
  `jdtscore` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `examid`(`examid` ASC) USING BTREE,
  CONSTRAINT `exam_detail_ibfk_1` FOREIGN KEY (`examid`) REFERENCES `exam` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 1024 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '考试答题明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exam_detail
-- ----------------------------
INSERT INTO `exam_detail` VALUES (907, 111, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (908, 111, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (909, 111, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (910, 112, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (911, 112, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (912, 112, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (913, 113, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (914, 113, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (915, 113, 348, '错误', '');
INSERT INTO `exam_detail` VALUES (916, 114, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (917, 114, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (918, 114, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (919, 114, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (920, 114, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (921, 114, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (922, 115, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (923, 115, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (924, 115, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (925, 115, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (926, 115, 354, '11', '4');
INSERT INTO `exam_detail` VALUES (927, 115, 355, '22', '9');
INSERT INTO `exam_detail` VALUES (928, 116, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (929, 116, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (930, 116, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (931, 116, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (932, 116, 354, '234', '5');
INSERT INTO `exam_detail` VALUES (933, 116, 349, '245', '5');
INSERT INTO `exam_detail` VALUES (934, 116, 355, '345', '10');
INSERT INTO `exam_detail` VALUES (935, 116, 350, '345', '10');
INSERT INTO `exam_detail` VALUES (936, 117, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (937, 117, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (938, 117, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (939, 117, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (940, 117, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (941, 117, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (942, 118, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (943, 118, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (944, 118, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (945, 118, 352, 'A', '');
INSERT INTO `exam_detail` VALUES (946, 118, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (947, 118, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (948, 119, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (949, 119, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (950, 119, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (951, 119, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (952, 119, 354, '111', '');
INSERT INTO `exam_detail` VALUES (953, 119, 355, '222', '');
INSERT INTO `exam_detail` VALUES (954, 120, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (955, 120, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (956, 120, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (957, 120, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (958, 120, 354, '11', '1');
INSERT INTO `exam_detail` VALUES (959, 120, 349, '22', '1');
INSERT INTO `exam_detail` VALUES (960, 120, 355, '33', '1');
INSERT INTO `exam_detail` VALUES (961, 120, 350, '44', '1');
INSERT INTO `exam_detail` VALUES (962, 121, 346, 'B', '');
INSERT INTO `exam_detail` VALUES (967, 123, 346, 'B', '');
INSERT INTO `exam_detail` VALUES (968, 123, 347, 'CD', '');
INSERT INTO `exam_detail` VALUES (969, 124, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (970, 124, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (971, 125, 346, 'C', '');
INSERT INTO `exam_detail` VALUES (972, 125, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (973, 125, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (974, 125, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (975, 125, 354, '245', '');
INSERT INTO `exam_detail` VALUES (976, 125, 355, '345', '');
INSERT INTO `exam_detail` VALUES (977, 126, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (978, 126, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (979, 126, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (980, 126, 348, '错误', '');
INSERT INTO `exam_detail` VALUES (981, 126, 354, '345', '');
INSERT INTO `exam_detail` VALUES (982, 126, 349, '345', '');
INSERT INTO `exam_detail` VALUES (983, 126, 355, '345', '');
INSERT INTO `exam_detail` VALUES (984, 126, 350, '345', '');
INSERT INTO `exam_detail` VALUES (985, 127, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (986, 127, 347, 'AB', '');
INSERT INTO `exam_detail` VALUES (987, 128, 364, 'A', '');
INSERT INTO `exam_detail` VALUES (988, 128, 351, 'B', '');
INSERT INTO `exam_detail` VALUES (989, 129, 346, 'B', '');
INSERT INTO `exam_detail` VALUES (990, 129, 347, 'ABCD', '');
INSERT INTO `exam_detail` VALUES (991, 130, 365, 'A', '');
INSERT INTO `exam_detail` VALUES (992, 130, 364, 'A', '');
INSERT INTO `exam_detail` VALUES (993, 130, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (994, 130, 352, 'AB', '');
INSERT INTO `exam_detail` VALUES (995, 130, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (996, 130, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (997, 130, 349, '22222', '');
INSERT INTO `exam_detail` VALUES (998, 131, 346, 'A', '');
INSERT INTO `exam_detail` VALUES (999, 131, 365, 'A', '');
INSERT INTO `exam_detail` VALUES (1000, 131, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (1001, 131, 347, 'ABCD', '');
INSERT INTO `exam_detail` VALUES (1002, 131, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (1003, 131, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (1004, 131, 354, '111', '2');
INSERT INTO `exam_detail` VALUES (1005, 131, 349, '222', '3');
INSERT INTO `exam_detail` VALUES (1006, 131, 355, '333', '8');
INSERT INTO `exam_detail` VALUES (1007, 131, 350, '444', '7');
INSERT INTO `exam_detail` VALUES (1008, 132, 346, 'B', '');
INSERT INTO `exam_detail` VALUES (1009, 132, 365, 'B', '');
INSERT INTO `exam_detail` VALUES (1010, 132, 351, 'B', '');
INSERT INTO `exam_detail` VALUES (1011, 132, 347, 'B', '');
INSERT INTO `exam_detail` VALUES (1012, 132, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (1013, 132, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (1014, 132, 354, '1', '');
INSERT INTO `exam_detail` VALUES (1015, 132, 349, '1', '');
INSERT INTO `exam_detail` VALUES (1016, 132, 355, '1', '');
INSERT INTO `exam_detail` VALUES (1017, 132, 350, '1', '');
INSERT INTO `exam_detail` VALUES (1018, 133, 365, 'A', '');
INSERT INTO `exam_detail` VALUES (1019, 133, 364, 'A', '');
INSERT INTO `exam_detail` VALUES (1020, 133, 351, 'A', '');
INSERT INTO `exam_detail` VALUES (1021, 133, 352, 'A', '');
INSERT INTO `exam_detail` VALUES (1022, 133, 353, '正确', '');
INSERT INTO `exam_detail` VALUES (1023, 133, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (1024, 133, 349, '1', '');
INSERT INTO `exam_detail` VALUES (1025, 134, 365, 'A', '');
INSERT INTO `exam_detail` VALUES (1026, 134, 364, 'B', '');
INSERT INTO `exam_detail` VALUES (1027, 134, 351, 'C', '');
INSERT INTO `exam_detail` VALUES (1028, 134, 352, 'C', '');
INSERT INTO `exam_detail` VALUES (1029, 134, 353, '错误', '');
INSERT INTO `exam_detail` VALUES (1030, 134, 348, '正确', '');
INSERT INTO `exam_detail` VALUES (1031, 134, 354, '11111', '');
INSERT INTO `exam_detail` VALUES (1032, 134, 349, '1111', '');
INSERT INTO `exam_detail` VALUES (1033, 134, 355, '111', '');
INSERT INTO `exam_detail` VALUES (1034, 134, 350, '111', '');

-- ----------------------------
-- Table structure for jbtimu
-- ----------------------------
DROP TABLE IF EXISTS `jbtimu`;
CREATE TABLE `jbtimu`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `courseid` int NULL DEFAULT NULL,
  `teacherid` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jbtimu
-- ----------------------------
INSERT INTO `jbtimu` VALUES (1, '揭榜题目揭榜题目揭榜题目揭榜题目揭榜题目揭榜题目揭榜题目揭榜题目揭榜题目', 7, NULL);
INSERT INTO `jbtimu` VALUES (2, '发个揭榜题', 7, NULL);

-- ----------------------------
-- Table structure for jbtimudt
-- ----------------------------
DROP TABLE IF EXISTS `jbtimudt`;
CREATE TABLE `jbtimudt`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `jbtmid` int NULL DEFAULT NULL,
  `note` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  `memberid` int NULL DEFAULT NULL,
  `reply` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `jbtmid`(`jbtmid` ASC) USING BTREE,
  CONSTRAINT `jbtimudt_ibfk_1` FOREIGN KEY (`jbtmid`) REFERENCES `jbtimu` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jbtimudt
-- ----------------------------
INSERT INTO `jbtimudt` VALUES (1, 2, '<p style=\"text-indent:2em;\">\n	答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题答个题\n</p>', 28, 'OK');
INSERT INTO `jbtimudt` VALUES (5, 2, '<span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span>好好<span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span><span>好好</span>', 40, '666');

-- ----------------------------
-- Table structure for majors
-- ----------------------------
DROP TABLE IF EXISTS `majors`;
CREATE TABLE `majors`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '名称',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '专业表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of majors
-- ----------------------------
INSERT INTO `majors` VALUES (2, '计算机软件', 0);
INSERT INTO `majors` VALUES (4, '网络工程', 0);
INSERT INTO `majors` VALUES (5, '信息安全', 0);
INSERT INTO `majors` VALUES (6, '数据库管理', 0);

-- ----------------------------
-- Table structure for member
-- ----------------------------
DROP TABLE IF EXISTS `member`;
CREATE TABLE `member`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `uname` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `upass` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '密码',
  `tname` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sex` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '性别',
  `birthday` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '生日',
  `tel` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `addr` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '住址',
  `filename` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '头像',
  `majorsid` int NULL DEFAULT NULL COMMENT '专业ID',
  `classname` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '班级名称',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  `savetime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 42 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '会员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of member
-- ----------------------------
INSERT INTO `member` VALUES (1, 'xm', 'zz1234567', '小明', '男', '1998-05-05', '13111111111', '86266000@qq.com', '北京', '662289fb-55f5-4a33-9698-e8d51dac3416.jpg', 2, '人工智能1班', 0, '2025-03-01 00:00:00');
INSERT INTO `member` VALUES (2, 'xj', '123', '小军', '男', '1999-06-16', '13222222222', '85178090@qq.com', '85178090@qq.com', 'nopic.jpg', 2, '计科01班', 0, '2025-03-01 00:00:00');
INSERT INTO `member` VALUES (3, 'xh', 'zz1234567', '小花', '女', '1995-02-01', '13333333333', '123@163.com', '北京', '74e6570e-c2e6-49da-90a4-ad6c775a7f69.jpg', 2, '人工智能2班', 0, '2025-03-01 00:00:00');
INSERT INTO `member` VALUES (4, 'xiaohu', 'zz1234567', '小虎', '男', '1994-10-05', '13444444444', '555@163.com', '北京', '20931f45-3ae7-4168-966b-435b18166856.jpg', 2, '计科01班', 0, '2025-03-01 00:00:00');
INSERT INTO `member` VALUES (5, 's001', 'zz1234567', '小华', '男', '2004-10-13', '15696969858', 's001@163.com', '江汉路1号', 'e0bd42d8-ba8b-4926-9078-700cd9a29c8f.jpg', 2, '计科01班', 0, '2025-03-01 00:00:00');
INSERT INTO `member` VALUES (6, 's002', 'zz1234567', '刘小刚', '男', '2002-10-15', '15525458474', 's002@163.com', '武汉华南', '5ff13428-e5ba-400d-82d1-c5e7fd9e486b.jpg', 2, '计科01班', 0, '2025-03-01 16:00:58');
INSERT INTO `member` VALUES (7, 'S003', 'zz1234567', '小明子', '男', '2014-07-10', '15985415984', '86266000@qq.com', '武汉市洪山区8号', 'c89a17e8-2497-4e01-b64f-5ab29b4bb7c9.jpg', 2, '计科01班', 0, '2025-03-01 11:28:26');
INSERT INTO `member` VALUES (8, 'S999', 'zz1234567', '小花', '女', NULL, '15522220000', '999@163.com', NULL, 'nopic.jpg', 2, '计科01班', 0, '2025-03-01 17:34:04');
INSERT INTO `member` VALUES (9, 'S888', 'zz1234567', '测试者', '男', '2003-02-27', '15985487485', 's888@163.com', '武汉华南', 'e5df9365-1b7f-434c-a634-13d39889594a.jpg', 2, '计科01班', 0, '2025-03-02 18:13:21');
INSERT INTO `member` VALUES (10, 'S168', 'zz1234567', '李小明', '男', '2005-06-15', '15966664444', 's168@163.com', '武汉华南', 'fcd04495-8968-482f-b59d-ab4dbb615be2.jpg', 2, '计科01班', 0, '2025-03-02 19:52:30');
INSERT INTO `member` VALUES (11, 'S789', 'zz1234567', '小李子', '男', '2011-06-15', '15522220000', 's789@163.com', '武汉', '3308e08d-8afe-42fc-bbd3-273347042277.jpg', 2, '计科01班', 0, '2025-03-02 13:21:55');
INSERT INTO `member` VALUES (12, 's258', 'zz1234567', '小军', '男', '2003-02-05', '15522221111', 's258@163.com', '武汉华南海鲜市场', '5767e538-450f-4653-ac18-d39aa4744c95.jpg', 2, '计科01班', 0, '2025-03-02 10:20:20');
INSERT INTO `member` VALUES (13, 'S8899', 'zz1234567', '小杨', '男', NULL, '15900003333', 's8899@163.com', NULL, 'nopic.jpg', 2, '计科01班', 0, '2025-03-02 20:05:43');
INSERT INTO `member` VALUES (14, 's666', 'zz1234567', '小毛', '男', '2002-06-05', '15922223333', 's666@163.com', '男生宿舍101', 'f22b0523-c5b9-413e-a617-da170972e0a9.png', 2, '计科01班', 0, '2025-03-02 22:09:54');
INSERT INTO `member` VALUES (15, 's5522', 'zz1234567', '小花化', '女', '2013-01-29', '15922225555', 's5522@163.com', '女生宿舍A1-1111', 'ba6976df-e5eb-4ef8-aab2-ec1b16821b41.png', 2, '计科01班', 0, '2025-03-02 22:45:33');
INSERT INTO `member` VALUES (16, 'K001', 'zz1234567', '小飞', '男', NULL, '15999998888', '888@163.com', NULL, 'nopic.jpg', 2, '计科01班', 0, '2025-03-02 09:57:19');
INSERT INTO `member` VALUES (17, 'K002', 'zz1234567', '小莫', '男', NULL, '15855548485', '897465465@163.com', NULL, 'nopic.jpg', 2, '计科01班', 0, '2025-03-02 23:04:59');
INSERT INTO `member` VALUES (18, 'test001', 'zz1234567', '小力', '男', '2013-02-06', '15521254845', '784564@163.com', '武汉华南', '599d8df0-ad62-4bb6-9cdf-31740503e798.png', 2, '计科01班', 0, '2025-03-03 22:20:31');
INSERT INTO `member` VALUES (19, 'R001', 'zz1234567', '小测', '男', NULL, '15999998888', '', NULL, 'nopic.jpg', 2, '', 0, '2025-03-03 10:04:36');
INSERT INTO `member` VALUES (20, 'GG001', 'zz1234567', '度小满', '男', NULL, '15999998888', '', '测试地址', '9f74256a-52e5-43cb-9d70-cb18986015c1.jpg', 2, '', 0, '2025-03-03 11:49:44');
INSERT INTO `member` VALUES (21, 'PP001', 'zz1234567', '测试学生', '男', NULL, '15555554444', '', '男生宿舍101', '29d79003-f13d-40d0-829b-0f5e3378e4bd.jpg', 2, '', 0, '2025-03-03 18:05:18');
INSERT INTO `member` VALUES (22, 'AAA', 'zz1234567', '搞测试的', '男', NULL, '15555552222', '', '111', 'eaec91a6-5eb9-4bfc-9934-3f406d3a70a2.jpg', 2, '', 0, '2025-03-04 15:55:47');
INSERT INTO `member` VALUES (23, 'A888', 'zz1234567', '恩测试', '男', NULL, '15999998888', '', '武汉华南海鲜市场', 'a4c4a247-e17c-46e2-84ef-8a666487f552.png', 2, '', 0, '2025-03-04 18:13:04');
INSERT INTO `member` VALUES (24, '0001', 'zz1234567', '张小一', '男', NULL, '18811111111', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-04 17:12:27');
INSERT INTO `member` VALUES (25, '0002', 'zz1234567', '张小二', '女', NULL, '18822222222', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-04 17:12:27');
INSERT INTO `member` VALUES (26, '0003', 'zz1234567', '张小三', '男', NULL, '18833333333', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-04 17:12:27');
INSERT INTO `member` VALUES (27, '0004', 'zz1234567', '张小四', '女', NULL, '18844444444', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-04 17:12:27');
INSERT INTO `member` VALUES (28, 'test01', 'zz1234567', '测试用户01', '男', NULL, '18899999999', '', '234536', '1ddddfd4-ca7c-40d0-88ad-90afa46b76a2.jpg', 2, '', 0, '2025-03-05 17:20:27');
INSERT INTO `member` VALUES (29, '0005', 'zz1234567', '张小五', '男', NULL, '18811111115', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-05 17:30:21');
INSERT INTO `member` VALUES (30, '0006', 'zz1234567', '张小六', '女', NULL, '18822222226', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-05 17:30:21');
INSERT INTO `member` VALUES (31, '0007', 'zz1234567', '张小七', '男', NULL, '18833333337', NULL, NULL, 'nopic.jpg', 2, NULL, 0, '2025-03-05 17:30:21');
INSERT INTO `member` VALUES (32, '0008', 'zz1234567', '张小八', '女', NULL, '18844444448', NULL, NULL, 'nopic.jpg', 4, NULL, 0, '2025-03-05 17:30:21');
INSERT INTO `member` VALUES (33, 'test02', 'zz1234567', '张小丽', '女', NULL, '18899998888', '', '女生宿舍111', 'a2f61433-7ba5-4c53-bb3b-179bcb0ccad5.jpg', 2, '', 0, '2025-03-05 21:00:56');
INSERT INTO `member` VALUES (34, 'test03', 'zz1234567', '田鹏', '男', NULL, '13599998888', '', 'test', 'aea741ab-c378-4291-8f0a-fe29f0dd78dc.jpg', 2, '', 0, '2025-03-06 20:24:42');
INSERT INTO `member` VALUES (35, 'test04', 'zz1234567', '测试04', '女', NULL, '15999987777', '', 'test', 'f69d231b-cba9-4e1e-93a9-01e6c08e4338.jpg', 2, '', 0, '2025-03-06 16:35:28');
INSERT INTO `member` VALUES (36, 'test05', 'zz1234567', '张大龙', '男', NULL, '15988887777', '', 'test', '9e4d7352-4689-4c4b-ac6d-eb096defa56e.jpg', 2, '', 0, '2025-03-06 23:31:30');
INSERT INTO `member` VALUES (37, 'test06', 'zz1234567', '测试06', '男', NULL, '15888887777', '', NULL, 'nopic.jpg', NULL, '', 0, '2025-03-06 22:54:00');
INSERT INTO `member` VALUES (38, 'test07', 'zz1234567', '测试07', '男', '2024-03-25', '15999998888', '86266000@qq.com', '某路', 'nopic.jpg', NULL, '', 0, '2025-03-06 22:39:48');
INSERT INTO `member` VALUES (39, 'test08', 'zz1234567', '测试08', '男', NULL, '15999998888', '', NULL, 'nopic.jpg', NULL, '', 0, '2025-03-06 17:01:13');
INSERT INTO `member` VALUES (40, 'test09', 'zz1234567', '杨洋', '男', NULL, '15966665555', '', NULL, 'nopic.jpg', NULL, '', 0, '2025-03-06 21:21:11');
INSERT INTO `member` VALUES (41, 'test10', 'zz1234567', '测试09', '男', NULL, '15966665555', '', NULL, 'nopic.jpg', NULL, '', 0, '2025-03-11 13:20:12');
INSERT INTO `member` VALUES (42, 'admin01', '123456wu.', 'cheng', '男', NULL, '19815133485', '', NULL, 'nopic.jpg', NULL, '', 0, '2025-11-29 11:06:03');
INSERT INTO `member` VALUES (43, '1111', '19815133485wu', '程封', '男', NULL, '19815133486', 'corsor520@gmail.com', NULL, 'nopic.jpg', NULL, '1111', 0, '2025-11-29 23:33:00');

-- ----------------------------
-- Table structure for menus
-- ----------------------------
DROP TABLE IF EXISTS `menus`;
CREATE TABLE `menus`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `serno` int NULL DEFAULT NULL COMMENT '序号',
  `name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '功能名称',
  `url` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '链接地址',
  `fatherid` int NULL DEFAULT NULL COMMENT '父级ID',
  `leaf` int NULL DEFAULT NULL COMMENT '父子标识',
  `icon` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '图标代码',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 43 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '功能模块表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of menus
-- ----------------------------
INSERT INTO `menus` VALUES (1, 1, '系统管理', '无', 0, 0, 'fa fa-gears', 0);
INSERT INTO `menus` VALUES (4, 2, '业务管理', '无', 0, 1, 'fa fa-paper-plane-o', 0);
INSERT INTO `menus` VALUES (5, 1, '系统用户管理', 'sysuserlist.html', 1, 1, 'fa fa-user', 0);
INSERT INTO `menus` VALUES (6, 3, '功能模块管理', 'menuslist.html', 1, 1, 'fa fa-align-justify', 0);
INSERT INTO `menus` VALUES (7, 2, '角色管理', 'roletablist.html', 1, 1, 'fa fa-users', 0);
INSERT INTO `menus` VALUES (10, 1, '新闻资讯管理', 'newslist.html', 4, 1, 'fa fa-rss-square', 1);
INSERT INTO `menus` VALUES (11, 2, '专业管理', 'majorslist.html', 4, 1, 'fa fa-cubes', 0);
INSERT INTO `menus` VALUES (17, 3, '课程管理', 'courseslist.html', 4, 1, 'fa fa-book', 0);
INSERT INTO `menus` VALUES (19, 4, 'Banner图管理', 'bannerslist.html', 1, 1, 'fa fa-file-image-o', 0);
INSERT INTO `menus` VALUES (20, 5, '关于我们', 'aboutedit.html', 1, 1, 'fa fa-bank', 0);
INSERT INTO `menus` VALUES (22, 6, '友情链接管理', 'yqlinklist.html', 1, 1, 'fa fa-link', 0);
INSERT INTO `menus` VALUES (23, 7, '学生管理', 'memberlist.html', 1, 1, 'fa fa-child', 0);
INSERT INTO `menus` VALUES (24, 9, '论坛管理', 'bbslist.html', 1, 1, 'fa fa-twitter', 0);
INSERT INTO `menus` VALUES (26, 4, '课程章节', 'passageslist.html', 4, 1, 'fa fa-bars', 0);
INSERT INTO `menus` VALUES (27, 11, '我的学生', 'mystudentslist.html', 4, 1, 'fa fa-child', 1);
INSERT INTO `menus` VALUES (28, 12, '消息管理', 'msglist.html', 1, 1, 'fa fa-weixin', 0);
INSERT INTO `menus` VALUES (29, 7, '题库管理', 'questionslist.html', 4, 1, 'fa fa-tasks', 0);
INSERT INTO `menus` VALUES (30, 15, '真题试卷管理', 'paperslist.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (31, 9, '日志管理', 'syslog.html', 1, 1, 'fa fa-th', 0);
INSERT INTO `menus` VALUES (32, 6, '题目质疑管理', 'questionszylist.html', 4, 1, ' fa fa-stack-exchange', 0);
INSERT INTO `menus` VALUES (33, 5, '课程知识点管理', 'courseszsdlist.html', 4, 1, 'fa fa-bars', 0);
INSERT INTO `menus` VALUES (35, 8, '章节试卷随机组卷', 'papersaddforzj.html', 4, 1, 'fa fa-pencil-square-o', 1);
INSERT INTO `menus` VALUES (36, 13, '章节试卷管理', 'paperslistforzj.html', 4, 1, 'fa fa-pencil-square-o', 1);
INSERT INTO `menus` VALUES (37, 9, '作业试卷随机组卷', 'papersaddformn.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (38, 14, '作业试卷管理', 'paperslistformn.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (39, 12, '真题试卷组卷（随机）', 'papersadd.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (40, 13, '真题试卷组卷（手动）', 'papersadd.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (41, 16, '申报课题管理', 'sbktlist.html', 4, 1, 'fa fa-th', 1);
INSERT INTO `menus` VALUES (42, 10, '作业试卷手动组卷', 'papersaddforsd.html', 4, 1, 'fa fa-pencil-square-o', 0);
INSERT INTO `menus` VALUES (43, 8, '课件管理', 'coursewareslist.html', 4, 1, 'fa fa-cube', 0);

-- ----------------------------
-- Table structure for msg
-- ----------------------------
DROP TABLE IF EXISTS `msg`;
CREATE TABLE `msg`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `teacherid` int NULL DEFAULT NULL COMMENT '老师ID',
  `memberid` int NULL DEFAULT NULL COMMENT '学生ID',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '消息内容',
  `reply` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '回复内容',
  `savetime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '发送时间',
  `isread` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '已读状态',
  `flag` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标识由谁发起的消息 t老师 s学生',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 48 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '站内信' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg
-- ----------------------------
INSERT INTO `msg` VALUES (43, 9, 35, '11', '22', '2025-03-06 16:44:51', 'y', 't');
INSERT INTO `msg` VALUES (44, 9, 36, '111', '22', '2025-03-06 23:44:02', 'y', 't');
INSERT INTO `msg` VALUES (45, 9, 37, '11', '22', '2025-03-06 23:04:23', 'y', 't');
INSERT INTO `msg` VALUES (46, 9, 38, '1', '2', '2025-03-06 22:54:09', 'y', 't');
INSERT INTO `msg` VALUES (47, 10, 41, '1111', '444', '2025-03-11 13:21:52', 'y', 's');
INSERT INTO `msg` VALUES (48, 9, 41, '4545', '666', '2025-03-11 13:22:48', 'y', 't');

-- ----------------------------
-- Table structure for papers
-- ----------------------------
DROP TABLE IF EXISTS `papers`;
CREATE TABLE `papers`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `paper_title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '试题标题',
  `exam_minute` int NULL DEFAULT NULL COMMENT '考试时间',
  `total_score` decimal(10, 2) NULL DEFAULT NULL COMMENT '试卷总分',
  `courseid` int NULL DEFAULT NULL COMMENT '课程ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '组卷老师ID',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  `nycd` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '1简单难度2中等难度3复杂难度',
  `passagesid` int NULL DEFAULT NULL COMMENT '章节ID',
  `enddate` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `endtime` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '1章节试卷，2模拟试卷，3考试试卷',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `passagesid`(`passagesid` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 87 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '试卷表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of papers
-- ----------------------------
INSERT INTO `papers` VALUES (74, '测试模拟试卷一', 1, 6.00, 7, 10, 0, '', -1, '2025-04-31', NULL, '3');
INSERT INTO `papers` VALUES (75, '出张模拟卷', 1, 12.00, 7, 10, 0, '', -1, NULL, NULL, '3');
INSERT INTO `papers` VALUES (76, '出张随机组真题卷', 1, 37.00, 7, 10, 0, NULL, NULL, '2024-04-31', '10:01', '3');
INSERT INTO `papers` VALUES (77, '出张手动组直题卷', 1, 22.00, 7, 10, 0, NULL, NULL, '2024-04-31', '18:00', '3');
INSERT INTO `papers` VALUES (78, '1111111111111', 1, 6.00, 7, 10, 0, '', -1, NULL, NULL, '3');
INSERT INTO `papers` VALUES (79, 'aaaa', 1, 16.00, 7, 10, 0, NULL, NULL, '2024-04-02', '10:00', '3');
INSERT INTO `papers` VALUES (80, '111作业', 1, 5.00, 7, 10, 0, '', -1, NULL, NULL, '3');
INSERT INTO `papers` VALUES (81, '作业啊作业啊', 50, 5.00, 7, 10, 0, NULL, NULL, '', '', '3');
INSERT INTO `papers` VALUES (82, '123123123', 10, 5.00, 7, 10, 0, '', -1, NULL, NULL, '3');
INSERT INTO `papers` VALUES (83, '你要的作业也手动', 10, 5.00, 7, 10, 0, NULL, NULL, '', '', '3');
INSERT INTO `papers` VALUES (84, '搞测试的', 1, 12.00, 7, 10, 0, NULL, NULL, '2025-03-16', '16:00', '3');
INSERT INTO `papers` VALUES (85, '搞搞测试', 1, 4.00, 7, 10, 0, NULL, NULL, '2025-03-16', '20:00', '3');
INSERT INTO `papers` VALUES (86, 'cscs', 60, 16.00, 7, 10, 0, NULL, NULL, '2025-05-16', '20:00', '3');
INSERT INTO `papers` VALUES (87, 'auto', 60, 41.00, 7, 10, 0, NULL, NULL, '2025-05-17', '', '3');
INSERT INTO `papers` VALUES (88, '111', 1111, 41.00, 7, 10, 0, NULL, NULL, '2025-11-30', '00:39', '3');

-- ----------------------------
-- Table structure for papers_detail
-- ----------------------------
DROP TABLE IF EXISTS `papers_detail`;
CREATE TABLE `papers_detail`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `paperid` int NULL DEFAULT NULL COMMENT '试卷主表ID',
  `qno` int NULL DEFAULT NULL COMMENT '试题序号',
  `questionid` int NULL DEFAULT NULL COMMENT '试题ID',
  `type` int NULL DEFAULT NULL COMMENT '试题类型1、2：选择题；3：判断题',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `paperid`(`paperid` ASC) USING BTREE,
  CONSTRAINT `papers_detail_ibfk_1` FOREIGN KEY (`paperid`) REFERENCES `papers` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 570 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '试卷明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of papers_detail
-- ----------------------------
INSERT INTO `papers_detail` VALUES (512, 74, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (513, 74, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (514, 74, 3, 348, 3);
INSERT INTO `papers_detail` VALUES (515, 75, 1, 351, 1);
INSERT INTO `papers_detail` VALUES (516, 75, 2, 346, 1);
INSERT INTO `papers_detail` VALUES (517, 75, 3, 347, 2);
INSERT INTO `papers_detail` VALUES (518, 75, 4, 352, 2);
INSERT INTO `papers_detail` VALUES (519, 75, 5, 353, 3);
INSERT INTO `papers_detail` VALUES (520, 75, 6, 348, 3);
INSERT INTO `papers_detail` VALUES (521, 76, 1, 351, 1);
INSERT INTO `papers_detail` VALUES (522, 76, 2, 352, 2);
INSERT INTO `papers_detail` VALUES (523, 76, 3, 353, 3);
INSERT INTO `papers_detail` VALUES (524, 76, 4, 348, 3);
INSERT INTO `papers_detail` VALUES (525, 76, 5, 354, 5);
INSERT INTO `papers_detail` VALUES (526, 76, 6, 349, 5);
INSERT INTO `papers_detail` VALUES (527, 76, 7, 355, 4);
INSERT INTO `papers_detail` VALUES (528, 76, 8, 350, 4);
INSERT INTO `papers_detail` VALUES (529, 77, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (530, 77, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (531, 77, 3, 353, 3);
INSERT INTO `papers_detail` VALUES (532, 77, 4, 348, 3);
INSERT INTO `papers_detail` VALUES (533, 77, 5, 354, 5);
INSERT INTO `papers_detail` VALUES (534, 77, 6, 355, 4);
INSERT INTO `papers_detail` VALUES (535, 78, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (536, 78, 2, 352, 2);
INSERT INTO `papers_detail` VALUES (537, 78, 3, 348, 3);
INSERT INTO `papers_detail` VALUES (538, 79, 1, 351, 1);
INSERT INTO `papers_detail` VALUES (539, 79, 2, 352, 2);
INSERT INTO `papers_detail` VALUES (540, 79, 3, 353, 3);
INSERT INTO `papers_detail` VALUES (541, 79, 4, 350, 4);
INSERT INTO `papers_detail` VALUES (542, 80, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (543, 80, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (544, 81, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (545, 81, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (546, 82, 1, 351, 1);
INSERT INTO `papers_detail` VALUES (547, 82, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (548, 83, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (549, 83, 2, 347, 2);
INSERT INTO `papers_detail` VALUES (550, 84, 1, 364, 1);
INSERT INTO `papers_detail` VALUES (551, 84, 2, 355, 4);
INSERT INTO `papers_detail` VALUES (552, 85, 1, 364, 1);
INSERT INTO `papers_detail` VALUES (553, 85, 2, 351, 1);
INSERT INTO `papers_detail` VALUES (554, 86, 1, 365, 1);
INSERT INTO `papers_detail` VALUES (555, 86, 2, 364, 1);
INSERT INTO `papers_detail` VALUES (556, 86, 3, 351, 1);
INSERT INTO `papers_detail` VALUES (557, 86, 4, 352, 2);
INSERT INTO `papers_detail` VALUES (558, 86, 5, 353, 3);
INSERT INTO `papers_detail` VALUES (559, 86, 6, 348, 3);
INSERT INTO `papers_detail` VALUES (560, 86, 7, 349, 5);
INSERT INTO `papers_detail` VALUES (561, 87, 1, 346, 1);
INSERT INTO `papers_detail` VALUES (562, 87, 2, 365, 1);
INSERT INTO `papers_detail` VALUES (563, 87, 3, 351, 1);
INSERT INTO `papers_detail` VALUES (564, 87, 4, 347, 2);
INSERT INTO `papers_detail` VALUES (565, 87, 5, 348, 3);
INSERT INTO `papers_detail` VALUES (566, 87, 6, 353, 3);
INSERT INTO `papers_detail` VALUES (567, 87, 7, 354, 5);
INSERT INTO `papers_detail` VALUES (568, 87, 8, 349, 5);
INSERT INTO `papers_detail` VALUES (569, 87, 9, 355, 4);
INSERT INTO `papers_detail` VALUES (570, 87, 10, 350, 4);
INSERT INTO `papers_detail` VALUES (571, 88, 1, 365, 1);
INSERT INTO `papers_detail` VALUES (572, 88, 2, 364, 1);
INSERT INTO `papers_detail` VALUES (573, 88, 3, 351, 1);
INSERT INTO `papers_detail` VALUES (574, 88, 4, 352, 2);
INSERT INTO `papers_detail` VALUES (575, 88, 5, 353, 3);
INSERT INTO `papers_detail` VALUES (576, 88, 6, 348, 3);
INSERT INTO `papers_detail` VALUES (577, 88, 7, 354, 5);
INSERT INTO `papers_detail` VALUES (578, 88, 8, 349, 5);
INSERT INTO `papers_detail` VALUES (579, 88, 9, 355, 4);
INSERT INTO `papers_detail` VALUES (580, 88, 10, 350, 4);

-- ----------------------------
-- Table structure for passages
-- ----------------------------
DROP TABLE IF EXISTS `passages`;
CREATE TABLE `passages`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `serno` int NULL DEFAULT NULL COMMENT '章节号',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '章节标题',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '章节内容',
  `courseid` int NULL DEFAULT NULL COMMENT '课程ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '老师ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '课程章节表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of passages
-- ----------------------------
INSERT INTO `passages` VALUES (22, 1, '第一章', '<p style=\"text-indent:2em;\">\n	第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容\n</p>\n<p style=\"text-indent:2em;\">\n	第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容第一章内容\n</p>', 7, 10);
INSERT INTO `passages` VALUES (24, 2, '第二章', '<p style=\"text-indent:2em;\">\n	第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容第二章内容\n</p>', 7, 10);
INSERT INTO `passages` VALUES (25, 3, '第三章', '<p style=\"text-indent:2em;\">\n	第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容第三章内容\n</p>', 7, 10);
INSERT INTO `passages` VALUES (26, 4, '第四章', '<p style=\"text-indent:2em;\">\n	第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容\n</p>\n<p style=\"text-indent:2em;\">\n	第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容第四章内容\n</p>', 7, 10);

-- ----------------------------
-- Table structure for permissions
-- ----------------------------
DROP TABLE IF EXISTS `permissions`;
CREATE TABLE `permissions`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `roleid` int NULL DEFAULT NULL COMMENT '角色ID',
  `menuid` int NULL DEFAULT NULL COMMENT '功能ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 403 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '角色授权表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of permissions
-- ----------------------------
INSERT INTO `permissions` VALUES (43, 3, 1);
INSERT INTO `permissions` VALUES (44, 3, 5);
INSERT INTO `permissions` VALUES (45, 3, 7);
INSERT INTO `permissions` VALUES (327, 5, 1);
INSERT INTO `permissions` VALUES (328, 5, 23);
INSERT INTO `permissions` VALUES (329, 5, 4);
INSERT INTO `permissions` VALUES (330, 5, 17);
INSERT INTO `permissions` VALUES (331, 5, 26);
INSERT INTO `permissions` VALUES (332, 5, 33);
INSERT INTO `permissions` VALUES (333, 5, 32);
INSERT INTO `permissions` VALUES (334, 5, 29);
INSERT INTO `permissions` VALUES (335, 5, 35);
INSERT INTO `permissions` VALUES (336, 5, 37);
INSERT INTO `permissions` VALUES (337, 5, 39);
INSERT INTO `permissions` VALUES (338, 5, 40);
INSERT INTO `permissions` VALUES (339, 5, 36);
INSERT INTO `permissions` VALUES (340, 5, 38);
INSERT INTO `permissions` VALUES (341, 5, 30);
INSERT INTO `permissions` VALUES (378, 1, 1);
INSERT INTO `permissions` VALUES (379, 1, 5);
INSERT INTO `permissions` VALUES (380, 1, 7);
INSERT INTO `permissions` VALUES (381, 1, 6);
INSERT INTO `permissions` VALUES (382, 1, 19);
INSERT INTO `permissions` VALUES (383, 1, 20);
INSERT INTO `permissions` VALUES (384, 1, 22);
INSERT INTO `permissions` VALUES (385, 1, 23);
INSERT INTO `permissions` VALUES (386, 1, 24);
INSERT INTO `permissions` VALUES (387, 1, 31);
INSERT INTO `permissions` VALUES (388, 1, 28);
INSERT INTO `permissions` VALUES (389, 2, 1);
INSERT INTO `permissions` VALUES (390, 2, 28);
INSERT INTO `permissions` VALUES (391, 2, 4);
INSERT INTO `permissions` VALUES (392, 2, 17);
INSERT INTO `permissions` VALUES (393, 2, 26);
INSERT INTO `permissions` VALUES (394, 2, 33);
INSERT INTO `permissions` VALUES (395, 2, 32);
INSERT INTO `permissions` VALUES (396, 2, 29);
INSERT INTO `permissions` VALUES (397, 2, 43);
INSERT INTO `permissions` VALUES (398, 2, 37);
INSERT INTO `permissions` VALUES (399, 2, 42);
INSERT INTO `permissions` VALUES (400, 2, 39);
INSERT INTO `permissions` VALUES (401, 2, 40);
INSERT INTO `permissions` VALUES (402, 2, 38);
INSERT INTO `permissions` VALUES (403, 2, 30);

-- ----------------------------
-- Table structure for questions
-- ----------------------------
DROP TABLE IF EXISTS `questions`;
CREATE TABLE `questions`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '试题标题',
  `type` int NULL DEFAULT NULL COMMENT '题目类型 1：单选 2：多选 3：判断',
  `score` double NULL DEFAULT NULL COMMENT '分值',
  `answer` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '标题答案',
  `jx` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '题型解析',
  `courseid` int NULL DEFAULT NULL COMMENT '课程ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '出题老师ID',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  `nycd` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '1简单难度2中等难度3复杂难度',
  `passagesid` int NULL DEFAULT NULL COMMENT '章节ID',
  `zsdid` int NULL DEFAULT NULL COMMENT '知识点ID',
  `stflag` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '作业试题、考试试题标记',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `passagesid`(`passagesid` ASC) USING BTREE,
  CONSTRAINT `questions_ibfk_1` FOREIGN KEY (`passagesid`) REFERENCES `passages` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 365 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '题目主表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questions
-- ----------------------------
INSERT INTO `questions` VALUES (346, '测试单选题', 1, 2, 'A', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '1');
INSERT INTO `questions` VALUES (347, '测试多选题', 2, 3, 'AB', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '1');
INSERT INTO `questions` VALUES (348, '测试判断题', 3, 1, '正确', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (349, '测试填空填', 5, 5, '花木成畦手自栽', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (350, '测试简答题', 4, 10, '测试简答题测试简答题测试简答题测试简答题测试简答题', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (351, '测试单选题测试单选题', 1, 2, 'A', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (352, '测试多选题测试多选题', 2, 3, 'ABCD', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (353, '测试判断题测试判断题', 3, 1, '正确', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (354, '测试填空填测试填空填', 5, 5, '测试填空填测试填空填测试填空填测试填空填', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (355, '测试简答题测试简答题', 4, 10, '答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案答案', '题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析题型解析', 7, 10, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (356, 'test01添加的单选题', 1, 2, 'A', 'aadd', 7, -28, 0, '1', 22, 28, '2');
INSERT INTO `questions` VALUES (357, 'aaaa', 1, 3, 'A', 'fsdfsdf', 7, -28, 0, '1', 22, 28, '2');
INSERT INTO `questions` VALUES (358, 'bbb111', 1, 2, 'A', 'werwerwe111222', 7, -28, 0, '1', 22, 28, '2');
INSERT INTO `questions` VALUES (359, '1', 1, 1, 'B', '234', 7, -28, 1, '1', 22, 28, '2');
INSERT INTO `questions` VALUES (360, '搞判断题试试', 3, 1, '正确', 'asdfaa', 7, -28, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (361, '我的题一', 1, 2, 'A', 'AAAA', 7, -39, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (362, '我的题二', 2, 3, 'AB', '1111', 7, -39, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (363, '我的题三', 3, 1, '正确', '123123', 7, -39, 0, '1', 22, 24, '2');
INSERT INTO `questions` VALUES (364, '二测试', 1, 2, 'A', '24536345', 7, 10, 0, '1', 24, 25, '2');
INSERT INTO `questions` VALUES (365, '测试题', 1, 2, 'A', '121212', 7, 10, 0, '1', 25, 26, '2');

-- ----------------------------
-- Table structure for questions_detail
-- ----------------------------
DROP TABLE IF EXISTS `questions_detail`;
CREATE TABLE `questions_detail`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `questionid` int NULL DEFAULT NULL COMMENT '试题ID',
  `options` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '选项',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '选项内容',
  `istrue` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '是否正确答案',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `questionid`(`questionid` ASC) USING BTREE,
  CONSTRAINT `questions_detail_ibfk_1` FOREIGN KEY (`questionid`) REFERENCES `questions` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 1324 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '试题选项表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questions_detail
-- ----------------------------
INSERT INTO `questions_detail` VALUES (1251, 346, 'A', '选项A', 'true');
INSERT INTO `questions_detail` VALUES (1252, 346, 'B', '选项B', '');
INSERT INTO `questions_detail` VALUES (1253, 346, 'C', '选项C', '');
INSERT INTO `questions_detail` VALUES (1254, 346, 'D', '选项D', '');
INSERT INTO `questions_detail` VALUES (1255, 347, 'A', '1111', 'true');
INSERT INTO `questions_detail` VALUES (1256, 347, 'B', '2222', 'true');
INSERT INTO `questions_detail` VALUES (1257, 347, 'C', '3333', '');
INSERT INTO `questions_detail` VALUES (1258, 347, 'D', '4444', '');
INSERT INTO `questions_detail` VALUES (1259, 348, '正确', 'AAAAAAA', 'true');
INSERT INTO `questions_detail` VALUES (1260, 348, '错误', 'BBBBBBB', '');
INSERT INTO `questions_detail` VALUES (1261, 351, 'A', 'QQQQ', 'true');
INSERT INTO `questions_detail` VALUES (1262, 351, 'B', '2222', '');
INSERT INTO `questions_detail` VALUES (1263, 351, 'C', 'EEEE', '');
INSERT INTO `questions_detail` VALUES (1264, 351, 'D', 'RRRR', '');
INSERT INTO `questions_detail` VALUES (1265, 352, 'A', 'TTTT', 'true');
INSERT INTO `questions_detail` VALUES (1266, 352, 'B', 'RRRR', 'true');
INSERT INTO `questions_detail` VALUES (1267, 352, 'C', 'GGGG', 'true');
INSERT INTO `questions_detail` VALUES (1268, 352, 'D', 'FFFF', 'true');
INSERT INTO `questions_detail` VALUES (1269, 353, '正确', 'KKK', 'true');
INSERT INTO `questions_detail` VALUES (1270, 353, '错误', 'HHH', '');
INSERT INTO `questions_detail` VALUES (1271, 356, 'A', '11', 'true');
INSERT INTO `questions_detail` VALUES (1272, 356, 'B', '22', '');
INSERT INTO `questions_detail` VALUES (1273, 356, 'C', '33', '');
INSERT INTO `questions_detail` VALUES (1274, 356, 'D', '44', '');
INSERT INTO `questions_detail` VALUES (1275, 357, 'A', '22', 'true');
INSERT INTO `questions_detail` VALUES (1276, 357, 'B', '33', '');
INSERT INTO `questions_detail` VALUES (1277, 357, 'C', '44', '');
INSERT INTO `questions_detail` VALUES (1278, 357, 'D', '55', '');
INSERT INTO `questions_detail` VALUES (1291, 359, 'A', '11', '');
INSERT INTO `questions_detail` VALUES (1292, 359, 'B', '233', 'true');
INSERT INTO `questions_detail` VALUES (1293, 359, 'C', '134', '');
INSERT INTO `questions_detail` VALUES (1294, 359, 'D', '1', '');
INSERT INTO `questions_detail` VALUES (1299, 358, 'A', 'asdf', 'true');
INSERT INTO `questions_detail` VALUES (1300, 358, 'B', 'ghdfgh', '');
INSERT INTO `questions_detail` VALUES (1301, 358, 'C', 'fgjfgdhfg', '');
INSERT INTO `questions_detail` VALUES (1302, 358, 'D', 'dfgdfg', '');
INSERT INTO `questions_detail` VALUES (1305, 360, '正确', 'aaaa', 'true');
INSERT INTO `questions_detail` VALUES (1306, 360, '错误', 'bbbb', '');
INSERT INTO `questions_detail` VALUES (1307, 361, 'A', 'AAA', 'true');
INSERT INTO `questions_detail` VALUES (1308, 361, 'B', 'BBB', '');
INSERT INTO `questions_detail` VALUES (1309, 361, 'C', 'CCC', '');
INSERT INTO `questions_detail` VALUES (1310, 361, 'D', 'DDD', '');
INSERT INTO `questions_detail` VALUES (1311, 362, 'A', '111', 'true');
INSERT INTO `questions_detail` VALUES (1312, 362, 'B', '222', 'true');
INSERT INTO `questions_detail` VALUES (1313, 362, 'C', '333', '');
INSERT INTO `questions_detail` VALUES (1314, 362, 'D', '444', '');
INSERT INTO `questions_detail` VALUES (1315, 363, '正确', 'qqq', 'true');
INSERT INTO `questions_detail` VALUES (1316, 363, '错误', 'www', '');
INSERT INTO `questions_detail` VALUES (1317, 364, 'A', '二测试二测试', 'true');
INSERT INTO `questions_detail` VALUES (1318, 364, 'B', '44456', '');
INSERT INTO `questions_detail` VALUES (1319, 364, 'C', '6767', '');
INSERT INTO `questions_detail` VALUES (1320, 364, 'D', '65756', '');
INSERT INTO `questions_detail` VALUES (1321, 365, 'A', '1111', 'true');
INSERT INTO `questions_detail` VALUES (1322, 365, 'B', '2222', '');
INSERT INTO `questions_detail` VALUES (1323, 365, 'C', '3333', '');
INSERT INTO `questions_detail` VALUES (1324, 365, 'D', '4444', '');

-- ----------------------------
-- Table structure for questionszy
-- ----------------------------
DROP TABLE IF EXISTS `questionszy`;
CREATE TABLE `questionszy`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `studentid` int NULL DEFAULT NULL COMMENT '学生ID',
  `questionsid` int NULL DEFAULT NULL COMMENT '题目ID',
  `teacherid` int NULL DEFAULT NULL COMMENT '出师老师ID',
  `note` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '质疑内容',
  `reply` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '题目质疑表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questionszy
-- ----------------------------
INSERT INTO `questionszy` VALUES (1, 41, 346, 10, '1212', NULL);

-- ----------------------------
-- Table structure for roletab
-- ----------------------------
DROP TABLE IF EXISTS `roletab`;
CREATE TABLE `roletab`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `rolename` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '角色名',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of roletab
-- ----------------------------
INSERT INTO `roletab` VALUES (1, '超级管理员', 0);
INSERT INTO `roletab` VALUES (2, '老师', 0);

-- ----------------------------
-- Table structure for sbkt
-- ----------------------------
DROP TABLE IF EXISTS `sbkt`;
CREATE TABLE `sbkt`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `courseid` int NULL DEFAULT NULL,
  `teacherid` int NULL DEFAULT NULL,
  `note` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  `memberid` int NULL DEFAULT NULL,
  `flag` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sbkt
-- ----------------------------
INSERT INTO `sbkt` VALUES (1, '测试一下申报', 7, 10, '<embed src=\"/vuefanzhuankt/attached/media/20240421/20240421205242_35.mp4\" type=\"\" width=\"550\" height=\"400\" autostart=\"false\" loop=\"true\" />', 28, '优秀');
INSERT INTO `sbkt` VALUES (3, '申报个题', 7, 10, '<p>\n	<embed src=\"/vuefanzhuankt/attached/media/20240421/20240421212319_88.mp4\" type=\"\" width=\"550\" height=\"400\" autostart=\"false\" loop=\"true\" />\n</p>', 40, '优秀');

-- ----------------------------
-- Table structure for sentiment_dataset
-- ----------------------------
DROP TABLE IF EXISTS `sentiment_dataset`;
CREATE TABLE `sentiment_dataset`  (
  `dataset_id` bigint NOT NULL AUTO_INCREMENT COMMENT '数据集ID',
  `dataset_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '数据集名称',
  `dataset_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '数据集类型(TEXT/IMAGE/AUDIO)',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据集描述',
  `file_count` int NULL DEFAULT 0 COMMENT '文件数量',
  `tag_list` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '标签列表(JSON数组)',
  `creator_id` bigint NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`dataset_id`) USING BTREE,
  INDEX `idx_dataset_type`(`dataset_type` ASC) USING BTREE,
  INDEX `idx_creator_id`(`creator_id` ASC) USING BTREE,
  CONSTRAINT `fk_dataset_creator` FOREIGN KEY (`creator_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '情感分析数据集表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sentiment_dataset
-- ----------------------------
INSERT INTO `sentiment_dataset` VALUES (1, '中文情感分析数据集', 'TEXT', '包含中文文本的情感分析训练数据', 2, NULL, 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset` VALUES (2, '面部表情识别数据集', 'IMAGE', '包含人脸表情图像的训练数据', 2, NULL, 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset` VALUES (3, '语音情感识别数据集', 'AUDIO', '包含语音样本的情感分析训练数据', 2, NULL, 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');

-- ----------------------------
-- Table structure for sentiment_dataset_file
-- ----------------------------
DROP TABLE IF EXISTS `sentiment_dataset_file`;
CREATE TABLE `sentiment_dataset_file`  (
  `file_id` bigint NOT NULL AUTO_INCREMENT COMMENT '文件ID',
  `dataset_id` bigint NOT NULL COMMENT '数据集ID',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件名',
  `original_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原始文件名',
  `file_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件路径',
  `file_size` bigint NULL DEFAULT NULL COMMENT '文件大小(字节)',
  `file_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件类型',
  `sentiment_label` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '情感标签(POSITIVE/NEGATIVE/NEUTRAL)',
  `confidence` decimal(5, 2) NULL DEFAULT NULL COMMENT '置信度',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `upload_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
  PRIMARY KEY (`file_id`) USING BTREE,
  INDEX `idx_dataset_id`(`dataset_id` ASC) USING BTREE,
  INDEX `idx_sentiment_label`(`sentiment_label` ASC) USING BTREE,
  CONSTRAINT `fk_dataset_file_dataset` FOREIGN KEY (`dataset_id`) REFERENCES `sentiment_dataset` (`dataset_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '情感分析数据集文件表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sentiment_dataset_file
-- ----------------------------
INSERT INTO `sentiment_dataset_file` VALUES (1, 1, 'text_001.txt', 'positive_review.txt', '/datasets/text/positive_review.txt', 1024, 'text/plain', 'POSITIVE', 0.95, NULL, '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset_file` VALUES (2, 1, 'text_002.txt', 'negative_review.txt', '/datasets/text/negative_review.txt', 1024, 'text/plain', 'NEGATIVE', 0.92, NULL, '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset_file` VALUES (3, 2, 'image_001.jpg', 'happy_face.jpg', '/datasets/image/happy_face.jpg', 204800, 'image/jpeg', 'POSITIVE', 0.88, NULL, '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset_file` VALUES (4, 2, 'image_002.jpg', 'sad_face.jpg', '/datasets/image/sad_face.jpg', 180224, 'image/jpeg', 'NEGATIVE', 0.91, NULL, '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset_file` VALUES (5, 3, 'audio_001.wav', 'happy_voice.wav', '/datasets/audio/happy_voice.wav', 1048576, 'audio/wav', 'POSITIVE', 0.87, NULL, '2025-11-13 20:50:00');
INSERT INTO `sentiment_dataset_file` VALUES (6, 3, 'audio_002.wav', 'sad_voice.wav', '/datasets/audio/sad_voice.wav', 917504, 'audio/wav', 'NEGATIVE', 0.89, NULL, '2025-11-13 20:50:00');

-- ----------------------------
-- Table structure for sentiment_model_config
-- ----------------------------
DROP TABLE IF EXISTS `sentiment_model_config`;
CREATE TABLE `sentiment_model_config`  (
  `config_id` bigint NOT NULL AUTO_INCREMENT COMMENT '配置ID',
  `model_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '模型类型(TEXT/IMAGE/AUDIO/MULTIMODAL)',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置键',
  `config_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '配置值',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '配置描述',
  `is_active` tinyint(1) NULL DEFAULT 1 COMMENT '是否激活',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`config_id`) USING BTREE,
  UNIQUE INDEX `uk_model_config`(`model_type` ASC, `config_key` ASC) USING BTREE,
  INDEX `idx_model_type`(`model_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '情感分析模型配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sentiment_model_config
-- ----------------------------
INSERT INTO `sentiment_model_config` VALUES (1, 'TEXT', '文本模型名称', 'model.name', 'bert-base-chinese', '默认文本情感分析模型', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (2, 'TEXT', '文本模型路径', 'model.path', '/models/bert-base-chinese', '文本模型文件路径', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (3, 'IMAGE', '图像模型名称', 'model.name', 'resnet50', '默认图像情感分析模型', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (4, 'IMAGE', '图像模型路径', 'model.path', '/models/resnet50', '图像模型文件路径', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (5, 'AUDIO', '音频模型名称', 'model.name', 'wav2vec2', '默认音频情感分析模型', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (6, 'AUDIO', '音频模型路径', 'model.path', '/models/wav2vec2', '音频模型文件路径', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (7, 'MULTIMODAL', '融合策略', 'fusion.strategy', 'weighted', '多模态融合策略', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_model_config` VALUES (8, 'MULTIMODAL', '权重配置', 'fusion.weights', '{\"text\": 0.4, \"image\": 0.3, \"audio\": 0.3}', '各模态权重配置', 1, '2025-11-13 20:50:00', NULL);

-- ----------------------------
-- Table structure for sentiment_training_task
-- ----------------------------
DROP TABLE IF EXISTS `sentiment_training_task`;
CREATE TABLE `sentiment_training_task`  (
  `task_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `task_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `model_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '模型类型(TEXT/IMAGE/AUDIO/MULTIMODAL)',
  `dataset_ids` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '数据集ID列表(JSON数组)',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PENDING' COMMENT '任务状态(PENDING/RUNNING/COMPLETED/FAILED)',
  `progress` int NULL DEFAULT 0 COMMENT '进度(0-100)',
  `config_json` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '训练配置(JSON)',
  `result_json` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '训练结果(JSON)',
  `start_time` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `creator_id` bigint NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`task_id`) USING BTREE,
  INDEX `idx_model_type`(`model_type` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_creator_id`(`creator_id` ASC) USING BTREE,
  CONSTRAINT `fk_task_creator` FOREIGN KEY (`creator_id`) REFERENCES `sys_user` (`user_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '情感分析训练任务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sentiment_training_task
-- ----------------------------
INSERT INTO `sentiment_training_task` VALUES (1, '文本情感分析模型训练', 'TEXT', '[1]', 'COMPLETED', 100, '{\"epochs\": 10, \"batch_size\": 32, \"learning_rate\": 0.001}', NULL, '2024-01-15 10:30:00', '2024-01-15 12:30:00', 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_training_task` VALUES (2, '图像情感分析模型训练', 'IMAGE', '[2]', 'RUNNING', 65, '{\"epochs\": 20, \"batch_size\": 16, \"learning_rate\": 0.0001}', NULL, '2024-01-20 09:15:00', NULL, 1, '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sentiment_training_task` VALUES (3, '音频情感分析模型训练', 'AUDIO', '[3]', 'PENDING', 0, '{\"epochs\": 15, \"batch_size\": 8, \"learning_rate\": 0.0005}', NULL, NULL, NULL, 2, '2025-11-13 20:50:00', '2025-11-13 20:50:00');

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '序号',
  `username` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `method` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '方法名',
  `params` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '参数',
  `ip` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `create_date` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '类型 ： 查询、新增等等',
  `model` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '模块',
  `result` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  `description` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `url` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '请求url',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 83 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '操作日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (60, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-03-10 16:17:03', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (61, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-10 16:17:26', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (62, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-10 16:18:05', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (63, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-03-10 16:25:02', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (64, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-10 16:25:37', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (65, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-10 17:18:00', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (66, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:19:12', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (67, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:22:07', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (68, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:22:14', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (69, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:22:26', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (70, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:22:42', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (71, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:23:17', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (72, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:23:22', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (73, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:28:53', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (74, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:28:54', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (75, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:29:06', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (76, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-03-11 13:29:20', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (77, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:15:16', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (78, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:15:31', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (79, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:15:55', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (80, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:16:25', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (81, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:50:00', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (82, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:50:29', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (83, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-04-19 18:50:36', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (84, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"12345678wu\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-11-29 11:24:48', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"12345678wu\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (85, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-11-29 11:25:27', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"12345678wu\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (86, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-11-29 11:25:47', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"12345678wu\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');
INSERT INTO `sys_log` VALUES (87, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-11-29 11:29:18', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (88, 't001', 'com.it.controller.SysuserController.update', '{\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":\"10\"}', '0:0:0:0:0:0:0:1', '2025-11-29 11:30:42', '更新', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"coursesList\":[{\"books\":\"1212\",\"content\":\"121212\",\"delstatus\":1,\"filename\":\"c1766eef-c6e1-4525-ae33-32a50b0bc018.jpg\",\"finishCount\":0,\"id\":9,\"majorid\":2,\"memberid\":0,\"name\":\"可以自己加课程\",\"teacherid\":10,\"totalJdtNum\":0,\"totalSingleNum\":0,\"totalTaskCount\":0,\"totalTktNum\":0,\"totaljudgmentalNum\":0,\"totalmultipleNum\":0},{\"books\":\"《111》，《222》，《333》\",\"content\":\"<p style=\\\"text-indent:2em;\\\">\\n\\t民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍民法课程介绍\\n</p>\\n<p style=\\\"text-indent:2em;\\\">\\n\\t<br />\\n</p>\",\"delstatus\":0,\"filename\":\"5fdb4cb0-b36c-4018-bdcb-b0b4268abcd8.jpg\",\"finishCount\":0,\"id\":7,\"majorid\":2,\"memberid\":0,\"name\":\"CCNA\",\"teacherid\":10,\"totalJdtNum\":0,\"totalSingleNum\":0,\"totalTaskCount\":0,\"totalTktNum\":0,\"totaljudgmentalNum\":0,\"totalmultipleNum\":0}],\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"修改成功\",\"status\":\"140\"}', '更新用户', '/stucjfxrxfzsys/sysuser/update');
INSERT INTO `sys_log` VALUES (89, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-11-29 23:38:35', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (90, 't001', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"t001\"}', '0:0:0:0:0:0:0:1', '2025-11-29 23:39:03', '查询', '用户模块', '{\"data\":{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (91, 'admin', 'com.it.controller.SysuserController.sysuserLogin', '{\"upass\":\"123\",\"uname\":\"admin\"}', '0:0:0:0:0:0:0:1', '2025-11-30 00:21:03', '查询', '用户模块', '{\"data\":{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"},\"msg\":\"查询成功\",\"status\":\"110\"}', '后台用户登录', '/stucjfxrxfzsys/sysuser/sysuserLogin');
INSERT INTO `sys_log` VALUES (92, 'admin', 'com.it.controller.SysuserController.selectPage', '{\"start\":\"1\",\"limit\":\"10\",\"tname\":\"\"}', '0:0:0:0:0:0:0:1', '2025-11-30 00:21:18', '查询', '用户模块', '{\"data\":{\"content\":[{\"content\":\"123123\",\"delstatus\":0,\"filename\":\"e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg\",\"id\":11,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"女\",\"tel\":\"15999997777\",\"tname\":\"陈老师\",\"uname\":\"t002\",\"upass\":\"123\"},{\"content\":\"<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>\",\"delstatus\":0,\"filename\":\"61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg\",\"id\":10,\"roleid\":2,\"roletab\":{\"delstatus\":0,\"id\":2,\"rolename\":\"老师\"},\"sex\":\"男\",\"tel\":\"15999995555\",\"tname\":\"陈老师\",\"uname\":\"t001\",\"upass\":\"123\"},{\"delstatus\":0,\"filename\":\"bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg\",\"id\":9,\"roleid\":1,\"roletab\":{\"delstatus\":0,\"id\":1,\"rolename\":\"超级管理员\"},\"sex\":\"男\",\"tel\":\"13888888887\",\"tname\":\"老李\",\"uname\":\"admin\",\"upass\":\"123\"}],\"pageNum\":1,\"pageSize\":10,\"totalPages\":1,\"totalSize\":3},\"msg\":\"查询成功\",\"status\":\"110\"}', '查询用户列表', '/stucjfxrxfzsys/sysuser/selectPage');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `account_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账户名',
  `password` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `nickname` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '扩大长度避免超长',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `status` int NULL DEFAULT 1 COMMENT '状态(0-禁用,1-正常)',
  `role` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'user' COMMENT '角色',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `uk_account_name`(`account_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '$2a$10$7JB720yubVSOfvVWdceIse.4Q5uMkT9hCpEH8fKJf7K4XDiCxV7qG', '管理员', 'admin@example.com', NULL, 1, 'admin', '2025-11-13 20:50:00', '2025-11-13 20:50:00');
INSERT INTO `sys_user` VALUES (2, 'user', '$2a$10$7JB720yubVSOfvVWdceIse.4Q5uMkT9hCpEH8fKJf7K4XDiCxV7qG', '普通用户', 'user@example.com', NULL, 1, 'user', '2025-11-13 20:50:00', '2025-11-13 20:50:00');

-- ----------------------------
-- Table structure for sysuser
-- ----------------------------
DROP TABLE IF EXISTS `sysuser`;
CREATE TABLE `sysuser`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `uname` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '登录名',
  `upass` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '密码',
  `tname` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sex` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '性别',
  `tel` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '电话',
  `filename` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '头像图片',
  `roleid` int NULL DEFAULT NULL COMMENT '权限ID',
  `delstatus` int NULL DEFAULT NULL COMMENT '删除状态 0:正常; 1:已删除',
  `content` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '后台系统用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sysuser
-- ----------------------------
INSERT INTO `sysuser` VALUES (9, 'admin', '123', '老李', '男', '13888888887', 'bd36bb7f-7748-4c7a-833e-bc33386c275a.jpg', 1, 0, NULL);
INSERT INTO `sysuser` VALUES (10, 't001', '123', '陈老师', '男', '15999995555', '61fbe89f-9326-443c-b571-07ee0e4c69d1.jpg', 2, 0, '<span>陈老师介绍</span><span>陈老师介绍</span><span>陈老师介绍</span>');
INSERT INTO `sysuser` VALUES (11, 't002', '123', '陈老师', '女', '15999997777', 'e51f8298-3fe9-4609-9f2f-452c2a70a72d.jpg', 2, 0, '123123');

-- ----------------------------
-- Table structure for yqlink
-- ----------------------------
DROP TABLE IF EXISTS `yqlink`;
CREATE TABLE `yqlink`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '链接名称',
  `linkurl` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '链接地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '友情链接' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yqlink
-- ----------------------------
INSERT INTO `yqlink` VALUES (1, '百度', 'http://www.baidu.com');
INSERT INTO `yqlink` VALUES (2, '新浪', 'http://www.sina.com');

SET FOREIGN_KEY_CHECKS = 1;
