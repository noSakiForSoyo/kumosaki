/*
 Navicat Premium Dump SQL

 Source Server         : qin
 Source Server Type    : MySQL
 Source Server Version : 80043 (8.0.43)
 Source Host           : localhost:3306
 Source Schema         : dlyk

 Target Server Type    : MySQL
 Target Server Version : 80043 (8.0.43)
 File Encoding         : 65001

 Date: 03/05/2026 23:39:56
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_article
-- ----------------------------
DROP TABLE IF EXISTS `t_article`;
CREATE TABLE `t_article`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '作者ID',
  `user_avater` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `article_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文章标题',
  `article_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文章内容（Markdown）',
  `article_summary` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文章摘要',
  `article_cover` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '封面图',
  `category_id` bigint NULL DEFAULT NULL COMMENT '分类ID',
  `is_top` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否置顶（1是 0否）',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态（1已发布 2草稿）',
  `views` int NOT NULL DEFAULT 0 COMMENT '浏览量',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE,
  INDEX `idx_is_top`(`is_top` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文章表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_article
-- ----------------------------
INSERT INTO `t_article` VALUES (1, 1, NULL, 'a', 'dasdas', '阿三大苏打·', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 1, 0, 1, 8, '2026-04-14 16:53:58', '2026-04-26 12:04:58', 0);
INSERT INTO `t_article` VALUES (2, 1, NULL, 'b', '正文', '阿三大苏打·', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 1, 0, 1, 1, '2026-04-14 16:53:58', '2026-05-03 19:57:43', 1);
INSERT INTO `t_article` VALUES (3, 1, NULL, 'c', '正文', '阿三大苏打·', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 1, 0, 1, 4, '2026-04-14 16:53:58', '2026-04-25 18:30:32', 0);
INSERT INTO `t_article` VALUES (4, 1, NULL, 'd', '正文', '阿三大苏打·', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 1, 0, 1, 0, '2026-04-14 16:53:58', '2026-04-26 12:05:03', 0);
INSERT INTO `t_article` VALUES (5, 1, NULL, 'f', '正文', '阿三大苏打·', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 1, 0, 1, 0, '2026-04-14 16:53:58', '2026-04-26 12:05:08', 0);
INSERT INTO `t_article` VALUES (6, 1, NULL, 'hhh', 'dsadasdasdasdasdadsfgwefewe', NULL, '', 4, 0, 1, 1, '2026-04-21 16:04:09', '2026-04-26 12:05:13', 0);
INSERT INTO `t_article` VALUES (7, 1, NULL, '这里是一只很可爱很可爱的小兔子', 'dasssshjbjhbabjahDJKhjakfhdkasdas\n** 真的假的 **', NULL, '', 2, 0, 1, 0, '2026-05-03 14:08:56', '2026-05-03 14:08:56', 0);

-- ----------------------------
-- Table structure for t_blog_info
-- ----------------------------
DROP TABLE IF EXISTS `t_blog_info`;
CREATE TABLE `t_blog_info`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '博主头像',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '博主昵称',
  `intro` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '博主简介',
  `notice` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '公告（如果只有一条）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '博客配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_blog_info
-- ----------------------------
INSERT INTO `t_blog_info` VALUES (1, 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 'nosakiforsoyo', '我不觉着我的自我是已经完成的，我不觉着孤独的本质是匮乏的，我不觉着爱是没有明确指向的，我不觉着放弃是可以被原谅的。', '欢迎来到我的个人博客，希望你能在这里找到有价值的内容～', '2026-04-13 20:00:12', '2026-04-13 20:29:55');

-- ----------------------------
-- Table structure for t_category
-- ----------------------------
DROP TABLE IF EXISTS `t_category`;
CREATE TABLE `t_category`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_category_name`(`category_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_category
-- ----------------------------
INSERT INTO `t_category` VALUES (1, 'Java后端', '2026-04-12 14:14:52', '2026-04-12 14:14:52');
INSERT INTO `t_category` VALUES (2, '前端开发', '2026-04-12 14:14:52', '2026-04-12 14:14:52');
INSERT INTO `t_category` VALUES (3, '生活随笔', '2026-04-12 14:14:52', '2026-04-12 14:14:52');
INSERT INTO `t_category` VALUES (4, '数据库', '2026-04-12 14:14:52', '2026-04-12 14:14:52');

-- ----------------------------
-- Table structure for t_comment
-- ----------------------------
DROP TABLE IF EXISTS `t_comment`;
CREATE TABLE `t_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '评论用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `parent_id` bigint NULL DEFAULT NULL COMMENT '父评论ID（回复用）',
  `reply_to_id` bigint NULL DEFAULT NULL COMMENT '回复给哪个用户ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_article_id`(`article_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_comment
-- ----------------------------
INSERT INTO `t_comment` VALUES (1, 1, 1, 'aaa', NULL, NULL, '2026-04-28 17:27:43', 0);
INSERT INTO `t_comment` VALUES (2, 1, 1, 'adasdsads', NULL, NULL, '2026-04-28 17:27:50', 0);
INSERT INTO `t_comment` VALUES (3, 1, 1, '艾斯比\n', NULL, NULL, '2026-04-28 17:41:42', 0);
INSERT INTO `t_comment` VALUES (4, 1, 1, '艾斯比\n', NULL, NULL, '2026-04-28 17:44:35', 0);
INSERT INTO `t_comment` VALUES (5, 1, 1, '1111', NULL, NULL, '2026-04-28 17:46:02', 0);
INSERT INTO `t_comment` VALUES (6, 1, 1, '1111', NULL, NULL, '2026-04-28 17:46:05', 0);
INSERT INTO `t_comment` VALUES (7, 1, 1, '111', NULL, NULL, '2026-04-28 17:48:28', 0);
INSERT INTO `t_comment` VALUES (8, 1, 1, 'qqq', NULL, NULL, '2026-04-28 17:49:14', 0);
INSERT INTO `t_comment` VALUES (9, 1, 1, 'qqq', NULL, NULL, '2026-04-28 17:50:27', 0);
INSERT INTO `t_comment` VALUES (10, 1, 1, 'qqq', NULL, NULL, '2026-04-28 17:50:30', 0);
INSERT INTO `t_comment` VALUES (11, 1, 1, 'dfd\n', NULL, NULL, '2026-04-28 17:59:25', 0);
INSERT INTO `t_comment` VALUES (12, 1, 1, 'dfd\n', NULL, NULL, '2026-04-28 17:59:29', 0);
INSERT INTO `t_comment` VALUES (13, 1, 1, 'dfd\n', NULL, NULL, '2026-04-28 18:01:38', 0);
INSERT INTO `t_comment` VALUES (14, 1, 1, 'dfd\n', NULL, NULL, '2026-04-28 18:01:40', 0);
INSERT INTO `t_comment` VALUES (15, 1, 1, 'dfd\n', NULL, NULL, '2026-04-28 18:01:42', 0);
INSERT INTO `t_comment` VALUES (16, 1, 1, '11111', NULL, NULL, '2026-04-28 18:47:12', 0);
INSERT INTO `t_comment` VALUES (17, 1, 1, '11111', NULL, NULL, '2026-04-28 18:47:33', 0);
INSERT INTO `t_comment` VALUES (18, 1, 1, '1111', NULL, NULL, '2026-04-28 18:49:40', 0);
INSERT INTO `t_comment` VALUES (19, 1, 1, '1111', NULL, NULL, '2026-04-28 18:49:41', 0);
INSERT INTO `t_comment` VALUES (20, 1, 1, '1111', NULL, NULL, '2026-04-28 18:49:41', 0);
INSERT INTO `t_comment` VALUES (21, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:49:57', 0);
INSERT INTO `t_comment` VALUES (22, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:50:01', 0);
INSERT INTO `t_comment` VALUES (23, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:50:04', 0);
INSERT INTO `t_comment` VALUES (24, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:50:06', 0);
INSERT INTO `t_comment` VALUES (25, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:50:30', 0);
INSERT INTO `t_comment` VALUES (26, 1, 1, '21231312', NULL, NULL, '2026-04-28 18:54:05', 0);
INSERT INTO `t_comment` VALUES (27, 1, 1, 'qadasdas', NULL, NULL, '2026-04-28 18:54:10', 0);
INSERT INTO `t_comment` VALUES (28, 1, 1, 'aa', NULL, NULL, '2026-04-28 18:54:47', 0);
INSERT INTO `t_comment` VALUES (29, 1, 1, '111', NULL, NULL, '2026-04-28 18:56:38', 0);
INSERT INTO `t_comment` VALUES (30, 1, 1, '1111', NULL, NULL, '2026-04-28 18:57:53', 0);
INSERT INTO `t_comment` VALUES (31, 1, 1, 'dadadd', NULL, NULL, '2026-04-28 18:58:53', 0);
INSERT INTO `t_comment` VALUES (32, 1, 1, 'dadad', NULL, NULL, '2026-04-28 18:59:40', 0);
INSERT INTO `t_comment` VALUES (33, 1, 1, 'adsadsda', NULL, NULL, '2026-04-28 19:01:24', 0);
INSERT INTO `t_comment` VALUES (34, 1, 1, 'qqqq', NULL, NULL, '2026-04-28 19:03:34', 0);
INSERT INTO `t_comment` VALUES (35, 1, 1, '1111', NULL, NULL, '2026-04-28 19:05:36', 0);
INSERT INTO `t_comment` VALUES (36, 1, 1, 'qqq', NULL, NULL, '2026-04-28 19:10:21', 0);
INSERT INTO `t_comment` VALUES (37, 1, 1, 'dasdasdas', NULL, NULL, '2026-04-28 19:10:23', 0);
INSERT INTO `t_comment` VALUES (38, 2, 1, '112', NULL, NULL, '2026-04-29 22:10:57', 0);
INSERT INTO `t_comment` VALUES (39, 2, 1, '12121', NULL, NULL, '2026-04-29 22:16:18', 0);
INSERT INTO `t_comment` VALUES (40, 2, 1, '13332q', NULL, NULL, '2026-04-29 22:19:15', 0);
INSERT INTO `t_comment` VALUES (41, 2, 1, '121', NULL, NULL, '2026-04-29 22:24:28', 0);
INSERT INTO `t_comment` VALUES (42, 2, 1, '1111', NULL, NULL, '2026-04-29 22:29:06', 0);
INSERT INTO `t_comment` VALUES (43, 2, 1, '12', NULL, NULL, '2026-04-29 22:40:15', 0);
INSERT INTO `t_comment` VALUES (44, 2, 1, '12312312', NULL, NULL, '2026-04-29 22:40:17', 0);
INSERT INTO `t_comment` VALUES (45, 2, 1, '132312', NULL, NULL, '2026-04-29 22:40:26', 0);
INSERT INTO `t_comment` VALUES (46, 2, 1, '1212', NULL, NULL, '2026-04-29 22:40:45', 0);
INSERT INTO `t_comment` VALUES (47, 2, 1, 'qqwqa', NULL, NULL, '2026-04-29 22:40:55', 0);
INSERT INTO `t_comment` VALUES (48, 1, 1, 'asdasd', NULL, NULL, '2026-04-29 22:42:51', 0);
INSERT INTO `t_comment` VALUES (49, 1, 1, 'dsasa', NULL, NULL, '2026-04-29 22:52:20', 0);
INSERT INTO `t_comment` VALUES (50, 1, 1, 'dasdasdas', NULL, NULL, '2026-04-29 22:52:24', 0);
INSERT INTO `t_comment` VALUES (51, 1, 1, 'asdasd', NULL, NULL, '2026-04-29 22:57:17', 0);
INSERT INTO `t_comment` VALUES (52, 1, 1, '1111', NULL, NULL, '2026-04-29 22:58:05', 0);
INSERT INTO `t_comment` VALUES (53, 1, 1, '2121212', NULL, NULL, '2026-04-29 23:02:17', 0);
INSERT INTO `t_comment` VALUES (54, 1, 1, '1212321213123123', NULL, NULL, '2026-04-29 23:03:37', 0);
INSERT INTO `t_comment` VALUES (55, 1, 1, '111', NULL, NULL, '2026-04-29 23:09:32', 0);
INSERT INTO `t_comment` VALUES (56, 1, 1, '112212', NULL, NULL, '2026-04-29 23:11:35', 0);
INSERT INTO `t_comment` VALUES (57, 1, 1, '121212', NULL, NULL, '2026-04-29 23:12:51', 0);
INSERT INTO `t_comment` VALUES (58, 1, 1, '12121312313', NULL, NULL, '2026-04-29 23:13:36', 0);
INSERT INTO `t_comment` VALUES (59, 1, 1, '111111111111', NULL, NULL, '2026-04-29 23:15:35', 0);
INSERT INTO `t_comment` VALUES (60, 1, 1, '11111', NULL, NULL, '2026-04-29 23:20:18', 0);
INSERT INTO `t_comment` VALUES (61, 1, 1, '111', NULL, NULL, '2026-04-29 23:20:39', 0);
INSERT INTO `t_comment` VALUES (62, 1, 1, '111111111222222', NULL, NULL, '2026-04-29 23:20:53', 0);
INSERT INTO `t_comment` VALUES (63, 1, 1, 'qwq', NULL, NULL, '2026-04-29 23:22:04', 0);
INSERT INTO `t_comment` VALUES (64, 1, 1, 'qwq', NULL, NULL, '2026-04-29 23:24:53', 0);
INSERT INTO `t_comment` VALUES (65, 1, 1, 'qqqq', NULL, NULL, '2026-04-29 23:24:55', 0);
INSERT INTO `t_comment` VALUES (66, 1, 1, 'asdasdsad', NULL, NULL, '2026-04-30 17:49:25', 0);
INSERT INTO `t_comment` VALUES (67, 1, 1, 'adass', 66, 1, '2026-04-30 17:50:29', 0);
INSERT INTO `t_comment` VALUES (68, 1, 1, 'dasdasdasdasdasdas', 66, 1, '2026-04-30 17:50:35', 0);
INSERT INTO `t_comment` VALUES (69, 1, 1, '11111', 66, 1, '2026-05-01 20:38:20', 0);
INSERT INTO `t_comment` VALUES (70, 1, 1, '212121212', 66, 1, '2026-05-01 20:40:00', 0);
INSERT INTO `t_comment` VALUES (71, 1, 1, '212121', 66, 1, '2026-05-01 20:40:02', 0);
INSERT INTO `t_comment` VALUES (72, 1, 1, '1121', NULL, NULL, '2026-05-02 00:17:21', 0);
INSERT INTO `t_comment` VALUES (73, 1, 1, 'adads', 72, 1, '2026-05-02 00:17:27', 0);
INSERT INTO `t_comment` VALUES (74, 1, 1, '111', 72, 1, '2026-05-02 00:24:24', 0);
INSERT INTO `t_comment` VALUES (75, 1, 1, '去111', NULL, NULL, '2026-05-02 00:34:28', 0);
INSERT INTO `t_comment` VALUES (76, 1, 1, 'ssss', 75, 1, '2026-05-02 00:34:32', 0);
INSERT INTO `t_comment` VALUES (77, 1, 1, '1111', 72, 1, '2026-05-02 00:34:38', 0);
INSERT INTO `t_comment` VALUES (78, 1, 1, '1111111111111', 72, 1, '2026-05-02 00:35:25', 0);
INSERT INTO `t_comment` VALUES (79, 1, 1, '111', 75, 1, '2026-05-02 00:35:32', 0);
INSERT INTO `t_comment` VALUES (80, 1, 1, '111', 75, 1, '2026-05-02 00:35:36', 0);
INSERT INTO `t_comment` VALUES (81, 1, 1, 'dasdas', 75, 1, '2026-05-02 00:38:18', 0);
INSERT INTO `t_comment` VALUES (82, 1, 1, '111111111111111111111111111', 75, 1, '2026-05-02 10:45:26', 0);
INSERT INTO `t_comment` VALUES (83, 1, 1, '212', 75, 1, '2026-05-02 10:46:52', 0);
INSERT INTO `t_comment` VALUES (84, 1, 1, '11212', 72, 1, '2026-05-02 10:48:12', 0);
INSERT INTO `t_comment` VALUES (85, 1, 1, '12121', 75, 1, '2026-05-02 10:48:24', 0);
INSERT INTO `t_comment` VALUES (86, 1, 1, '112222222', 75, 1, '2026-05-02 10:56:05', 0);
INSERT INTO `t_comment` VALUES (87, 1, 1, '1111', 75, 1, '2026-05-02 11:00:56', 0);
INSERT INTO `t_comment` VALUES (88, 1, 1, '121212121', 72, 1, '2026-05-02 11:01:03', 0);
INSERT INTO `t_comment` VALUES (89, 1, 1, '123\n', 75, 1, '2026-05-02 11:01:51', 0);
INSERT INTO `t_comment` VALUES (90, 1, 1, '2112', 75, 1, '2026-05-02 11:03:13', 0);
INSERT INTO `t_comment` VALUES (91, 1, 1, '1111', 75, 1, '2026-05-02 11:11:31', 0);
INSERT INTO `t_comment` VALUES (92, 1, 1, '11111', 75, 1, '2026-05-02 11:11:40', 0);
INSERT INTO `t_comment` VALUES (93, 1, 1, 'の13213', 75, 1, '2026-05-02 11:11:57', 0);
INSERT INTO `t_comment` VALUES (94, 1, 1, '111', 75, 1, '2026-05-02 11:19:28', 0);
INSERT INTO `t_comment` VALUES (95, 1, 1, 'dasda', 65, 1, '2026-05-02 13:20:27', 0);
INSERT INTO `t_comment` VALUES (96, 1, 1, '[]][[', NULL, NULL, '2026-05-02 15:06:34', 0);
INSERT INTO `t_comment` VALUES (97, 1, 1, 'dasdasdasd', NULL, NULL, '2026-05-03 19:30:00', 0);
INSERT INTO `t_comment` VALUES (98, 1, 1, '45654654546546545646544444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444465555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555', NULL, NULL, '2026-05-03 19:31:33', 0);
INSERT INTO `t_comment` VALUES (99, 1, 1, '25', 98, 1, '2026-05-03 19:31:38', 0);
INSERT INTO `t_comment` VALUES (100, 1, 1, '34343434', NULL, NULL, '2026-05-03 20:07:21', 0);

-- ----------------------------
-- Table structure for t_notice
-- ----------------------------
DROP TABLE IF EXISTS `t_notice`;
CREATE TABLE `t_notice`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告内容（支持Markdown）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_notice
-- ----------------------------
INSERT INTO `t_notice` VALUES (1, '欢迎来到我的个人博客！希望你能在这里找到有用的知识～', '2026-04-13 21:12:58', '2026-04-13 21:12:58', 0);
INSERT INTO `t_notice` VALUES (2, '本站使用 Spring Boot + Vue3 + Element Plus 开发，后端代码已开源', '2026-04-13 21:12:58', '2026-04-13 21:12:58', 0);
INSERT INTO `t_notice` VALUES (3, '如果发现 bug 或有建议，欢迎在留言板告诉我', '2026-04-13 21:12:58', '2026-04-13 21:12:58', 0);

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键，自动增长，用户ID',
  `login_act` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '登录账号',
  `login_pwd` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '登录密码',
  `name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户姓名',
  `phone` varchar(18) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户手机',
  `email` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户邮箱',
  `account_no_expired` int NULL DEFAULT NULL COMMENT '账户是否没有过期，0已过期 1正常',
  `credentials_no_expired` int NULL DEFAULT NULL COMMENT '密码是否没有过期，0已过期 1正常',
  `account_no_locked` int NULL DEFAULT NULL COMMENT '账号是否没有锁定，0已锁定 1正常',
  `account_enabled` int NULL DEFAULT NULL COMMENT '账号是否启用，0禁用 1启用',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` int NULL DEFAULT NULL COMMENT '创建人',
  `edit_time` datetime NULL DEFAULT NULL COMMENT '编辑时间',
  `edit_by` int NULL DEFAULT NULL COMMENT '编辑人',
  `last_login_time` datetime NULL DEFAULT NULL COMMENT '最近登录时间',
  `user_avatar` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户头像',
  `user_role` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '用户权限',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `login_act`(`login_act` ASC) USING BTREE,
  UNIQUE INDEX `phone`(`phone` ASC) USING BTREE,
  UNIQUE INDEX `email`(`email` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 49 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'admin', '$2a$12$BleV5oJRg8H5S7DBqjVUBOq9EABxTtkT57Sb3yZe4eBZxUxwcOV5O', '管理员', '13700000000', 'admin@qq.com', 1, 1, 1, 1, '2023-02-22 09:37:12', NULL, '2023-05-23 00:21:06', NULL, '2023-12-10 21:18:59', 'https://cdn.jsdelivr.net/gh/noSakiForSoyo/kumosaki@main/vite-project/public/myHead.jpg', 'admin');
INSERT INTO `t_user` VALUES (2, 'yuyan', '$2a$12$BleV5oJRg8H5S7DBqjVUBOq9EABxTtkT57Sb3yZe4eBZxUxwcOV5O', '于嫣', 'null', 'yuyan@163.com', 1, 1, 1, 1, '2023-02-28 12:11:40', NULL, '2023-05-23 00:21:14', NULL, '2023-11-29 20:14:31', NULL, NULL);
INSERT INTO `t_user` VALUES (3, 'zhangqi', '$2a$10$Q0qTW6QqkabTzFyoilViw..YdrVzZkSKe5RvLmjgPgW/IrcPkBoF.', '张琪', '1362362323', 'zhangqi@qq.com', 1, 1, 1, 1, '2023-03-02 11:37:34', NULL, '2023-05-23 00:21:02', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (4, 'suwanting', '$2a$10$3bambNLTCAKtQn2OXPiHb.f0SzH.MucTiLi6GPT6nQrYpsxsdxaFi', '苏婉婷', NULL, 'suwanting@qq.com', 1, 1, 1, 1, '2023-04-03 15:04:54', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (5, 'wuxiaoxiao', '$2a$10$Lmk5wXYkZzQMFJEcXVZAZegIQhnAm6ONHpz09X/.gbOh5ze5fU6MW', '吴潇潇', NULL, 'wuxiaoxiao@qq.com', 1, 1, 1, 1, '2023-01-27 12:15:26', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (6, 'mengyan', '$2a$10$6zGT7CfeuJ/6jZPk1pAqcuiMYDnCJstrceThGD5DVVOA5XvOP/sQq', '孟岩', NULL, 'mengyan@163.com', 1, 1, 1, 1, '2023-03-19 10:17:28', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (7, 'yuanhuimin', '$2a$10$mbsloGtPV7cDwfAVYxuvLemQRWumZKrDxVZxg4fnbfaocnfZFlYuu', '袁慧敏', NULL, 'yuanhuimin@11.com', 1, 1, 1, 1, '2023-04-11 20:18:50', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (8, 'qinxuwen', '$2a$10$ir8uLlBrPMHRtGiu5Ajkv.UKcRacXWRen7zxelp9iUaco3WhGkJ36', '秦旭文', '13820000000', 'qinxuwen@163.com', 1, 1, 1, 1, '2023-03-19 21:11:37', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (9, 'chengjie', '$2a$10$jQR8yyF/ailGP/zW6G4JOOffzWOXhe02Rgw7MZLfxL.IGFdM3cjM2', '程杰', '13500000000', 'chengjie@qq.com', 1, 1, 1, 1, '2023-04-16 07:16:19', NULL, '2023-04-20 21:42:21', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (10, 'zhouliang', '$2a$10$0yOGdkAcG8JLEcoEmmCnfO8Vp6rcqBnn30k6pGor5Z0.eLMyLEd7.', '周亮', '13800000008', 'zhouliang@163.com', 1, 1, 1, 1, '2023-03-18 13:13:45', NULL, '2023-06-06 00:06:31', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (11, 'zhangwei', '$2a$10$BfOgsdSAZ9VYBOzv692BM.oWGPLktcqhhjU3AaWESkGNRcW484N7O', '张伟', NULL, 'zhangwei@qq.com', 1, 1, 1, 1, '2023-03-06 09:18:23', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (12, 'dengping', '$2a$10$hpN8orfqUFXb.WWbIoZBkOZrr6D8rdSbl/SWXsMQ0zEuqkldlkpW2', '邓萍', NULL, 'dengping@qq.com', 1, 1, 1, 1, '2023-02-19 20:10:58', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (13, 'zhangxing', '$2a$10$uBVDcCCJQvTfoFCjbjwrf.MhyczNNJfCn76jD61CsAgsUlXjXhxzG', '张欣', NULL, 'zhangxing@qq.com', 1, 1, 1, 1, '2023-03-17 12:12:11', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (14, 'zhangmeng', '$2a$10$MMHG2cQh4H4YFbdf48SnyO9IZ78F110x3.7IWGNExrgk2rFmhrd/u', '张萌', NULL, 'zhangmeng@qq.com', 1, 1, 1, 1, '2023-01-13 08:16:02', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (15, 'shixixiang', '$2a$10$zYwq/QfevFPAZxw4b2DkCeQvjVQ52AUU9c4aC0uS0wTJaRr75G74y', '石喜祥', NULL, 'shixixiang@qq.com', 1, 1, 1, 1, '2023-03-10 15:19:49', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (16, 'chengjiuming', '$2a$10$yNN5TcFkM4OqRsKGNM8CNeqAJhRYKQgXVFqbre5lQPicnIXT7THTu', '陈久明', NULL, 'chengjiuming@163.com', 1, 1, 1, 1, '2023-04-09 23:17:37', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (17, 'genghao', '$2a$10$rWHo.vUpJCbqWLGMkPj95O5FlhaQLzro.LY7pVQ/UnVVAdvjEAy0K', '耿浩', NULL, 'genghao@qq.com', 1, 1, 1, 1, '2023-03-19 12:10:22', NULL, '2023-04-10 21:42:21', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (18, 'hanmingyang', '$2a$10$PRMdG7a8nFIN1A3TD584Xe2BZI7Y0mktDL7Wp5lF88E1D1iPijFc6', '韩明洋', NULL, 'hanmingyang@163.com', 1, 1, 1, 1, '2023-02-12 18:13:01', NULL, '2023-04-13 23:43:25', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (19, 'xuyan', '$2a$10$S7MF2dOqFcoOJPqpEH2nu.Muhn2XC0BlBTZ5gAoL3axrQxdJEJNnK', '徐燕', NULL, 'xuyan@qq.com', 1, 1, 1, 1, '2023-03-29 13:16:15', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (20, 'chengjuan', '$2a$10$m1g5cxikApV05pR7Cx4cy.d4sT3efOl6UvDLvH27WzMjtpymQ5ANi', '程娟', NULL, 'chengjuan@qq.com', 1, 1, 1, 1, '2023-02-19 15:12:22', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (21, 'huangxiao', '$2a$10$R/RwQd5.3OxYpSZBLIn8DeeYYNF0vgWCrCR4tcyL.c/HtnuIfBRIK', '黄潇', NULL, 'huangxiao@qq.com', 1, 1, 1, 1, '2023-03-26 22:11:37', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (22, 'yangyuxin', '$2a$10$ucE/By6NLBb4tN5H3CUimOQ2eAtbjXFf2v77SJUPbHXRI9lTF97Ka', '杨雨欣', NULL, 'yangyuxin@163.com', 1, 1, 1, 1, '2023-04-13 18:14:59', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (23, 'xiaojie', '$2a$10$A215.iFSp7/d99X5M6KE.eu5YvA7nJ5vNEJraxmpA8EUYJN6lx9rW', '肖捷', NULL, 'xiaojie@163.com', 1, 1, 1, 1, '2023-02-18 09:19:02', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (32, '111', '$2a$10$A215.iFSp7/d99X5M6KE.eu5YvA7nJ5vNEJraxmpA8EUYJN6lx9rW', '1111', '1111', '111', 1, 1, 1, 1, '2023-04-25 17:42:36', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (33, '222', '$2a$10$bBskT77XGhKDt1Oqg4aWseHOR2Yngv/Pozh76FprgM1JWDr6WWuFe', '22', '222', '222', 1, 1, 1, 1, '2023-04-25 17:46:07', NULL, '2023-06-20 22:23:48', NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (34, 'nsfs', '$2a$10$CGmCKbgxQlw50NnZwF8bEuPFKR4TToLOQl2JlpAAQehIMuVDadNgK', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (45, '秦铭迪', '$2a$10$r5qDaFC7Eb2SPi3EerOLP.BDvO.BOdlhHAx.xxbJ6rWYXX650RCC.', NULL, '17632091168', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_user` VALUES (48, 'yuanshen', '$2a$10$BJZZfft2DqpeUOtkDiZDe.eQeQWiruDdfgz7Ke/Bl6d1sNkvWK.q6', NULL, '15932725682', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
