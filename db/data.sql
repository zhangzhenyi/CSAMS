-- =============================================
-- 工地电子档案管理系统 - 初始化数据脚本
-- =============================================

USE `csams`;

-- =============================================
-- 1. 全宗初始数据
-- =============================================

INSERT INTO `sys_fonds` (`fonds_code`, `fonds_name`, `fonds_type`, `server_name`, `contact_person`, `contact_phone`, `status`, `remark`) VALUES
('F20250001', '示例工地项目', '工地全宗', 'csams-server', '张三', '13800138000', 1, '示例全宗数据');

-- =============================================
-- 2. 部门初始数据
-- =============================================

INSERT INTO `sys_dept` (`fonds_id`, `parent_id`, `dept_code`, `dept_name`, `dept_type`, `leader`, `phone`, `sort_order`, `status`) VALUES
(1, 0, 'ROOT', '示例工地项目', 'project', '李四', '13900139000', 1, 1),
(1, 1, 'S001', '施工单位', 'construction', '王五', '13700137000', 1, 1),
(1, 1, 'S002', '监理单位', 'supervision', '赵六', '13600136000', 2, 1),
(1, 1, 'S003', '业主单位', 'owner', '孙七', '13500135000', 3, 1);

-- =============================================
-- 3. 用户初始数据
-- =============================================

-- 密码: Admin@123 (BCrypt加密)
INSERT INTO `sys_user` (`fonds_id`, `user_name`, `real_name`, `password`, `phone`, `email`, `dept_id`, `position`, `status`, `expire_time`) VALUES
(1, 'admin', '系统管理员', '$2a$10$QvqJq8QvqJq8QvqJq8Qvq8QvqJq8QvqJq8QvqJq8QvqJq8Qvq', '13800138000', 'admin@example.com', 1, '系统管理员', 1, '2027-12-31 23:59:59'),
(1, 'project_chief', '项目总工', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138001', 'chief@example.com', 1, '项目总工', 1, '2027-12-31 23:59:59'),
(1, 'construction_mgr', '施工管理员', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138002', 'construction@example.com', 2, '施工管理员', 1, '2027-12-31 23:59:59'),
(1, 'supervisor', '监理工程师', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138003', 'supervisor@example.com', 3, '监理工程师', 1, '2027-12-31 23:59:59'),
(1, 'owner_rep', '业主代表', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138004', 'owner@example.com', 4, '业主代表', 1, '2027-12-31 23:59:59'),
(1, 'inspector', '质检员', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138005', 'inspector@example.com', 2, '质检员', 1, '2027-12-31 23:59:59'),
(1, 'tester', '试验员', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138006', 'tester@example.com', 2, '试验员', 1, '2027-12-31 23:59:59'),
(1, 'common_user', '普通用户', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800138007', 'user@example.com', 2, '普通员工', 1, '2027-12-31 23:59:59');

-- =============================================
-- 4. 角色初始数据
-- =============================================

INSERT INTO `sys_role` (`fonds_id`, `role_code`, `role_name`, `role_type`, `role_desc`, `data_scope`, `sort_order`, `status`) VALUES
(1, 'ROLE_ADMIN', '系统管理员', 'function', '系统最高管理员,负责系统配置和用户管理', 'all', 1, 1),
(1, 'ROLE_PROJECT_CHIEF', '项目总工', 'function', '工程项目技术总负责人,负责整体技术档案管理', 'all', 2, 1),
(1, 'ROLE_CONSTRUCTION_MGR', '施工管理员', 'function', '施工单位档案管理人员', 'dept', 3, 1),
(1, 'ROLE_SUPERVISOR', '监理工程师', 'function', '监理单位人员,负责监理档案管理和档案审核', 'dept', 4, 1),
(1, 'ROLE_OWNER_REP', '业主代表', 'function', '业主单位人员,负责档案验收', 'dept', 5, 1),
(1, 'ROLE_INSPECTOR', '质检员', 'function', '质检人员,负责质检档案管理', 'self', 6, 1),
(1, 'ROLE_TESTER', '试验员', 'function', '试验人员,负责试验档案管理', 'self', 7, 1),
(1, 'ROLE_COMMON_USER', '普通用户', 'function', '其他参建人员,仅具备浏览权限', 'self', 8, 1);

-- =============================================
-- 5. 菜单初始数据
-- =============================================

-- 一级菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_icon`, `menu_path`, `sort_order`, `is_visible`, `status`) VALUES
(0, '系统管理', 'SYSTEM', 'directory', 'setting', '/system', 1, 1, 1),
(0, '档案管理', 'ARCHIVE', 'directory', 'folder', '/archive', 2, 1, 1),
(0, '档案收集', 'COLLECTION', 'directory', 'upload', '/collection', 3, 1, 1),
(0, '档案利用', 'UTILIZATION', 'directory', 'search', '/utilization', 4, 1, 1),
(0, '个人中心', 'PERSONAL', 'directory', 'user', '/personal', 5, 1, 1);

-- 系统管理子菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_path`, `component_path`, `permission_code`, `sort_order`, `is_visible`, `status`) VALUES
(1, '用户管理', 'USER_MGMT', 'menu', '/system/user', 'system/user/index', 'system:user:list', 1, 1, 1),
(1, '角色管理', 'ROLE_MGMT', 'menu', '/system/role', 'system/role/index', 'system:role:list', 2, 1, 1),
(1, '部门管理', 'DEPT_MGMT', 'menu', '/system/dept', 'system/dept/index', 'system:dept:list', 3, 1, 1),
(1, '菜单管理', 'MENU_MGMT', 'menu', '/system/menu', 'system/menu/index', 'system:menu:list', 4, 1, 1),
(1, '全宗管理', 'FONDS_MGMT', 'menu', '/system/fonds', 'system/fonds/index', 'system:fonds:list', 5, 1, 1),
(1, '系统配置', 'CONFIG_MGMT', 'menu', '/system/config', 'system/config/index', 'system:config:list', 6, 1, 1),
(1, '日志管理', 'LOG_MGMT', 'menu', '/system/log', 'system/log/index', 'system:log:list', 7, 1, 1);

-- 档案管理子菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_path`, `component_path`, `permission_code`, `sort_order`, `is_visible`, `status`) VALUES
(2, '档案类型', 'ARCHIVE_TYPE', 'menu', '/archive/type', 'archive/type/index', 'archive:type:list', 1, 1, 1),
(2, '归档目录树', 'CATEGORY_TREE', 'menu', '/archive/category', 'archive/category/index', 'archive:category:list', 2, 1, 1),
(2, '年度项目', 'ANNUAL_PROJECT', 'menu', '/archive/project', 'archive/project/index', 'archive:project:list', 3, 1, 1),
(2, '案卷管理', 'VOLUME_MGMT', 'menu', '/archive/volume', 'archive/volume/index', 'archive:volume:list', 4, 1, 1),
(2, '文件管理', 'FILE_MGMT', 'menu', '/archive/file', 'archive/file/index', 'archive:file:list', 5, 1, 1);

-- 档案收集子菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_path`, `component_path`, `permission_code`, `sort_order`, `is_visible`, `status`) VALUES
(3, '数据维护', 'DATA_MAINTENANCE', 'menu', '/collection/maintenance', 'collection/maintenance/index', 'collection:maintenance:list', 1, 1, 1),
(3, '数据整理', 'DATA_ORGANIZATION', 'menu', '/collection/organization', 'collection/organization/index', 'collection:organization:list', 2, 1, 1),
(3, '移交管理', 'TRANSFER_MGMT', 'menu', '/collection/transfer', 'collection/transfer/index', 'collection:transfer:list', 3, 1, 1);

-- 档案利用子菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_path`, `component_path`, `permission_code`, `sort_order`, `is_visible`, `status`) VALUES
(4, '智能检索', 'SMART_SEARCH', 'menu', '/utilization/search', 'utilization/search/index', 'utilization:search:list', 1, 1, 1),
(4, '借阅管理', 'BORROW_MGMT', 'menu', '/utilization/borrow', 'utilization/borrow/index', 'utilization:borrow:list', 2, 1, 1),
(4, '统计报表', 'STATISTICS', 'menu', '/utilization/statistics', 'utilization/statistics/index', 'utilization:statistics:list', 3, 1, 1);

-- 个人中心子菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_code`, `menu_type`, `menu_path`, `component_path`, `permission_code`, `sort_order`, `is_visible`, `status`) VALUES
(5, '个人信息', 'PROFILE', 'menu', '/personal/profile', 'personal/profile/index', 'personal:profile:view', 1, 1, 1),
(5, '修改密码', 'CHANGE_PASSWORD', 'menu', '/personal/password', 'personal/password/index', 'personal:password:change', 2, 1, 1),
(5, '流程中心', 'WORKFLOW_CENTER', 'menu', '/personal/workflow', 'personal/workflow/index', 'personal:workflow:list', 3, 1, 1),
(5, '我的消息', 'MY_MESSAGE', 'menu', '/personal/message', 'personal/message/index', 'personal:message:list', 4, 1, 1),
(5, '我的借阅', 'MY_BORROW', 'menu', '/personal/borrow', 'personal/borrow/index', 'personal:borrow:list', 5, 1, 1);

-- =============================================
-- 6. 用户角色关联数据
-- =============================================

INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES
(1, 1), -- admin -> 系统管理员
(2, 2), -- project_chief -> 项目总工
(3, 3), -- construction_mgr -> 施工管理员
(4, 4), -- supervisor -> 监理工程师
(5, 5), -- owner_rep -> 业主代表
(6, 6), -- inspector -> 质检员
(7, 7), -- tester -> 试验员
(8, 8); -- common_user -> 普通用户

-- =============================================
-- 7. 角色菜单关联数据
-- =============================================

-- 系统管理员拥有所有菜单权限
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 1, id FROM sys_menu;

-- 项目总工拥有除系统管理外的所有权限
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 2, id FROM sys_menu WHERE parent_id != 1 AND id NOT IN (1);

-- 其他角色权限(简化处理,实际应根据业务需求配置)
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 3, id FROM sys_menu WHERE parent_id IN (2, 3, 4, 5); -- 施工管理员

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 4, id FROM sys_menu WHERE parent_id IN (2, 3, 4, 5); -- 监理工程师

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 5, id FROM sys_menu WHERE parent_id IN (2, 3, 4, 5); -- 业主代表

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 6, id FROM sys_menu WHERE parent_id IN (2, 3); -- 质检员

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 7, id FROM sys_menu WHERE parent_id IN (2, 3); -- 试验员

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 8, id FROM sys_menu WHERE parent_id IN (4, 5); -- 普通用户

-- =============================================
-- 8. 数据字典初始数据
-- =============================================

-- 档案类别
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('archive_category', 'A类-立项文件', 'A', 1, 0, 1),
('archive_category', 'B类-建设用地文件', 'B', 2, 0, 1),
('archive_category', 'C类-勘察设计文件', 'C', 3, 0, 1),
('archive_category', 'D类-招投标及合同文件', 'D', 4, 0, 1),
('archive_category', 'E类-开工审批文件', 'E', 5, 0, 1),
('archive_category', 'F类-竣工验收文件', 'F', 6, 0, 1),
('archive_category', 'G类-施工文件', 'G', 7, 1, 1),
('archive_category', 'H类-监理文件', 'H', 8, 0, 1),
('archive_category', 'I类-竣工图', 'I', 9, 0, 1),
('archive_category', 'J类-其他文件', 'J', 10, 0, 1);

-- 保管期限
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('retention_period', '永久', '永久', 1, 0, 1),
('retention_period', '长期', '30年', 2, 1, 1),
('retention_period', '短期', '10年', 3, 0, 1);

-- 密级
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('security_level', '公开', '公开', 1, 1, 1),
('security_level', '内部', '内部', 2, 0, 1),
('security_level', '机密', '机密', 3, 0, 1),
('security_level', '绝密', '绝密', 4, 0, 1);

-- 整理方式
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('organization_mode', '集中整理', '集中整理', 1, 1, 1),
('organization_mode', '分散整理', '分散整理', 2, 0, 1);

-- 移交单状态
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('transfer_order_status', '待提交', '0', 1, 0, 1),
('transfer_order_status', '待审核', '1', 2, 0, 1),
('transfer_order_status', '待验收', '2', 3, 0, 1),
('transfer_order_status', '已验收', '3', 4, 0, 1),
('transfer_order_status', '已驳回', '4', 5, 0, 1);

-- 借阅单状态
INSERT INTO `sys_dict` (`dict_type`, `dict_label`, `dict_value`, `dict_sort`, `is_default`, `status`) VALUES
('borrow_order_status', '待审批', '0', 1, 0, 1),
('borrow_order_status', '待领取', '1', 2, 0, 1),
('borrow_order_status', '借阅中', '2', 3, 0, 1),
('borrow_order_status', '已归还', '3', 4, 0, 1),
('borrow_order_status', '已逾期', '4', 5, 0, 1),
('borrow_order_status', '已驳回', '5', 6, 0, 1);

-- =============================================
-- 9. 档案类型初始数据
-- =============================================

INSERT INTO `archive_type` (`fonds_id`, `type_code`, `type_name`, `type_category`, `type_desc`, `data_level`, `is_enabled`, `sort_order`) VALUES
(1, 'QUALITY', '质检档案', 'G', '质检资料:隐蔽工程、检验批、分项分部工程验收记录', 5, 1, 1),
(1, 'TEST', '试验档案', 'G', '试验资料:原材料试验、混凝土试验、土工试验、桩基检测等', 5, 1, 2),
(1, 'CONSTRUCTION', '施工管理档案', 'G', '施工管理资料:施工组织设计、施工方案、技术交底、施工日志', 5, 1, 3),
(1, 'SUPERVISION', '监理档案', 'H', '监理资料:监理规划、监理细则、监理日志、平行检验记录', 5, 1, 4),
(1, 'DESIGN', '设计档案', 'C', '设计资料:设计图纸、设计变更、技术核定单', 5, 1, 5),
(1, 'APPROVAL', '审批档案', 'E', '审批资料:政府批文、许可证、备案文件', 5, 1, 6),
(1, 'CONTRACT', '合同档案', 'D', '合同资料:招投标文件、施工合同、监理合同', 5, 1, 7),
(1, 'ACCEPTANCE', '验收档案', 'F', '验收资料:中间验收、竣工验收、竣工图', 5, 1, 8),
(1, 'IMAGE', '影像档案', 'G', '影像资料:施工照片、航拍视频、巡检影像', 5, 1, 9),
(1, 'OTHER', '其他档案', 'J', '其他资料:会议纪要、联系单、签证单等', 5, 1, 10);

-- =============================================
-- 10. 归档目录树初始数据
-- =============================================

-- 根节点
INSERT INTO `archive_category_tree` (`fonds_id`, `parent_id`, `node_code`, `node_name`, `node_type`, `node_level`, `sort_order`) VALUES
(1, 0, 'ROOT', '工程项目档案', 'group', 1, 1);

-- A-J类一级节点
INSERT INTO `archive_category_tree` (`fonds_id`, `parent_id`, `node_code`, `node_name`, `node_type`, `node_level`, `sort_order`) VALUES
(1, 1, 'A', 'A类-立项文件', 'group', 2, 1),
(1, 1, 'B', 'B类-建设用地文件', 'group', 2, 2),
(1, 1, 'C', 'C类-勘察设计文件', 'group', 2, 3),
(1, 1, 'D', 'D类-招投标及合同文件', 'group', 2, 4),
(1, 1, 'E', 'E类-开工审批文件', 'group', 2, 5),
(1, 1, 'F', 'F类-竣工验收文件', 'group', 2, 6),
(1, 1, 'G', 'G类-施工文件', 'group', 2, 7),
(1, 1, 'H', 'H类-监理文件', 'group', 2, 8),
(1, 1, 'I', 'I类-竣工图', 'group', 2, 9),
(1, 1, 'J', 'J类-其他文件', 'group', 2, 10);

-- =============================================
-- 11. 系统配置初始数据
-- =============================================

INSERT INTO `sys_config` (`config_key`, `config_value`, `config_type`, `config_desc`, `is_system`, `status`) VALUES
('system.name', '工地电子档案管理系统', 'string', '系统名称', 1, 1),
('system.max_file_size', '524288000', 'number', '最大文件上传大小(字节,默认500MB)', 1, 1),
('system.max_batch_size', '100', 'number', '批量上传最大文件数', 1, 1),
('system.password_expire_days', '90', 'number', '密码过期天数', 1, 1),
('system.max_login_fail', '5', 'number', '最大登录失败次数', 1, 1),
('system.lock_time', '30', 'number', '账户锁定时间(分钟)', 1, 1),
('system.watermark_enabled', 'false', 'boolean', '是否启用水印', 0, 1),
('system.ocr_enabled', 'false', 'boolean', '是否启用OCR识别', 0, 1),
('archive.default_retention_period', '30年', 'string', '默认保管期限', 0, 1),
('archive.default_security_level', '内部', 'string', '默认密级', 0, 1);

-- =============================================
-- 初始化数据完成
-- =============================================
