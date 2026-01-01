/*
 Navicat Premium Data Transfer

 Source Server         : connection1
 Source Server Type    : MySQL
 Source Server Version : 80019
 Source Host           : localhost:3306
 Source Schema         : lost_and_found

 Target Server Type    : MySQL
 Target Server Version : 80019
 File Encoding         : 65001

 Date: 09/05/2021 14:30:43
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

create database lost_and_found;
use lost_and_found;

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES ('1', 'student');
INSERT INTO `sys_role` VALUES ('2', 'admin');

-- ----------------------------
-- Table structure for sys_role_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_user`;
CREATE TABLE `sys_role_user`  (
  `role_user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`role_user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_user
-- ----------------------------
INSERT INTO `sys_role_user` VALUES ('1', '1', '1');
INSERT INTO `sys_role_user` VALUES ('2', '2', '2');
INSERT INTO `sys_role_user` VALUES ('3', '3', '1');

-- ----------------------------
-- Table structure for t_found_info
-- ----------------------------
DROP TABLE IF EXISTS `t_found_info`;
CREATE TABLE `t_found_info`  (
  `found_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '拾物id',
  `kind_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物类别id',
  `found_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物名称',
  `found_place` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物地点',
  `found_time` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物时间',
  `found_decp` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物描述',
  `found_photo` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物照片（可以为多个照片URL）',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾伍发布人id',
  `lost_user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '认领人id',
  `found_release_time` datetime(0) NULL DEFAULT NULL COMMENT '拾物信息发布时间',
  `found_status` int(0) NULL DEFAULT NULL COMMENT '拾物状态（0为等待认领，1为已认领）',
  `check_status` int(0) NULL DEFAULT NULL COMMENT '审核状态（0为未审核，1为审核不通过，2为审核通过）',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`found_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '拾物信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_found_info
-- ----------------------------
INSERT INTO `t_found_info` VALUES ('117f474fdf524dfaab668c554f0e907e', '眼镜', '宝岛眼镜', 'xx饭堂正门门口', '2021-05-07T16:00:00.000Z', '金色眼框，椭圆形镜片，旧的', 'http://localhost:8661/images/yanjing.jpg', '1', NULL, '2021-05-09 12:28:24', 0, 2, '2021-05-09 12:28:24', NULL);
INSERT INTO `t_found_info` VALUES ('1ef1d3e28b804edda8899a54aa3151a3', '钱包', '鳄鱼钱包', 'xxx教学楼', '2021-05-05T16:00:00.000Z', '棕色真皮，里面有身份证、学生卡', 'http://localhost:8661/images/qianbao.jpg', '1', '3', '2021-05-09 12:39:13', 1, 2, '2021-05-09 12:39:13', NULL);

-- ----------------------------
-- Table structure for t_kind
-- ----------------------------
DROP TABLE IF EXISTS `t_kind`;
CREATE TABLE `t_kind`  (
  `kind_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物品类别id',
  `kind_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物品类别名称',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`kind_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物品类别表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_kind
-- ----------------------------
INSERT INTO `t_kind` VALUES ('1', '手机', '2021-03-24 15:09:16', '2021-03-24 15:09:16');
INSERT INTO `t_kind` VALUES ('11de27fd01bc45ce9170c415f3ef83d7', '眼镜', '2021-05-09 00:52:08', '2021-05-09 00:52:08');
INSERT INTO `t_kind` VALUES ('1534d1ccee064282b5e8fcd3cae0a8ad', '雨伞', '2021-05-09 00:51:34', '2021-05-09 00:51:34');
INSERT INTO `t_kind` VALUES ('2', '饭卡', '2021-03-24 15:09:31', '2021-03-24 15:09:31');
INSERT INTO `t_kind` VALUES ('7fa00ae0066145c1912f1a4d56cb9c87', '食物', '2021-05-09 11:03:36', '2021-05-09 11:03:36');
INSERT INTO `t_kind` VALUES ('a4ddaddea7e04a998706c3c4790008a8', '钱包', '2021-05-09 12:38:25', '2021-05-09 12:38:25');

-- ----------------------------
-- Table structure for t_lost_info
-- ----------------------------
DROP TABLE IF EXISTS `t_lost_info`;
CREATE TABLE `t_lost_info`  (
  `lost_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '失物id',
  `kind_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物种类id',
  `lost_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物名称',
  `lost_place` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物地点',
  `lost_time` datetime(0) NULL DEFAULT NULL COMMENT '失物时间',
  `lost_decp` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物描述',
  `lost_photo` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物相关图片',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失物发布人id',
  `lost_release_time` datetime(0) NULL DEFAULT NULL COMMENT '失物信息发布时间',
  `lost_status` int(0) NULL DEFAULT NULL COMMENT '失物状态，1为已归还，0为寻找中',
  `check_status` int(0) NULL DEFAULT NULL COMMENT '审核状态（0为未审核，1为审核不通过，2为审核通过）',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `found_user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拾物者id',
  PRIMARY KEY (`lost_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '失物信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_lost_info
-- ----------------------------
INSERT INTO `t_lost_info` VALUES ('67c2662d72cb48dc99b258a6e326a620', '食物', '榴莲', '超市门口', '2021-05-04 08:00:00', '黄色，有刺，刚买', 'http://localhost:8661/images/榴莲.jpg', '1', '2021-05-09 12:37:36', 1, 2, '2021-05-09 12:37:36', NULL, '3');
INSERT INTO `t_lost_info` VALUES ('933af7ad72c54863a3eb3dd5bf1f7974', '雨伞', '雨伞', '400米操场跑道上', '2021-05-06 08:00:00', '天堂牌子，黑色', 'http://localhost:8661/images/yusan.jpg', '1', '2021-05-09 12:29:40', 1, 2, '2021-05-09 12:29:40', NULL, '3');

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户id',
  `user_nick` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `user_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `stu_num` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '学号',
  `user_pwd` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `user_phone` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `wechat_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '微信号',
  `num_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '身份证号码',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES ('1', '张三', '张三', '137139313', '123456', '1234567', '1313131311', NULL, '2021-05-09 12:25:33', '2021-05-09 12:25:37');
INSERT INTO `t_user` VALUES ('2', 'admin', 'admin', '12345668', '123456', '123456', '123456', NULL, '2021-05-09 12:25:35', '2021-05-09 12:25:40');
INSERT INTO `t_user` VALUES ('3', '李四', '李四', '1254587', '123456', '12345678', '12358545', NULL, '2021-05-09 12:43:56', '2021-05-09 12:43:59');

SET FOREIGN_KEY_CHECKS = 1;
