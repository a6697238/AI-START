-- 1. 用户表
CREATE TABLE `user` (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `user_name` varchar(32) NOT NULL COMMENT '用户昵称',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `email` varchar(64) DEFAULT NULL COMMENT '邮箱',
  `channel_type` tinyint DEFAULT NULL COMMENT '用户接入渠道：1小程序 2APP 3网页',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `idx_phone` (`phone`),
  KEY `idx_channel_type` (`channel_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 客服表
CREATE TABLE `customer_service` (
  `cs_id` bigint NOT NULL AUTO_INCREMENT COMMENT '客服ID',
  `cs_name` varchar(32) NOT NULL COMMENT '客服姓名',
  `account` varchar(32) NOT NULL COMMENT '登录账号',
  `password` varchar(64) NOT NULL COMMENT '密码',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0离线 1在线 2忙碌',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`cs_id`),
  UNIQUE KEY `idx_account` (`account`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客服表';

-- 3. 对话会话表
CREATE TABLE `chat_session` (
  `session_id` bigint NOT NULL AUTO_INCREMENT COMMENT '会话ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `cs_id` bigint DEFAULT NULL COMMENT '客服ID（人工转接后）',
  `session_status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0进行中 1已关闭',
  `evaluate_score` tinyint DEFAULT NULL COMMENT '满意度1-5星',
  `tag_id` bigint DEFAULT NULL COMMENT '会话标签ID',
  `transfer_count` int DEFAULT '0' COMMENT '转接次数',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '开始时间',
  `close_time` datetime DEFAULT NULL COMMENT '关闭时间',
  PRIMARY KEY (`session_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_cs_id` (`cs_id`),
  KEY `idx_tag_id` (`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对话会话表';

-- 4. 对话消息表
CREATE TABLE `chat_message` (
  `msg_id` bigint NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `session_id` bigint NOT NULL COMMENT '会话ID',
  `sender_type` tinyint NOT NULL COMMENT '发送方：0用户 1客服 2机器人',
  `content` text NOT NULL COMMENT '消息内容',
  `is_rule_violation` tinyint DEFAULT '0' COMMENT '是否违规：0否 1是',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
  PRIMARY KEY (`msg_id`),
  KEY `idx_session_id` (`session_id`),
  KEY `idx_is_rule_violation` (`is_rule_violation`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='对话消息表';

-- 5. 工单表
CREATE TABLE `work_order` (
  `order_id` bigint NOT NULL AUTO_INCREMENT COMMENT '工单ID',
  `session_id` bigint DEFAULT NULL COMMENT '关联会话ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `cs_id` bigint DEFAULT NULL COMMENT '负责客服ID',
  `title` varchar(64) NOT NULL COMMENT '工单标题',
  `content` text NOT NULL COMMENT '工单内容',
  `order_type` tinyint NOT NULL COMMENT '工单类型',
  `category_id` bigint DEFAULT NULL COMMENT '工单分类ID',
  `priority` tinyint DEFAULT '2' COMMENT '优先级：1高 2中 3低',
  `order_status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0待分配 1处理中 2已完成 3已关闭',
  `deadline_time` datetime DEFAULT NULL COMMENT '处理截止时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`order_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_cs_id` (`cs_id`),
  KEY `idx_status` (`order_status`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_priority` (`priority`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工单表';

-- 6. 工单操作日志表
CREATE TABLE `work_order_log` (
  `log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `order_id` bigint NOT NULL COMMENT '工单ID',
  `operate_type` varchar(32) NOT NULL COMMENT '操作类型（分配/处理/关闭）',
  `operate_content` varchar(255) NOT NULL COMMENT '操作内容',
  `operate_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`log_id`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工单操作日志表';

-- 7. 质检规则表
CREATE TABLE `quality_rule` (
  `rule_id` bigint NOT NULL AUTO_INCREMENT COMMENT '规则ID',
  `rule_name` varchar(64) NOT NULL COMMENT '规则名称',
  `check_type` tinyint NOT NULL COMMENT '质检类型：0会话 1工单',
  `max_score` int NOT NULL COMMENT '单项满分',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '0禁用 1启用',
  PRIMARY KEY (`rule_id`),
  KEY `idx_check_type` (`check_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='质检规则表';

-- 8. 质检结果表
CREATE TABLE `quality_inspect` (
  `inspect_id` bigint NOT NULL AUTO_INCREMENT COMMENT '质检ID',
  `cs_id` bigint NOT NULL COMMENT '客服ID',
  `target_id` bigint NOT NULL COMMENT '会话ID/工单ID',
  `target_type` tinyint NOT NULL COMMENT '0会话 1工单',
  `total_score` int NOT NULL COMMENT '质检总分',
  `appeal_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未申诉 1申诉中 2申诉通过 3驳回',
  `inspect_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '质检时间',
  PRIMARY KEY (`inspect_id`),
  KEY `idx_cs_id` (`cs_id`),
  KEY `idx_target_id` (`target_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='质检结果表';\n