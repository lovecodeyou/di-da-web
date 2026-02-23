# DiDaWeb - 仿滴答清单时间管理系统

> 一款仿照滴答清单UI风格和交互逻辑的时间管理应用，支持移动端和PC端自适应

---

## 📖 目录

- [系统概述](#系统概述)
- [功能特性](#功能特性)
- [技术架构](#技术架构)
- [数据存储规范](#数据存储规范)
- [快速开始](#快速开始)
- [部署说明](#部署说明)

---

## 🎯 系统概述

仿造滴答清单的UI风格以及交互逻辑，支持移动端以及PC端浏览器自适应。

---

## ✨ 功能特性

### 1. 用户认证

| 功能 | 说明 |
|------|------|
| 用户注册 | 用户名、密码、昵称注册 |
| 用户登录 | 用户名密码登录，支持"记住我"功能 |
| JWT认证 | 基于JWT Token的无状态认证机制 |
| 登录拦截 | 未登录用户自动跳转登录页 |
| 个人信息 | 支持修改昵称、邮箱、手机号 |
| 头像管理 | 支持本地上传图片或使用外部链接 |
| 密码修改 | 需验证原密码后修改 |

### 2. 效率工具

#### 🍅 番茄专注

- 25分钟专注 + 5分钟休息循环
- 记录专注时长，支持白噪音滴答声
- 专注完成弹框支持取消操作
- 与任务关联

#### 📅 习惯打卡

- 预设 **60+** 习惯模板
- 自定义打卡规则，支持习惯删除
- 打卡日历展示，支持年份/月份快速切换
- 中国节假日显示（2025-2027年数据）
- 连续打卡天数统计
- 打卡日志功能（支持按习惯/按日期查看）
- 打卡心情记录（很棒/还行/一般/累了）

#### 📊 数据统计

- 任务完成率、专注时长、习惯打卡趋势
- 多维度复盘分析

### 3. 提醒系统

| 提醒类型 | 说明 |
|----------|------|
| 时间提醒 | 单次/多次提醒，支持提前提醒（5分钟/1小时/1天） |
| 持续提醒 | 响铃至任务处理，避免遗漏 |
| 微信提醒 | 绑定微信接收提醒，跨设备同步 |
| 艾宾浩斯提醒 | 按记忆曲线设置复习提醒，适配学习场景 |

### 4. 数据导出

#### 导出内容

- 📋 习惯数据导出：Excel格式，包含习惯详情
- ✅ 打卡记录导出：日期、习惯名称、心情、备注
- ⏱️ 专注记录导出：日期、时长、类型、状态
- 📝 任务数据导出：标题、优先级、状态、截止时间

#### 导出特性

- ✨ 所有编码字段转换为中文描述（人类可读格式）
- 📐 Excel列宽自适应内容长度
- 🔐 支持JWT认证的文件下载

### 5. 更新历史

- 📜 时间线样式展示版本更新记录
- ⭐ 最新版本高亮显示
- 🔍 支持新增/修复/优化/重构等类型标识
- 🎬 动画过渡效果

### 6. 用户反馈

- 🐛 支持四种反馈类型：Bug反馈、功能建议、使用问题、其他
- 📊 支持优先级设置（一般/重要/紧急）
- 📧 支持联系方式填写
- 💬 显示反馈状态（待处理/已回复）
- 📝 支持官方回复展示

---

## 🛠️ 技术架构

### 前端技术栈

| 技术 | 说明 |
|------|------|
| jQuery 3.7.0 | DOM操作与Ajax |
| HTML5 + CSS3 | 页面结构与样式 |
| JavaScript (ES6+) | 交互逻辑 |
| Bootstrap 5.3.0 | 响应式UI框架 |
| Bootstrap Icons 1.11.0 | 图标库 |
| Font Awesome 6.4.0 | 图标库 |
| Chart.js | 数据可视化 |

### 后端技术栈

| 技术 | 说明 |
|------|------|
| Maven | 项目构建管理 |
| Spring Boot 3.2.0 | 核心框架 |
| MySQL 8.0+ | 数据库 |
| JDK 17 | 运行环境 |
| Liquibase | 数据库版本管理 |
| MyBatis-Plus | ORM框架（表关联使用XML映射） |
| Hutool | 工具库 |
| Knife4j | API文档 |
| Forest | HTTP客户端（第三方接口调用） |
| JJWT | Token生成与验证 |
| Redis | 缓存（可选） |

### 静态资源本地化

所有前端依赖已本地化存储，无需外部网络访问：

| 资源 | 路径 |
|------|------|
| jQuery | `/lib/jquery/jquery.min.js` |
| Bootstrap CSS | `/lib/bootstrap/css/bootstrap.min.css` |
| Bootstrap Icons | `/lib/bootstrap-icons/` |
| Font Awesome | `/lib/font-awesome/` |
| Chart.js | `/lib/chartjs/chart.min.js` |

---

## 💾 数据存储规范

> **重要**：所有日期字段统一使用字符串格式存储

| 字段类型 | 数据库类型 | 格式示例 |
|----------|------------|----------|
| 日期 | `VARCHAR(10)` | `2026-02-23` |
| 日期时间 | `VARCHAR(19)` | `2026-02-23 15:30:00` |

---

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.9+
- MySQL 8.0+

### 安装步骤

1. **克隆项目**

```bash
git clone <repository-url>
cd DiDaWeb
```

2. **创建数据库**

```sql
CREATE DATABASE dida_web CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **修改配置**

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dida_web?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password

jwt:
  secret: your-jwt-secret-key-must-be-at-least-256-bits-long
  expiration: 86400000

file:
  upload:
    path: ./uploads
    max-size: 5242880
```

4. **构建并运行**

```bash
mvn clean compile
mvn spring-boot:run
```

5. **访问应用**

- 登录页面：http://localhost:8080/login.html
- 应用首页：http://localhost:8080
- API文档：http://localhost:8080/doc.html

---

## 📦 部署说明

### 打包

```bash
mvn clean package -DskipTests
```

**打包输出结构**：
```
target/
├── dida-web-1.0.0.jar    # 应用主包（约1-2MB）
└── lib/                   # 依赖库目录（约50-80MB）
```

### 部署方式

#### 首次部署

上传所有文件：
```
dida-web-1.0.0.jar
lib/
start.bat (Windows)
start.sh (Linux)
```

#### 后续更新

只需上传小的jar文件（约1-2MB）

#### 运行方式

**Windows**:
```cmd
start.bat
```

**Linux**:
```bash
chmod +x start.sh
./start.sh
```

或手动运行：
```bash
java -Dloader.path=lib -jar dida-web-1.0.0.jar
```

---

## 📝 开发规范

### 代码规范

- 实体类使用 MyBatis-Plus 注解（`@TableName`, `@TableId`, `@TableField`）
- Service 继承 `ServiceImpl<Mapper, Entity>`
- Controller 使用 Swagger 注解（`@Tag`, `@Operation`）
- 表关联查询使用 XML 映射文件
- **日期字段统一使用String类型**，不使用LocalDate/LocalDateTime
- if语句必须使用大括号

### 提交规范

```
feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 重构
test: 测试相关
chore: 构建/工具相关
```

---

## 📚 相关文档

- [PROJECT.MD](./PROJECT.MD) - 详细的项目文档和开发指南
- [API文档](http://localhost:8080/doc.html) - 启动项目后访问

---

## 📄 版本历史

### v1.3.2 (2026-02-23)

- ✨ 新增：构建信息功能（打包记录Git提交信息、启动打印、API查询）
- ✨ 新增：习惯与专注联动（右键习惯开始专注、自动填充任务名称）
- ✨ 新增：专注页面显示任务名称
- ✨ 新增：打卡日历默认选中当天
- 🎨 优化：Maven打包配置（资源过滤、二进制文件排除）
- 🎨 优化：外部配置文件支持config目录
- 🐛 修复：主类名称错误问题

### v1.3.1 (2026-02-23)

- ✨ 新增：更新历史记录页面（changelog.html）
- ✨ 新增：用户反馈功能（feedback.html）
- ✨ 新增：版本历史管理API
- ✨ 新增：用户反馈管理API
- 🎨 优化：页面UI全面优化（统一风格、层次分明）
- 🎨 优化：添加过渡动画效果（丝滑流畅）
- 🎨 优化：交互反馈效果增强
- 🎨 优化：性能优化（GPU加速、减少重排）
- 🐛 修复：Auth.getAuthHeaders方法缺失问题
- 🐛 修复：版本历史API认证拦截问题

### v1.3 (2026-02-23)

- ✨ 新增：个人信息管理页面（profile.html）
- ✨ 新增：头像上传功能（支持本地上传和外部链接）
- ✨ 新增：密码修改功能
- ✨ 新增：网站favicon图标
- 🎨 优化：前端资源本地化（无需外部网络访问）
- 🎨 优化：Maven打包分离依赖（减少更新上传时间）
- 🎨 优化：导航栏头像支持显示自定义图片

### v1.2 (2026-02-23)

- ✨ 新增：打卡日志功能（支持按习惯/按日期查看）
- ✨ 新增：日历年份/月份快速切换功能
- ✨ 新增：中国节假日显示（2025-2027年）
- ✨ 新增：节假日管理API
- 🎨 优化：导出数据编码字段转换为人类可读格式
- 🎨 优化：Excel列宽自适应内容长度
- 🎨 优化：专注完成弹框添加取消按钮
- 🎨 优化：习惯卡片添加删除按钮
- 🐛 修复：打卡心情选择功能
- 🐛 修复：导出数据401认证错误
- ♻️ 重构：所有日期字段改为字符串格式存储

### v1.1 (2026-02-22)

- 🎉 初始版本发布
- 实现用户认证、任务管理、番茄专注、习惯打卡等核心功能

---

## 📞 联系方式

如有问题，请联系项目负责人或在项目仓库提交Issue。

---

<p align="center">
  Made with ❤️ by DiDaWeb Team
</p>
