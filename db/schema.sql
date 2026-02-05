-- =============================================
-- 工地电子档案管理系统 - 数据库建表脚本
-- 数据库: MySQL 8.0+
-- 字符集: utf8mb4
-- 排序规则: utf8mb4_general_ci
-- 存储引擎: InnoDB
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `csams` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE `csams`;

-- =============================================
-- 1. 全宗管理表
-- =============================================

-- 1.1 全宗表
DROP TABLE IF EXISTS `sys_fonds`;
CREATE TABLE `sys_fonds` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_code` varchar(50) NOT NULL COMMENT '全宗代码',
  `fonds_name` varchar(200) NOT NULL COMMENT '全宗名称',
  `fonds_type` varchar(50) DEFAULT NULL COMMENT '全宗类型',
  `server_name` varchar(100) DEFAULT NULL COMMENT '服务器名称',
  `default_storage` varchar(200) DEFAULT NULL COMMENT '默认存储路径',
  `contact_person` varchar(100) DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `contact_email` varchar(100) DEFAULT NULL COMMENT '联系邮箱',
  `address` varchar(500) DEFAULT NULL COMMENT '地址',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_fonds_code` (`fonds_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='全宗表';

-- =============================================
-- 2. 工程部位相关表
-- =============================================

-- 2.1 标段表
DROP TABLE IF EXISTS `project_section`;
CREATE TABLE `project_section` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `section_code` varchar(50) NOT NULL COMMENT '标段编号',
  `section_name` varchar(200) NOT NULL COMMENT '标段名称',
  `section_desc` varchar(500) DEFAULT NULL COMMENT '标段描述',
  `start_date` date DEFAULT NULL COMMENT '开工日期',
  `end_date` date DEFAULT NULL COMMENT '竣工日期',
  `construction_unit` varchar(200) DEFAULT NULL COMMENT '施工单位',
  `supervision_unit` varchar(200) DEFAULT NULL COMMENT '监理单位',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-未开工, 1-施工中, 2-已竣工',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_section_code` (`fonds_id`, `section_code`),
  KEY `idx_fonds_id` (`fonds_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标段表';

-- 2.2 单位工程表
DROP TABLE IF EXISTS `unit_project`;
CREATE TABLE `unit_project` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_code` varchar(50) NOT NULL COMMENT '单位工程编号',
  `unit_name` varchar(200) NOT NULL COMMENT '单位工程名称',
  `unit_type` varchar(100) DEFAULT NULL COMMENT '单位工程类型',
  `unit_desc` varchar(500) DEFAULT NULL COMMENT '单位工程描述',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-未开工, 1-施工中, 2-已竣工',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_unit_code` (`fonds_id`, `unit_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_section_id` (`section_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='单位工程表';

-- 2.3 分部工程表
DROP TABLE IF EXISTS `division_project`;
CREATE TABLE `division_project` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_id` bigint NOT NULL COMMENT '单位工程ID',
  `division_code` varchar(50) NOT NULL COMMENT '分部工程编号',
  `division_name` varchar(200) NOT NULL COMMENT '分部工程名称',
  `division_desc` varchar(500) DEFAULT NULL COMMENT '分部工程描述',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-未开工, 1-施工中, 2-已竣工',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_division_code` (`fonds_id`, `division_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_unit_id` (`unit_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分部工程表';

-- 2.4 分项工程表
DROP TABLE IF EXISTS `item_project`;
CREATE TABLE `item_project` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_id` bigint DEFAULT NULL COMMENT '单位工程ID',
  `division_id` bigint NOT NULL COMMENT '分部工程ID',
  `item_code` varchar(50) NOT NULL COMMENT '分项工程编号',
  `item_name` varchar(200) NOT NULL COMMENT '分项工程名称',
  `item_desc` varchar(500) DEFAULT NULL COMMENT '分项工程描述',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-未开工, 1-施工中, 2-已竣工',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_item_code` (`fonds_id`, `item_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_unit_id` (`unit_id`),
  KEY `idx_division_id` (`division_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分项工程表';

-- 2.5 检验批表
DROP TABLE IF EXISTS `inspection_batch`;
CREATE TABLE `inspection_batch` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_id` bigint DEFAULT NULL COMMENT '单位工程ID',
  `division_id` bigint DEFAULT NULL COMMENT '分部工程ID',
  `item_id` bigint NOT NULL COMMENT '分项工程ID',
  `batch_code` varchar(50) NOT NULL COMMENT '检验批编号',
  `batch_name` varchar(200) NOT NULL COMMENT '检验批名称',
  `batch_desc` varchar(500) DEFAULT NULL COMMENT '检验批描述',
  `inspection_date` date DEFAULT NULL COMMENT '检验日期',
  `inspector` varchar(100) DEFAULT NULL COMMENT '检验人',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-未检验, 1-已检验',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_batch_code` (`fonds_id`, `batch_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_unit_id` (`unit_id`),
  KEY `idx_division_id` (`division_id`),
  KEY `idx_item_id` (`item_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='检验批表';

-- =============================================
-- 3. 档案基础表
-- =============================================

-- 3.1 档案类型表
DROP TABLE IF EXISTS `archive_type`;
CREATE TABLE `archive_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `type_code` varchar(50) NOT NULL COMMENT '档案类型编码',
  `type_name` varchar(200) NOT NULL COMMENT '档案类型名称',
  `type_category` varchar(50) DEFAULT NULL COMMENT '档案类别(A-J)',
  `type_desc` varchar(500) DEFAULT NULL COMMENT '档案类型描述',
  `data_level` tinyint DEFAULT 5 COMMENT '数据层级: 1-全宗, 2-类型, 3-年度项目, 4-案卷, 5-文件',
  `is_enabled` tinyint DEFAULT 1 COMMENT '是否启用: 0-否, 1-是',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_type_code` (`fonds_id`, `type_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_type_category` (`type_category`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='档案类型表';

-- 3.2 档案字段表
DROP TABLE IF EXISTS `archive_field`;
CREATE TABLE `archive_field` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `archive_type_id` bigint NOT NULL COMMENT '档案类型ID',
  `field_code` varchar(50) NOT NULL COMMENT '字段编码',
  `field_name` varchar(200) NOT NULL COMMENT '字段名称',
  `field_type` varchar(50) DEFAULT NULL COMMENT '字段类型: text, number, date, select, textarea',
  `field_length` int DEFAULT NULL COMMENT '字段长度',
  `is_required` tinyint DEFAULT 0 COMMENT '是否必填: 0-否, 1-是',
  `default_value` varchar(500) DEFAULT NULL COMMENT '默认值',
  `validation_rule` varchar(500) DEFAULT NULL COMMENT '校验规则',
  `option_values` text COMMENT '选项值(JSON格式)',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_field_code` (`archive_type_id`, `field_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_archive_type_id` (`archive_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='档案字段表';

-- 3.3 归档目录树表
DROP TABLE IF EXISTS `archive_category_tree`;
CREATE TABLE `archive_category_tree` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `parent_id` bigint DEFAULT 0 COMMENT '父节点ID, 0表示根节点',
  `node_code` varchar(50) NOT NULL COMMENT '节点编码',
  `node_name` varchar(200) NOT NULL COMMENT '节点名称',
  `node_type` varchar(50) NOT NULL COMMENT '节点类型: group-分组节点, archive_type-档案类型节点, data-数据节点',
  `node_level` int DEFAULT 1 COMMENT '节点层级',
  `archive_type_id` bigint DEFAULT NULL COMMENT '关联的档案类型ID',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_node_code` (`fonds_id`, `node_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='归档目录树表';

-- 3.4 年度项目表
DROP TABLE IF EXISTS `annual_project`;
CREATE TABLE `annual_project` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `archive_type_id` bigint NOT NULL COMMENT '档案类型ID',
  `project_year` varchar(10) NOT NULL COMMENT '项目年度',
  `project_code` varchar(50) NOT NULL COMMENT '项目编号',
  `project_name` varchar(200) NOT NULL COMMENT '项目名称',
  `organization_mode` varchar(50) DEFAULT NULL COMMENT '整理方式: 集中整理, 分散整理',
  `classification_table_id` bigint DEFAULT NULL COMMENT '分类表ID',
  `code_table_id` bigint DEFAULT NULL COMMENT '代码表ID',
  `organization_rule_id` bigint DEFAULT NULL COMMENT '整理规则ID',
  `is_transfer` tinyint DEFAULT 1 COMMENT '是否移交: 0-否, 1-是',
  `is_pre_numbering` tinyint DEFAULT 0 COMMENT '是否预编号: 0-否, 1-是',
  `is_display` tinyint DEFAULT 1 COMMENT '是否展示: 0-否, 1-是',
  `status` tinyint DEFAULT 0 COMMENT '状态: 0-待整理, 1-整理中, 2-已归档',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_project_code` (`fonds_id`, `project_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_archive_type_id` (`archive_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='年度项目表';

-- =============================================
-- 4. 档案管理表
-- =============================================

-- 4.1 案卷表
DROP TABLE IF EXISTS `archive_volume`;
CREATE TABLE `archive_volume` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `archive_type_id` bigint NOT NULL COMMENT '档案类型ID',
  `annual_project_id` bigint NOT NULL COMMENT '年度项目ID',
  `volume_code` varchar(100) NOT NULL COMMENT '档号/案卷编号',
  `volume_title` varchar(500) NOT NULL COMMENT '案卷题名',
  `volume_year` varchar(10) DEFAULT NULL COMMENT '案卷年度',
  `retention_period` varchar(50) DEFAULT NULL COMMENT '保管期限',
  `security_level` varchar(50) DEFAULT NULL COMMENT '密级',
  `classification_code` varchar(100) DEFAULT NULL COMMENT '分类号',
  `file_count` int DEFAULT 0 COMMENT '卷内文件数量',
  `page_count` int DEFAULT 0 COMMENT '页数',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_id` bigint DEFAULT NULL COMMENT '单位工程ID',
  `division_id` bigint DEFAULT NULL COMMENT '分部工程ID',
  `item_id` bigint DEFAULT NULL COMMENT '分项工程ID',
  `batch_id` bigint DEFAULT NULL COMMENT '检验批ID',
  `responsible_unit` varchar(200) DEFAULT NULL COMMENT '责任单位',
  `responsible_person` varchar(100) DEFAULT NULL COMMENT '责任人',
  `formation_date` date DEFAULT NULL COMMENT '形成日期',
  `acceptance_date` date DEFAULT NULL COMMENT '验收日期',
  `archive_date` date DEFAULT NULL COMMENT '归档日期',
  `volume_desc` text COMMENT '案卷描述',
  `status` tinyint DEFAULT 0 COMMENT '状态: 0-待整理, 1-整理中, 2-已编目, 3-已归档',
  `storage_location` varchar(200) DEFAULT NULL COMMENT '存放位置',
  `box_code` varchar(50) DEFAULT NULL COMMENT '盒号',
  `is_four_test_passed` tinyint DEFAULT 0 COMMENT '是否通过四性检测: 0-否, 1-是',
  `is_open` tinyint DEFAULT 0 COMMENT '是否开放: 0-否, 1-是',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_volume_code` (`fonds_id`, `volume_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_archive_type_id` (`archive_type_id`),
  KEY `idx_annual_project_id` (`annual_project_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_unit_id` (`unit_id`),
  KEY `idx_division_id` (`division_id`),
  KEY `idx_item_id` (`item_id`),
  KEY `idx_batch_id` (`batch_id`),
  FULLTEXT KEY `ft_volume_title` (`volume_title`, `volume_desc`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='案卷表';

-- 4.2 文件表
DROP TABLE IF EXISTS `archive_file`;
CREATE TABLE `archive_file` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `archive_type_id` bigint NOT NULL COMMENT '档案类型ID',
  `annual_project_id` bigint NOT NULL COMMENT '年度项目ID',
  `volume_id` bigint DEFAULT NULL COMMENT '案卷ID',
  `file_code` varchar(100) NOT NULL COMMENT '档号/文件编号',
  `file_title` varchar(500) NOT NULL COMMENT '文件题名',
  `file_year` varchar(10) DEFAULT NULL COMMENT '文件年度',
  `retention_period` varchar(50) DEFAULT NULL COMMENT '保管期限',
  `security_level` varchar(50) DEFAULT NULL COMMENT '密级',
  `classification_code` varchar(100) DEFAULT NULL COMMENT '分类号',
  `page_number` int DEFAULT NULL COMMENT '页号',
  `page_count` int DEFAULT 0 COMMENT '页数',
  `section_id` bigint DEFAULT NULL COMMENT '标段ID',
  `unit_id` bigint DEFAULT NULL COMMENT '单位工程ID',
  `division_id` bigint DEFAULT NULL COMMENT '分部工程ID',
  `item_id` bigint DEFAULT NULL COMMENT '分项工程ID',
  `batch_id` bigint DEFAULT NULL COMMENT '检验批ID',
  `responsible_unit` varchar(200) DEFAULT NULL COMMENT '责任单位',
  `responsible_person` varchar(100) DEFAULT NULL COMMENT '责任人',
  `formation_date` date DEFAULT NULL COMMENT '形成日期',
  `acceptance_date` date DEFAULT NULL COMMENT '验收日期',
  `archive_date` date DEFAULT NULL COMMENT '归档日期',
  `file_desc` text COMMENT '文件描述',
  `file_format` varchar(20) DEFAULT NULL COMMENT '文件格式',
  `file_size` bigint DEFAULT 0 COMMENT '文件大小(字节)',
  `file_path` varchar(500) DEFAULT NULL COMMENT '电子文件存储路径',
  `file_hash` varchar(64) DEFAULT NULL COMMENT '文件哈希值',
  `status` tinyint DEFAULT 0 COMMENT '状态: 0-待整理, 1-整理中, 2-已编目, 3-已归档',
  `is_four_test_passed` tinyint DEFAULT 0 COMMENT '是否通过四性检测: 0-否, 1-是',
  `is_open` tinyint DEFAULT 0 COMMENT '是否开放: 0-否, 1-是',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_file_code` (`fonds_id`, `file_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_archive_type_id` (`archive_type_id`),
  KEY `idx_annual_project_id` (`annual_project_id`),
  KEY `idx_volume_id` (`volume_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_unit_id` (`unit_id`),
  KEY `idx_division_id` (`division_id`),
  KEY `idx_item_id` (`item_id`),
  KEY `idx_batch_id` (`batch_id`),
  FULLTEXT KEY `ft_file_title` (`file_title`, `file_desc`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文件表';
