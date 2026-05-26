-- 创建数据库
CREATE DATABASE IF NOT EXISTS `iyou_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `iyou_db`;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `users` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '密码（加密后）',
  `email` VARCHAR(100) UNIQUE COMMENT '邮箱',
  `avatar` VARCHAR(255) COMMENT '头像URL',
  `role` VARCHAR(20) DEFAULT 'ROLE_USER' COMMENT '角色: ROLE_USER, ROLE_ADMIN',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 游戏表
CREATE TABLE IF NOT EXISTS `games` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `title` VARCHAR(100) NOT NULL COMMENT '游戏名称',
  `description` TEXT COMMENT '游戏简介',
  `developer` VARCHAR(100) COMMENT '开发商',
  `publisher` VARCHAR(100) COMMENT '发行商',
  `release_date` DATE COMMENT '发售日期',
  `cover_image` VARCHAR(255) COMMENT '封面图URL',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='游戏信息表';

-- 3. 新闻表
CREATE TABLE IF NOT EXISTS `news` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `title` VARCHAR(200) NOT NULL COMMENT '新闻标题',
  `content` TEXT NOT NULL COMMENT '新闻内容 (富文本)',
  `cover_image` VARCHAR(255) COMMENT '封面图URL',
  `views` INT DEFAULT 0 COMMENT '阅读量',
  `is_headline` TINYINT(1) DEFAULT 0 COMMENT '是否为轮播头条: 0-否, 1-是',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='新闻资讯表';

-- 4. 攻略表
CREATE TABLE IF NOT EXISTS `guides` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `game_id` BIGINT NOT NULL COMMENT '关联的游戏ID',
  `title` VARCHAR(200) NOT NULL COMMENT '攻略标题',
  `content` TEXT NOT NULL COMMENT '攻略具体内容',
  `chapter_num` INT DEFAULT 1 COMMENT '章节排序号',
  `views` INT DEFAULT 0 COMMENT '阅读量',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  FOREIGN KEY (`game_id`) REFERENCES `games`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='游戏攻略表';

-- 插入一些初始测试数据
INSERT INTO `users` (`username`, `password`, `email`, `role`) VALUES 
('admin', '$2a$10$USsE8zg0xK7u5FAY8SKPpuRtTSVV233Onc90Xoy9ke9FZwVHp6si6', 'admin@iyou.com', 'ROLE_ADMIN'); -- 密码: 123456 (BCrypt加密)

INSERT INTO `games` (`title`, `description`, `developer`, `publisher`, `release_date`) VALUES
('黑神话：悟空', '国产3A动作角色扮演游戏，直面天命！', '游戏科学', '游戏科学', '2024-08-20'),
('GTA 5', '开放世界动作冒险游戏，洛圣都欢迎你', 'Rockstar North', 'Rockstar Games', '2015-04-14');

INSERT INTO `news` (`title`, `content`, `views`, `is_headline`) VALUES
('《黑神话：悟空》获金摇杆年度最佳游戏提名', '<p>大奖投票已开启，哔哩哔哩为国内独家投票站。</p>', 3100, 1),
('由于作弊问题 《Apex英雄》放弃支持Steam Deck', '<p>EA和重生娱乐宣布放弃对《Apex英雄》Linux系统的支持...</p>', 2500, 1);

INSERT INTO `guides` (`game_id`, `title`, `content`, `chapter_num`) VALUES
(1, '第一章：黑风山 - 苍狼林-前山', '<p>黑神话悟空中第一回黑风山里前往苍狼林前山，捡到药材老山参...</p>', 1),
(1, '第一章：黑风山 - 苍狼林-林外', '<p>前往苍狼林林外，在第二个土地庙解锁新功能...</p>', 2);
