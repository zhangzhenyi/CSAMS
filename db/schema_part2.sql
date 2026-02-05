-- =============================================
-- 工地电子档案管理系统 - 数据库建表脚本(第二部分)
-- 权限管理表 + 业务流程表 + 日志表 + 系统配置表
-- =============================================

USE `csams`;

-- =============================================
-- 5. 权限管理表
-- =============================================

-- 5.1 部门表
DROP TABLE IF EXISTS `sys_dept`;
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

-- 5.2 用户表
DROP TABLE IF EXISTS `sys_user`;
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

-- 5.3 角色表
DROP TABLE IF EXISTS `sys_role`;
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

-- 5.4 菜单表
DROP TABLE IF EXISTS `sys_menu`;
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

-- 5.5 用户角色关联表
DROP TABLE IF EXISTS `sys_user_role`;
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

-- 5.6 角色菜单关联表
DROP TABLE IF EXISTS `sys_role_menu`;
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

-- =============================================
-- 6. 业务流程表
-- =============================================

-- 6.1 移交单表
DROP TABLE IF EXISTS `transfer_order`;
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

-- 6.2 移交单明细表
DROP TABLE IF EXISTS `transfer_order_detail`;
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

-- 6.3 借阅单表
DROP TABLE IF EXISTS `borrow_order`;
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

-- 6.4 借阅单明细表
DROP TABLE IF EXISTS `borrow_order_detail`;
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

-- =============================================
-- 7. 四性检测表
-- =============================================

-- 7.1 四性检测记录表
DROP TABLE IF EXISTS `four_test_record`;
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

-- =============================================
-- 8. 日志表
-- =============================================

-- 8.1 登录日志表
DROP TABLE IF EXISTS `sys_login_log`;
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

-- 8.2 操作日志表
DROP TABLE IF EXISTS `sys_operation_log`;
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

-- 8.3 数据日志表
DROP TABLE IF EXISTS `sys_data_log`;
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

-- =============================================
-- 9. 系统配置表
-- =============================================

-- 9.1 系统配置表
DROP TABLE IF EXISTS `sys_config`;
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

-- 9.2 数据字典表
DROP TABLE IF EXISTS `sys_dict`;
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

-- =============================================
-- 建表脚本完成
-- =============================================
