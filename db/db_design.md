# 工地电子档案管理系统 - 数据库设计文档

## 1. 数据库概述

### 1.1 数据库选择
- **数据库类型**: MySQL 8.0+
- **字符集**: utf8mb4
- **排序规则**: utf8mb4_general_ci
- **存储引擎**: InnoDB

### 1.2 命名规范
- 表名: 小写+下划线分隔 (如: `sys_user`, `archive_file`)
- 字段名: 小写+下划线分隔 (如: `user_name`, `create_time`)
- 主键: `id`
- 外键: `关联表名_id` (如: `role_id`, `archive_type_id`)
- 时间字段: `create_time`, `update_time`
- 逻辑删除: `is_deleted` (0-未删除, 1-已删除)

---

## 2. 核心业务表设计

### 2.1 工程部位相关表

#### 2.1.1 标段表 (project_section)
```sql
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
```

#### 2.1.2 单位工程表 (unit_project)
```sql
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
```

#### 2.1.3 分部工程表 (division_project)
```sql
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
```

#### 2.1.4 分项工程表 (item_project)
```sql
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
```

#### 2.1.5 检验批表 (inspection_batch)
```sql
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
```

---

### 2.2 档案基础表

#### 2.2.1 档案类型表 (archive_type)
```sql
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
```

#### 2.2.2 档案字段表 (archive_field)
```sql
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
```

#### 2.2.3 归档目录树表 (archive_category_tree)
```sql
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
```

#### 2.2.4 年度项目表 (annual_project)
```sql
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
```

---

### 2.3 档案管理表

#### 2.3.1 案卷表 (archive_volume)
```sql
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
```

#### 2.3.2 文件表 (archive_file)
```sql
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
```

---

### 2.4 权限管理表

#### 2.4.1 用户表 (sys_user)
```sql
CREATE TABLE `sys_user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `user_name` varchar(50) NOT NULL COMMENT '用户账号',
  `real_name` varchar(100) NOT NULL COMMENT '真实姓名',
  `password` varchar(255) NOT NULL COMMENT '密码(BCrypt加密)',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `dept_id` bigint DEFAULT NULL COMMENT '部门ID',
  `position` varchar(100) DEFAULT NULL COMMENT '职位',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  `last_login_ip` varchar(50) DEFAULT NULL COMMENT '最后登录IP',
  `login_count` int DEFAULT 0 COMMENT '登录次数',
  `expire_time` datetime DEFAULT NULL COMMENT '密码过期时间',
  `is_locked` tinyint DEFAULT 0 COMMENT '是否锁定: 0-否, 1-是',
  `lock_time` datetime DEFAULT NULL COMMENT '锁定时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_name` (`fonds_id`, `user_name`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_dept_id` (`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

#### 2.4.2 角色表 (sys_role)
```sql
CREATE TABLE `sys_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `role_code` varchar(50) NOT NULL COMMENT '角色编码',
  `role_name` varchar(100) NOT NULL COMMENT '角色名称',
  `role_type` varchar(50) NOT NULL COMMENT '角色类型: function-功能角色, data_operation-数据操作角色, data_view-数据浏览角色',
  `role_desc` varchar(500) DEFAULT NULL COMMENT '角色描述',
  `data_scope` varchar(50) DEFAULT NULL COMMENT '数据权限范围: all-全部, dept-本部门, dept_and_child-本部门及子部门, self-仅本人, custom-自定义',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`fonds_id`, `role_code`),
  KEY `idx_fonds_id` (`fonds_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';
```

#### 2.4.3 部门表 (sys_dept)
```sql
CREATE TABLE `sys_dept` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `parent_id` bigint DEFAULT 0 COMMENT '父部门ID, 0表示顶级部门',
  `dept_code` varchar(50) NOT NULL COMMENT '部门编码',
  `dept_name` varchar(200) NOT NULL COMMENT '部门名称',
  `dept_type` varchar(50) DEFAULT NULL COMMENT '部门类型',
  `leader` varchar(100) DEFAULT NULL COMMENT '负责人',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dept_code` (`fonds_id`, `dept_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门表';
```

#### 2.4.4 用户角色关联表 (sys_user_role)
```sql
CREATE TABLE `sys_user_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`, `role_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';
```

#### 2.4.5 角色菜单关联表 (sys_role_menu)
```sql
CREATE TABLE `sys_role_menu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_menu` (`role_id`, `menu_id`),
  KEY `idx_role_id` (`role_id`),
  KEY `idx_menu_id` (`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';
```

#### 2.4.6 菜单表 (sys_menu)
```sql
CREATE TABLE `sys_menu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `parent_id` bigint DEFAULT 0 COMMENT '父菜单ID, 0表示顶级菜单',
  `menu_name` varchar(100) NOT NULL COMMENT '菜单名称',
  `menu_code` varchar(50) DEFAULT NULL COMMENT '菜单编码',
  `menu_type` varchar(20) NOT NULL COMMENT '菜单类型: directory-目录, menu-菜单, button-按钮',
  `menu_icon` varchar(100) DEFAULT NULL COMMENT '菜单图标',
  `menu_path` varchar(200) DEFAULT NULL COMMENT '路由路径',
  `component_path` varchar(200) DEFAULT NULL COMMENT '组件路径',
  `permission_code` varchar(100) DEFAULT NULL COMMENT '权限标识',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `is_visible` tinyint DEFAULT 1 COMMENT '是否可见: 0-否, 1-是',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_menu_type` (`menu_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';
```

---

### 2.5 全宗管理表

#### 2.5.1 全宗表 (sys_fonds)
```sql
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
```

---

### 2.6 业务流程表

#### 2.6.1 移交单表 (transfer_order)
```sql
CREATE TABLE `transfer_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `order_code` varchar(50) NOT NULL COMMENT '移交单编号',
  `order_title` varchar(200) NOT NULL COMMENT '移交单标题',
  `transfer_unit` varchar(200) NOT NULL COMMENT '移交单位',
  `receive_unit` varchar(200) NOT NULL COMMENT '接收单位',
  `transfer_person` varchar(100) DEFAULT NULL COMMENT '移交人',
  `receive_person` varchar(100) DEFAULT NULL COMMENT '接收人',
  `transfer_date` date DEFAULT NULL COMMENT '移交日期',
  `volume_count` int DEFAULT 0 COMMENT '案卷数量',
  `file_count` int DEFAULT 0 COMMENT '文件数量',
  `order_desc` text COMMENT '移交说明',
  `status` tinyint DEFAULT 0 COMMENT '状态: 0-待提交, 1-待审核, 2-待验收, 3-已验收, 4-已驳回',
  `audit_opinion` text COMMENT '审核意见',
  `acceptance_opinion` text COMMENT '验收意见',
  `is_four_test_passed` tinyint DEFAULT 0 COMMENT '是否通过四性检测: 0-否, 1-是',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_code` (`fonds_id`, `order_code`),
  KEY `idx_fonds_id` (`fonds_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='移交单表';
```

#### 2.6.2 移交单明细表 (transfer_order_detail)
```sql
CREATE TABLE `transfer_order_detail` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `transfer_order_id` bigint NOT NULL COMMENT '移交单ID',
  `archive_type` varchar(50) DEFAULT NULL COMMENT '档案类型: volume-案卷, file-文件',
  `archive_id` bigint NOT NULL COMMENT '档案ID(案卷ID或文件ID)',
  `archive_code` varchar(100) NOT NULL COMMENT '档案编号',
  `archive_title` varchar(500) NOT NULL COMMENT '档案题名',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_transfer_order_id` (`transfer_order_id`),
  KEY `idx_archive_id` (`archive_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='移交单明细表';
```

#### 2.6.3 借阅单表 (borrow_order)
```sql
CREATE TABLE `borrow_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `order_code` varchar(50) NOT NULL COMMENT '借阅单编号',
  `borrower` bigint NOT NULL COMMENT '借阅人ID',
  `borrower_name` varchar(100) NOT NULL COMMENT '借阅人姓名',
  `borrow_unit` varchar(200) DEFAULT NULL COMMENT '借阅单位',
  `borrow_type` varchar(50) NOT NULL COMMENT '借阅类型: electronic-电子借阅, physical-实体借阅',
  `borrow_purpose` varchar(500) DEFAULT NULL COMMENT '借阅目的',
  `borrow_date` date DEFAULT NULL COMMENT '借阅日期',
  `return_date` date DEFAULT NULL COMMENT '应还日期',
  `actual_return_date` date DEFAULT NULL COMMENT '实际归还日期',
  `volume_count` int DEFAULT 0 COMMENT '案卷数量',
  `file_count` int DEFAULT 0 COMMENT '文件数量',
  `borrow_desc` text COMMENT '借阅说明',
  `status` tinyint DEFAULT 0 COMMENT '状态: 0-待审批, 1-待领取, 2-借阅中, 3-已归还, 4-已逾期, 5-已驳回',
  `audit_opinion` text COMMENT '审批意见',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_code` (`fonds_id`, `order_code`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_borrower` (`borrower`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅单表';
```

#### 2.6.4 借阅单明细表 (borrow_order_detail)
```sql
CREATE TABLE `borrow_order_detail` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `borrow_order_id` bigint NOT NULL COMMENT '借阅单ID',
  `archive_type` varchar(50) DEFAULT NULL COMMENT '档案类型: volume-案卷, file-文件',
  `archive_id` bigint NOT NULL COMMENT '档案ID(案卷ID或文件ID)',
  `archive_code` varchar(100) NOT NULL COMMENT '档案编号',
  `archive_title` varchar(500) NOT NULL COMMENT '档案题名',
  `is_returned` tinyint DEFAULT 0 COMMENT '是否已归还: 0-否, 1-是',
  `return_time` datetime DEFAULT NULL COMMENT '归还时间',
  `sort_order` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_borrow_order_id` (`borrow_order_id`),
  KEY `idx_archive_id` (`archive_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅单明细表';
```

---

### 2.7 四性检测表

#### 2.7.1 四性检测记录表 (four_test_record)
```sql
CREATE TABLE `four_test_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `transfer_order_id` bigint DEFAULT NULL COMMENT '移交单ID',
  `archive_type` varchar(50) DEFAULT NULL COMMENT '档案类型: volume-案卷, file-文件',
  `archive_id` bigint NOT NULL COMMENT '档案ID',
  `test_authenticity` tinyint DEFAULT 0 COMMENT '真实性检测: 0-未通过, 1-通过',
  `test_integrity` tinyint DEFAULT 0 COMMENT '完整性检测: 0-未通过, 1-通过',
  `test_usability` tinyint DEFAULT 0 COMMENT '可用性检测: 0-未通过, 1-通过',
  `test_security` tinyint DEFAULT 0 COMMENT '安全性检测: 0-未通过, 1-通过',
  `is_passed` tinyint DEFAULT 0 COMMENT '是否通过: 0-否, 1-是',
  `test_result` text COMMENT '检测结果详情(JSON格式)',
  `test_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '检测时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_transfer_order_id` (`transfer_order_id`),
  KEY `idx_archive_id` (`archive_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='四性检测记录表';
```

---

### 2.8 日志表

#### 2.8.1 登录日志表 (sys_login_log)
```sql
CREATE TABLE `sys_login_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `user_name` varchar(50) NOT NULL COMMENT '用户账号',
  `real_name` varchar(100) DEFAULT NULL COMMENT '真实姓名',
  `login_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
  `logout_time` datetime DEFAULT NULL COMMENT '登出时间',
  `login_ip` varchar(50) DEFAULT NULL COMMENT '登录IP',
  `login_location` varchar(200) DEFAULT NULL COMMENT '登录地点',
  `browser` varchar(100) DEFAULT NULL COMMENT '浏览器',
  `os` varchar(100) DEFAULT NULL COMMENT '操作系统',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-失败, 1-成功',
  `fail_reason` varchar(500) DEFAULT NULL COMMENT '失败原因',
  PRIMARY KEY (`id`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_login_time` (`login_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='登录日志表';
```

#### 2.8.2 操作日志表 (sys_operation_log)
```sql
CREATE TABLE `sys_operation_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `user_name` varchar(50) NOT NULL COMMENT '用户账号',
  `real_name` varchar(100) DEFAULT NULL COMMENT '真实姓名',
  `module` varchar(100) DEFAULT NULL COMMENT '模块名称',
  `operation_type` varchar(50) DEFAULT NULL COMMENT '操作类型: add-新增, update-修改, delete-删除, query-查询',
  `operation_desc` varchar(500) DEFAULT NULL COMMENT '操作描述',
  `request_method` varchar(10) DEFAULT NULL COMMENT '请求方法',
  `request_url` varchar(500) DEFAULT NULL COMMENT '请求URL',
  `request_params` text COMMENT '请求参数',
  `response_result` text COMMENT '响应结果',
  `execute_time` int DEFAULT 0 COMMENT '执行时间(毫秒)',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-失败, 1-成功',
  `error_msg` text COMMENT '错误信息',
  `operation_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_operation_time` (`operation_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';
```

#### 2.8.3 数据日志表 (sys_data_log)
```sql
CREATE TABLE `sys_data_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint NOT NULL COMMENT '全宗ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `user_name` varchar(50) NOT NULL COMMENT '用户账号',
  `table_name` varchar(100) DEFAULT NULL COMMENT '表名',
  `data_id` bigint DEFAULT NULL COMMENT '数据ID',
  `operation_type` varchar(20) DEFAULT NULL COMMENT '操作类型: insert-插入, update-更新, delete-删除',
  `old_data` text COMMENT '旧数据(JSON格式)',
  `new_data` text COMMENT '新数据(JSON格式)',
  `operation_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`),
  KEY `idx_fonds_id` (`fonds_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_table_name` (`table_name`),
  KEY `idx_operation_time` (`operation_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据日志表';
```

---

### 2.9 系统配置表

#### 2.9.1 系统配置表 (sys_config)
```sql
CREATE TABLE `sys_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fonds_id` bigint DEFAULT NULL COMMENT '全宗ID, NULL表示全局配置',
  `config_key` varchar(100) NOT NULL COMMENT '配置键',
  `config_value` text COMMENT '配置值',
  `config_type` varchar(50) DEFAULT NULL COMMENT '配置类型: string-字符串, number-数字, boolean-布尔, json-JSON',
  `config_desc` varchar(500) DEFAULT NULL COMMENT '配置描述',
  `is_system` tinyint DEFAULT 0 COMMENT '是否系统配置: 0-否, 1-是',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_config_key` (`fonds_id`, `config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';
```

#### 2.9.2 数据字典表 (sys_dict)
```sql
CREATE TABLE `sys_dict` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `dict_type` varchar(100) NOT NULL COMMENT '字典类型',
  `dict_label` varchar(200) NOT NULL COMMENT '字典标签',
  `dict_value` varchar(200) NOT NULL COMMENT '字典值',
  `dict_sort` int DEFAULT 0 COMMENT '字典排序',
  `css_class` varchar(100) DEFAULT NULL COMMENT '样式类名',
  `is_default` tinyint DEFAULT 0 COMMENT '是否默认: 0-否, 1-是',
  `status` tinyint DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint DEFAULT 0 COMMENT '是否删除: 0-否, 1-是',
  PRIMARY KEY (`id`),
  KEY `idx_dict_type` (`dict_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据字典表';
```

---

## 3. 表关系说明

### 3.1 核心关系

```
sys_fonds (全宗)
  ├── project_section (标段)
  │     ├── unit_project (单位工程)
  │     │     ├── division_project (分部工程)
  │     │     │     ├── item_project (分项工程)
  │     │     │     │     └── inspection_batch (检验批)
  │     │     │     │
  │     │     │     ├── archive_volume (案卷)
  │     │     │     │     └── archive_file (文件)
  │     │     │     │
  │     │     │     └── archive_file (文件)
  │     │     │
  │     │     └── archive_file (文件)
  │     │
  │     ├── archive_volume (案卷)
  │     │     └── archive_file (文件)
  │     │
  │     └── archive_file (文件)
  │
  ├── archive_type (档案类型)
  │     ├── archive_field (档案字段)
  │     ├── annual_project (年度项目)
  │     ├── archive_volume (案卷)
  │     └── archive_file (文件)
  │
  ├── sys_dept (部门)
  │     └── sys_user (用户)
  │           └── sys_user_role (用户角色)
  │                 └── sys_role (角色)
  │                       └── sys_role_menu (角色菜单)
  │                             └── sys_menu (菜单)
  │
  ├── transfer_order (移交单)
  │     └── transfer_order_detail (移交单明细)
  │
  ├── borrow_order (借阅单)
  │     └── borrow_order_detail (借阅单明细)
  │
  └── four_test_record (四性检测记录)
```

### 3.2 工程部位关联关系

- 案卷和文件可以关联到任意工程部位层级(标段、单位工程、分部工程、分项工程、检验批)
- 通过 `section_id`, `unit_id`, `division_id`, `item_id`, `batch_id` 字段实现关联
- 支持从档案追溯到工程部位,也支持从工程部位追溯档案

---

## 4. 索引设计说明

### 4.1 主键索引
所有表都使用自增主键 `id`,并创建主键索引

### 4.2 唯一索引
- 用户账号: `uk_user_name` (`fonds_id`, `user_name`)
- 档案编号: `uk_volume_code`, `uk_file_code`
- 业务单据编号: `uk_order_code` (移交单、借阅单)

### 4.3 普通索引
- 全宗ID: 所有业务表都有 `idx_fonds_id`
- 工程部位ID: `idx_section_id`, `idx_unit_id`, `idx_division_id`, `idx_item_id`, `idx_batch_id`
- 档案类型ID: `idx_archive_type_id`
- 用户ID: `idx_user_id`
- 时间字段: `idx_create_time`, `idx_login_time`, `idx_operation_time`

### 4.4 全文索引
- 案卷题名和描述: `ft_volume_title` (`volume_title`, `volume_desc`)
- 文件题名和描述: `ft_file_title` (`file_title`, `file_desc`)

---

## 5. 数据库初始化脚本

详见 `schema.sql` 和 `data.sql` 文件。

---

**文档结束**
