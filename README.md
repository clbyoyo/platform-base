# 芋道 ruoyi-vue-pro 二次开发成果包

> 上游：后端 `YunaiV/ruoyi-vue-pro` 的 `master-jdk17` 分支（JDK 17 / Spring Boot 3.5.16）；前端 `yudaocode/yudao-ui-admin-vue3` 的 `master` 分支。
> 生成日期：2026-12-08

## 一、本次开发内容

| # | 功能 | 说明 |
|---|---|---|
| 1 | AI / MCP 模块启用 | 启用 `yudao-module-ai1-springai`，开启 MCP Server，关闭会阻塞启动的示例 MCP Client |
| 2 | 页面配置管理 | 系统管理下新增「登录页面管理」「平台页面管理」；复用 `infra_config` 表 + 文件上传 + 主题系统 |
| 3 | 登录页定制 | 租户改为下拉选择、动态标题/Logo/主题色/背景图、品牌备案开关、首屏三点弹跳动画 |
| 4 | 平台样式动态生效 | 平台标题/Logo/浅色深色自定义配色，保存后重新登录即生效 |
| 5 | 上传修复 | 文件存储由失效的七牛云示例切为本地存储，Logo 上传恢复正常 |

后端提交 `b095f5d`（11 文件，+347/-14），前端提交 `f43dd64`（11 文件，+702/-161）。

## 二、目录结构

```
backend/      后端本次改动的 11 个文件（保持原路径，便于直接覆盖）
frontend/     前端本次改动的 11 个文件（保持原路径）
patches/      git format-patch 补丁，可一键应用
docs/         代码解读 6 篇 + 原型方案 HTML
changes.zip   22 个改动文件的打包（脱敏版）
```

## 三、复现完整可运行项目

本包只含**改动文件**，不含上游全部源码（上游约 1.4 万个文件）。按下面两步即可得到完整项目：

```bash
# 1) 克隆上游
git clone -b master-jdk17 https://github.com/YunaiV/ruoyi-vue-pro.git backend
git clone -b master https://github.com/yudaocode/yudao-ui-admin-vue3.git frontend

# 2) 应用补丁（或直接把 backend/、frontend/ 覆盖到对应目录）
cd backend && git apply ../patches/backend-jdk17.patch
cd ../frontend && git apply ../patches/frontend-vue3.patch
```

或不用补丁，直接把 `backend/`、`frontend/` 下的文件按原路径覆盖过去即可。

## 四、部署配置注意（安全）

`application-local.yaml` 中的数据库密码已替换为环境变量占位符：

```yaml
password: ${DB_PASSWORD:123456}
```

clone 后请设置环境变量 `DB_PASSWORD` 为实际密码，或自行改回本地密码。**不要把真实密码提交到仓库。**

其余部署要点（数据库名 `ruoyi-vue-pro-jdk17`、Redis、多租户 `tenant-id: 1`、登录账号 `admin/admin123`）见 `docs/` 下的部署说明。

## 五、数据库变更

执行 `backend/sql/mysql/upgrade/20261208-page-config.sql`：
- `infra_config.value` 扩为 TEXT
- 新增两个菜单（30001/30002）与按钮权限，并分配给 admin 角色

## 六、验证记录

- 后端 `mvn package` 成功，jar 约 411MB，启动约 58s
- 前端 `vite build` 成功
- 登录接口 / 页面配置保存与读取 / 菜单接口 / 文件上传与访问 全部实测通过
