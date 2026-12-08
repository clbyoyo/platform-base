-- 页面配置管理：登录页 / 平台样式
-- 1) 扩展参数配置表的 value 字段，存放配置 JSON（含图片 URL，可能超过 500 字符）
ALTER TABLE `infra_config` MODIFY COLUMN `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '参数键值';

-- 2) 新增两个菜单：系统管理 -> 登录页面管理 / 平台页面管理
-- 菜单 ID 使用 30001 / 30002，避免与现有菜单冲突
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (30001, '登录页面管理', 'infra:page-config:query', 2, 11, 1, 'login-page', 'ep:set', 'infra/pageConfig/login/index', 'PageConfigLogin', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (30002, '平台页面管理', 'infra:page-config:query', 2, 12, 1, 'platform-style', 'ep:monitor', 'infra/pageConfig/platform/index', 'PageConfigPlatform', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 3) 按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (30003, '页面配置查询', 'infra:page-config:query', 3, 1, 30001, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (30004, '页面配置更新', 'infra:page-config:update', 3, 2, 30001, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 4) 分配给超级管理员角色（role_id = 1）
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
VALUES (1, 30001, 'admin', NOW(), 'admin', NOW(), b'0', 0);
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
VALUES (1, 30002, 'admin', NOW(), 'admin', NOW(), b'0', 0);
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
VALUES (1, 30003, 'admin', NOW(), 'admin', NOW(), b'0', 0);
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
VALUES (1, 30004, 'admin', NOW(), 'admin', NOW(), b'0', 0);
