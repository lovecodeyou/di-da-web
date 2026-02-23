# DiDaWeb 项目文档

> 仿滴答清单时间管理系统 - 开发者指南

---

## 一、项目概述

DiDaWeb 是一款仿照滴答清单UI风格和交互逻辑的时间管理应用，支持移动端和PC端自适应，帮助用户高效管理任务、培养习惯、提升专注力。

**特性**：用户需登录后使用，采用JWT无状态认证机制。

---

## 二、技术架构

### 2.1 后端技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| JDK | 17 | Java运行环境 |
| Spring Boot | 3.2.0 | 核心框架 |
| Maven | 3.9+ | 项目构建管理 |
| MySQL | 8.0+ | 关系型数据库 |
| MyBatis-Plus | 3.5.5 | ORM框架，单表操作 |
| Liquibase | 4.25.0 | 数据库版本管理 |
| Hutool | 5.8.25 | Java工具库 |
| Knife4j | 4.4.0 | API文档（Swagger增强） |
| Forest | 1.5.36 | HTTP客户端（第三方接口调用） |
| JJWT | 0.12.3 | JWT Token生成与验证 |
| Redis | - | 缓存（可选） |

### 2.2 前端技术栈

| 技术 | 说明 |
|------|------|
| HTML5 + CSS3 | 页面结构与样式 |
| JavaScript (ES6+) | 交互逻辑 |
| jQuery 3.7.0 | DOM操作与Ajax |
| Bootstrap 5.3.0 | 响应式UI框架 |
| Bootstrap Icons 1.11.0 | 图标库 |
| Font Awesome 6.4.0 | 图标库 |
| Chart.js | 数据可视化图表 |

### 2.3 静态资源本地化

所有前端依赖已本地化存储，无需外部网络访问：

| 资源 | 路径 |
|------|------|
| jQuery | `/lib/jquery/jquery.min.js` |
| Bootstrap CSS | `/lib/bootstrap/css/bootstrap.min.css` |
| Bootstrap Icons | `/lib/bootstrap-icons/` |
| Font Awesome | `/lib/font-awesome/` |
| Chart.js | `/lib/chartjs/chart.min.js` |

---

### 2.4 适配规范

#### 2.4.1 移动端（iOS/Android 主流机型）

- 覆盖机型：iPhone 12-15、华为 Mate 系列、小米旗舰机型
- 设计稿基准：750px / 375px（视觉稿 750px 按 2x 还原为 375px）
- rem/em 换算：1rem = 16px（根字号）；1em = 当前元素字号；750 设计稿按尺寸除以 2
- 适配断点：1024（平板/横屏）、768（大屏手机/小平板）、576（常规手机）、480（小屏手机）

#### 2.4.2 Web 端（响应式断点与容器宽度）

| 断点 | 布局尺寸 | 容器宽度 |
|------|----------|----------|
| 320px | 单列紧凑布局 | 视口宽度 - 24px |
| 768px | 单列/两列过渡 | 视口宽度 - 30px |
| 1024px | 多列布局 | 视口宽度 - 40px |
| 1200px | 标准桌面布局 | 1200px |
| 1920px | 大屏居中布局 | 1440px |

#### 2.4.3 PC 端（主流分辨率适配）

| 分辨率 | 页面适配尺寸 | 最小可视区域 | 边距规范（左右） |
|--------|--------------|--------------|------------------|
| 1366×768 | 内容区 1200px | ≥1024×768 | 约 83px |
| 1920×1080 | 内容区 1440px | ≥1024×768 | 240px |
| 2560×1440 | 内容区 1440px | ≥1024×768 | 560px |

---

## 三、项目结构

```
DiDaWeb/
├── pom.xml                              # Maven配置文件
├── README.MD                            # 项目需求说明
├── PROJECT.MD                           # 本文档
├── start.bat                            # Windows启动脚本
├── start.sh                             # Linux启动脚本
│
└── src/
    ├── main/
    │   ├── java/com/dida/
    │   │   ├── DiDaApplication.java     # Spring Boot启动类
    │   │   │
    │   │   ├── config/                  # 配置类
    │   │   │   ├── MybatisPlusConfig.java   # MyBatis-Plus配置
    │   │   │   ├── WebConfig.java           # Web跨域配置
    │   │   │   ├── InterceptorConfig.java   # 拦截器配置
    │   │   │   ├── AuthInterceptor.java     # 认证拦截器
    │   │   │   └── FileUploadConfig.java    # 文件上传配置
    │   │   │
    │   │   ├── entity/                  # 实体类（MyBatis-Plus注解）
    │   │   │   ├── User.java            # 用户实体
    │   │   │   ├── Task.java            # 任务实体
    │   │   │   ├── Habit.java           # 习惯实体
    │   │   │   ├── HabitCheckin.java    # 习惯打卡记录
    │   │   │   ├── HabitTemplate.java   # 习惯模板
    │   │   │   ├── PomodoroSession.java # 番茄专注记录
    │   │   │   ├── Reminder.java        # 提醒实体
    │   │   │   ├── Holiday.java         # 节假日实体
│   │   │   ├── UserStatistics.java  # 用户统计
│   │   │   ├── VersionHistory.java  # 版本历史实体
│   │   │   └── UserFeedback.java    # 用户反馈实体
│   │   │   └── BuildInfo.java        # 构建信息实体
    │   │   │
    │   │   ├── mapper/                  # MyBatis Mapper接口
    │   │   │   ├── UserMapper.java
    │   │   │   ├── TaskMapper.java
    │   │   │   ├── HabitMapper.java
    │   │   │   ├── HabitCheckinMapper.java
    │   │   │   ├── HabitTemplateMapper.java
    │   │   │   ├── PomodoroSessionMapper.java
    │   │   │   ├── ReminderMapper.java
    │   │   │   ├── HolidayMapper.java
│   │   │   ├── UserStatisticsMapper.java
│   │   │   ├── VersionHistoryMapper.java
│   │   │   ├── UserFeedbackMapper.java
│   │   │   └── StatisticsMapper.java # 复杂查询（XML映射）
    │   │   │
    │   │   ├── service/                 # 业务逻辑层
    │   │   │   ├── TaskService.java     # 任务管理
    │   │   │   ├── HabitService.java    # 习惯打卡
    │   │   │   ├── PomodoroService.java # 番茄专注
    │   │   │   ├── ReminderService.java # 提醒系统
    │   │   │   ├── HolidayService.java  # 节假日管理
│   │   │   ├── StatisticsService.java   # 数据统计
│   │   │   ├── ExportService.java   # 数据导出
│   │   │   ├── VersionHistoryService.java # 版本历史服务
│   │   │   └── UserFeedbackService.java   # 用户反馈服务
│   │   │   └── BuildInfoService.java      # 构建信息服务
    │   │   │
    │   │   ├── controller/              # 控制器层（REST API）
    │   │   │   ├── UserController.java      # 用户管理API
    │   │   │   ├── TaskController.java      # 任务管理API
    │   │   │   ├── HabitController.java     # 习惯打卡API
    │   │   │   ├── PomodoroController.java  # 番茄专注API
    │   │   │   ├── ReminderController.java  # 提醒管理API
    │   │   │   ├── HolidayController.java   # 节假日API
    │   │   │   ├── StatisticsController.java    # 数据统计API
│   │   │   ├── ExportController.java    # 数据导出API
│   │   │   ├── FileUploadController.java    # 文件上传API
│   │   │   ├── VersionHistoryController.java # 版本历史API
│   │   │   ├── UserFeedbackController.java   # 用户反馈API
│   │   │   └── BuildInfoController.java      # 构建信息API
    │   │   │
    │   │   ├── util/                    # 工具类
    │   │   │   └── JwtUtil.java         # JWT工具类
    │   │   │
    │   │   └── client/                  # 第三方接口客户端
    │   │       └── WeChatApiClient.java # 微信API客户端（Forest）
    │   │
    │   └── resources/
    │       ├── application.yml          # 应用配置
    │       │
    │       ├── mapper/                  # MyBatis XML映射文件
    │       │   └── StatisticsMapper.xml # 复杂查询SQL
    │       │
    │       ├── db/changelog/            # Liquibase数据库迁移
    │       │   ├── db.changelog-master.xml
    │       │   ├── changes/
    │       │   │   ├── 001-initial-schema.xml  # 初始化表结构
    │       │   │   ├── 002-add-habit-templates.xml
    │       │   │   ├── 006-change-date-to-string.xml  # 日期字段改为字符串
    │       │   │   └── 008-add-holiday-table.xml       # 节假日表
    │       │   └── data/
    │       │       └── habit_templates.csv     # 习惯模板数据
    │       │
    │       └── static/                  # 前端静态资源
    │           ├── favicon.svg          # 网站图标
    │           ├── login.html           # 登录/注册页面
    │           ├── index.html           # 任务管理主页
    │           ├── pomodoro.html        # 番茄专注页
    │           ├── habits.html          # 习惯打卡页
    │           ├── statistics.html      # 数据统计页
    │           ├── reminders.html       # 提醒管理页
│           ├── profile.html         # 个人信息页
│           ├── changelog.html       # 更新历史页
│           ├── feedback.html        # 用户反馈页
│           ├── css/
    │           │   └── style.css        # 全局样式
    │           ├── js/
    │           │   └── app.js           # 通用脚本（含认证逻辑）
    │           └── lib/                 # 本地化依赖库
    │               ├── jquery/
    │               ├── bootstrap/
    │               ├── bootstrap-icons/
    │               ├── font-awesome/
    │               └── chartjs/
    │
    └── test/
        └── resources/
            └── application-test.yml     # 测试环境配置
```

---

## 四、功能模块详解

### 4.1 用户认证模块

#### 4.1.1 登录功能（login.html）
- **功能**：用户登录、用户注册
- **特性**：
  - 用户名密码登录
  - "记住我"功能
  - 用户注册（用户名、密码、昵称）
  - 密码MD5加密存储（⚠️ 建议升级为BCrypt）
  - 登录后自动跳转首页
  - **新增国际化支持**：中英文切换，语言持久化
  - **安全增强**：用户名格式验证（3-20位字母数字下划线）、密码长度验证（至少6位）、登录失败次数限制（5次失败锁定10分钟）
- **API端点**：
  - `POST /api/users/login` - 用户登录
  - `POST /api/users/register` - 用户注册

#### 4.1.2 个人信息管理（profile.html）
- **功能**：个人信息修改、头像管理、密码修改
- **特性**：
  - 头像上传（支持本地上传图片）
  - 头像外部链接（支持输入外部图片URL）
  - 昵称、邮箱、手机号修改
  - 密码修改（需验证原密码）
  - 导航栏头像实时更新
- **API端点**：
  - `GET /api/users/me` - 获取当前用户信息
  - `PUT /api/users/{id}` - 更新用户信息
  - `PUT /api/users/{id}/password` - 修改密码
  - `POST /api/upload/avatar` - 上传头像

#### 4.1.3 JWT认证机制
- **Token生成**：登录成功后生成JWT Token
- **Token存储**：前端存储于localStorage
- **Token验证**：每次API请求携带Authorization头
- **Token过期**：默认24小时
- **拦截配置**：
  - 拦截路径：`/api/**`
  - 放行路径：`/api/users/login`, `/api/users/register`

### 4.2 效率工具模块

#### 4.2.1 任务管理（index.html）
- **功能**：创建、编辑、删除、完成任务
- **特性**：
  - 优先级设置（高/中/低）
  - 截止日期设置
  - 任务分类/标签
  - 任务搜索与筛选
  - 任务拖拽排序
  - **新增国际化支持**：界面中英文切换
  - **安全增强**：完整的用户权限验证、数据验证（标题非空、长度限制100字符，描述长度限制1000字符）
- **API端点**：`/api/tasks/*`

#### 4.2.2 番茄专注（pomodoro.html）
- **功能**：25分钟专注 + 5分钟休息循环
- **特性**：
  - 专注时长统计
  - 白噪音播放（滴答声）
  - 专注完成弹框支持取消操作
  - 专注记录历史
  - 与任务关联
- **API端点**：`/api/pomodoro/*`

#### 4.2.3 习惯打卡（habits.html）
- **功能**：习惯养成与每日打卡
- **特性**：
  - 60+预设习惯模板
  - 自定义打卡规则
  - 习惯删除功能
  - 打卡日历展示
  - 年份/月份快速切换（选择框）
  - 中国节假日显示（2025-2027年数据）
  - 连续打卡天数统计
  - 打卡心情记录（很棒/还行/一般/累了）
  - 打卡日志功能：
    - 选中习惯：显示该习惯的打卡历史
    - 点击日期：显示该日期所有打卡记录
  - 打卡事件数显示
  - 鼠标悬浮显示打卡细节
- **API端点**：`/api/habits/*`

#### 4.2.4 数据统计（statistics.html）
- **功能**：多维度数据可视化分析
- **特性**：
  - 任务完成率趋势
  - 专注时长统计
  - 习惯打卡趋势图
  - 周/月/年度报告
- **API端点**：`/api/statistics/*`

### 4.3 提醒系统模块

#### 4.3.1 时间提醒
- 单次/多次提醒
- 提前提醒（5分钟/1小时/1天）
- 持续提醒（响铃至处理）

#### 4.3.2 特殊提醒
- 微信提醒（需绑定）
- 艾宾浩斯记忆曲线提醒

### 4.4 节假日管理模块

#### 4.4.1 节假日数据
- 中国法定节假日（2025-2027年）
- 包含元旦、春节、清明、劳动节、端午、中秋、国庆
- 支持后端快速更新

#### 4.4.2 节假日API
- **API端点**：`/api/holidays/*`
- `GET /api/holidays/year/{year}` - 按年份获取节假日
- `GET /api/holidays/range?startDate=&endDate=` - 按日期范围获取

### 4.5 数据导出模块

#### 4.5.1 导出功能
- 习惯数据导出
- 打卡记录导出
- 专注记录导出
- 任务数据导出
- 格式：Excel (.xlsx)

#### 4.5.2 导出特性
- **人类可读格式**：
  - 频率类型：daily → 每天，weekly → 每周
  - 心情：great → 😊 很棒，good → 🙂 还行
  - 专注类型：focus → 专注，short_break → 短休息
  - 任务优先级：1 → 高，2 → 中，3 → 低
  - 任务状态：pending → 待办，completed → 已完成
- **Excel列宽自适应**：根据内容最大长度自动调整
- **JWT认证支持**：使用XMLHttpRequest携带Token下载

### 4.6 文件上传模块

#### 4.6.1 上传功能
- 头像上传（支持 JPG、PNG、GIF、WEBP 格式）
- 通用文件上传
- 文件大小限制：5MB

#### 4.6.2 存储配置
- 默认存储路径：`./uploads/`
- 头像存储：`./uploads/avatars/`
- 文件存储：`./uploads/files/`
- 可通过 `file.upload.path` 配置修改

### 4.7 更新历史模块

#### 4.7.1 版本历史功能
- 时间线样式展示版本更新记录
- 最新版本高亮显示
- 支持新增/修复/优化/重构等类型标识
- 动画过渡效果

#### 4.7.2 版本历史API
- **API端点**：`/api/versions/*`
- `GET /api/versions` - 获取所有版本历史
- `GET /api/versions/{id}` - 获取指定版本详情
- 无需认证，公开访问

### 4.8 用户反馈模块

#### 4.8.1 反馈功能
- 支持四种反馈类型：Bug反馈、功能建议、使用问题、其他
- 支持优先级设置（一般/重要/紧急）
- 支持联系方式填写
- 显示反馈状态（待处理/已回复）
- 支持官方回复展示

#### 4.8.2 反馈API
- **API端点**：`/api/feedback/*`
- `GET /api/feedback/my` - 获取当前用户的反馈列表
- `GET /api/feedback/my/page` - 分页获取当前用户的反馈
- `POST /api/feedback` - 提交反馈
- `GET /api/feedback/{id}` - 获取反馈详情
- 需要认证访问

### 4.9 构建信息模块

#### 4.9.1 构建信息功能
- 打包时自动记录Git提交信息（分支、提交ID、作者、时间、消息）
- 记录构建环境信息（主机名、IP、操作系统、用户）
- 启动时在控制台打印完整构建信息
- 提供外部API查询构建信息

#### 4.9.2 构建信息API
- **API端点**：`/api/build/*`
- `GET /api/build/info` - 获取构建信息（对象格式）
- `GET /api/build/info/map` - 获取构建信息（Map格式）
- 无需认证，公开访问

### 4.10 习惯与专注联动模块

#### 4.10.1 联动功能
- 习惯卡片支持右键菜单
- 右键菜单选项：开始专注、编辑习惯、删除习惯
- 点击"开始专注"跳转专注页面，自动填充任务名称
- 用户可确认或修改专注时长后开始

#### 4.10.2 专注页面增强
- 专注时显示任务名称
- 支持从URL参数获取习惯ID和名称
- 打卡日历默认选中当天

---

## 五、数据库设计

### 5.1 核心数据表

| 表名 | 说明 |
|------|------|
| `user` | 用户信息 |
| `task` | 任务记录 |
| `habit` | 习惯定义 |
| `habit_checkin` | 打卡记录 |
| `habit_template` | 习惯模板 |
| `pomodoro_session` | 专注记录 |
| `reminder` | 提醒配置 |
| `holiday` | 节假日信息 |
| `user_statistics` | 用户统计汇总 |
| `version_history` | 版本历史记录 |
| `user_feedback` | 用户反馈 |

### 5.2 数据存储规范

**重要**：所有日期字段统一使用字符串格式存储

| 字段类型 | 数据库类型 | 格式示例 |
|----------|------------|----------|
| 日期 | VARCHAR(10) | 2026-02-23 |
| 日期时间 | VARCHAR(19) | 2026-02-23 15:30:00 |

### 5.3 数据库版本管理

项目使用 **Liquibase** 管理数据库变更：

```
src/main/resources/db/changelog/
├── db.changelog-master.xml      # 主配置文件
└── changes/
    ├── 001-initial-schema.xml   # 初始化表结构
    ├── 002-add-habit-templates.xml
    ├── 006-change-date-to-string.xml  # 日期字段改为字符串
    └── 008-add-holiday-table.xml       # 节假日表
```

**新增数据库变更步骤**：
1. 在 `changes/` 目录创建新的XML文件
2. 在 `db.changelog-master.xml` 中引入
3. 启动项目，Liquibase自动执行变更

---

## 六、开发指南

### 6.1 环境要求

- JDK 17+
- Maven 3.9+
- MySQL 8.0+
- Redis（可选）

### 6.2 本地开发环境搭建

#### Step 1: 克隆项目
```bash
git clone <repository-url>
cd DiDaWeb
```

#### Step 2: 创建数据库
```sql
CREATE DATABASE dida_web CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### Step 3: 修改配置
编辑 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dida_web?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password

  # Redis配置（可选）
  data:
    redis:
      host: localhost
      port: 6379
      password:

# JWT配置
jwt:
  secret: your-jwt-secret-key-must-be-at-least-256-bits-long
  expiration: 86400000  # 24小时

# 文件上传配置
file:
  upload:
    path: ./uploads
    max-size: 5242880  # 5MB
```

#### Step 4: 构建并运行
```bash
# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

#### Step 5: 访问应用
- 登录页面：http://localhost:9090/login.html
- 应用首页：http://localhost:9090（会自动跳转登录页）
- API文档：http://localhost:9090/doc.html

### 6.3 开发规范

#### 代码规范
- 实体类使用 MyBatis-Plus 注解（`@TableName`, `@TableId`, `@TableField`）
- Service 继承 `ServiceImpl<Mapper, Entity>`
- Controller 使用 Swagger 注解（`@Tag`, `@Operation`）
- 表关联查询使用 XML 映射文件
- 需要认证的API通过 `@RequestAttribute` 获取userId
- **日期字段统一使用String类型**，不使用LocalDate/LocalDateTime
- if语句必须使用大括号

#### 分支管理
- `main` - 生产环境分支
- `develop` - 开发分支
- `feature/*` - 功能开发分支
- `hotfix/*` - 紧急修复分支

#### 提交规范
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

## 七、部署指南

### 7.1 打包

```bash
mvn clean package -DskipTests
```

**打包输出结构**：
```
target/
├── dida-web-1.0.0.jar    # 应用主包（约1-2MB）
└── lib/                   # 依赖库目录（约50-80MB）
```

### 7.2 部署方式

#### 方式一：分离部署（推荐）

**首次部署**：上传所有文件
```
dida-web-1.0.0.jar
lib/
start.bat (Windows)
start.sh (Linux)
```

**后续更新**：只需上传小的jar文件（约1-2MB）

**运行方式**：

Windows:
```cmd
start.bat
```

Linux:
```bash
chmod +x start.sh
./start.sh
```

或手动运行：
```bash
java -Dloader.path=lib -jar dida-web-1.0.0.jar
```

#### 方式二：Docker部署
```bash
# 构建镜像
docker build -t dida-web:latest .

# 运行容器
docker run -d -p 9090:9090 --name dida-web \
  -e MYSQL_HOST=host.docker.internal \
  -e MYSQL_PASSWORD=your_password \
  dida-web:latest
```

### 7.3 生产环境配置

建议配置环境变量：
```bash
# 数据库
export MYSQL_URL=jdbc:mysql://prod-db:3306/dida_web
export MYSQL_USERNAME=dida_user
export MYSQL_PASSWORD=secure_password

# Redis
export REDIS_HOST=prod-redis
export REDIS_PASSWORD=redis_password

# JWT
export JWT_SECRET=your-production-jwt-secret-key
export JWT_EXPIRATION=86400000

# 文件上传
export FILE_UPLOAD_PATH=/data/uploads
```

---

## 八、API文档

启动项目后访问 Swagger文档：http://localhost:9090/doc.html

### 主要API端点

| 模块 | 端点前缀 | 说明 | 认证要求 |
|------|----------|------|----------|
| 用户 | `/api/users` | 用户注册、登录、信息管理 | 登录/注册无需认证 |
| 文件上传 | `/api/upload` | 头像、文件上传 | ✅ 需要认证 |
| 任务 | `/api/tasks` | 任务CRUD操作 | ✅ 需要认证 |
| 习惯 | `/api/habits` | 习惯管理与打卡 | ✅ 需要认证 |
| 专注 | `/api/pomodoro` | 番茄专注记录 | ✅ 需要认证 |
| 提醒 | `/api/reminders` | 提醒配置管理 | ✅ 需要认证 |
| 节假日 | `/api/holidays` | 节假日信息查询 | ✅ 需要认证 |
| 统计 | `/api/statistics` | 数据统计分析 | ✅ 需要认证 |
| 导出 | `/api/export` | 数据导出Excel | ✅ 需要认证 |
| 版本历史 | `/api/versions` | 版本更新记录 | ❌ 无需认证 |
| 用户反馈 | `/api/feedback` | 用户问题反馈 | ✅ 需要认证 |
| 构建信息 | `/api/build` | 构建信息查询 | ❌ 无需认证 |

### 认证接口详情

```
POST /api/users/register
请求体：{ "username": "user", "password": "123456", "nickname": "用户昵称" }
响应：{ "user": {...}, "token": "jwt-token-string" }

POST /api/users/login
请求体：{ "username": "user", "password": "123456" }
响应：{ "user": {...}, "token": "jwt-token-string" }

GET /api/users/me
请求头：Authorization: Bearer <token>
响应：{ "id": 1, "username": "user", "nickname": "用户昵称", ... }

PUT /api/users/{id}
请求头：Authorization: Bearer <token>
请求体：{ "nickname": "新昵称", "avatar": "/uploads/avatars/xxx.jpg", ... }
响应：{ "id": 1, ... }

POST /api/upload/avatar
请求头：Authorization: Bearer <token>
请求体：multipart/form-data (file字段)
响应：{ "url": "/uploads/avatars/xxx.jpg", "message": "上传成功" }
```

---

## 九、测试

### 9.1 单元测试
```bash
mvn test
```

### 9.2 集成测试
```bash
mvn verify
```

---

## 十、常见问题

### Q1: 数据库连接失败
- 检查MySQL服务是否启动
- 确认数据库用户名密码正确
- 检查数据库是否已创建

### Q2: Liquibase执行报错
- 确认数据库用户有DDL权限
- 检查 `DATABASECHANGELOG` 表是否存在冲突记录

### Q3: 接口文档无法访问
- 确认Knife4j依赖已正确引入
- 检查 `spring.mvc.pathmatch.matching-strategy` 配置

### Q4: 登录后API返回401
- 检查Token是否正确存储于localStorage
- 确认请求头中包含 `Authorization: Bearer <token>`
- Token可能已过期，需要重新登录

### Q5: JWT Token验证失败
- 检查 `jwt.secret` 配置是否正确
- 确保secret长度至少256位
- 生产环境务必修改默认secret

### Q6: 导出数据返回401错误
- 使用XMLHttpRequest代替window.open
- 确保请求头中包含Authorization

### Q7: 文件上传失败
- 检查上传目录是否有写入权限
- 确认文件大小不超过限制（默认5MB）
- 检查文件类型是否支持

---

### 十一、更新日志

### v1.4.1 (2026-02-23)
- 🎵 **白噪音修复**：重构白噪音播放逻辑，不同类型现在有独特音效
  - 雨声：带通滤波器模拟雨滴声
  - 森林：沙沙声 + 鸟鸣效果
  - 海浪：低通滤波 + 振幅调制
  - 篝火：噼啪声效果
  - 咖啡厅：人群嘈杂声 + 杯子碰撞声
- 🔊 **白噪音试听**：新增试听按钮，选择前可预听效果
- ✨ **专注完成弹框优化**：重新设计弹框UI，更加精致美观
- 🎯 **专注完成选择**：完成后支持用户选择休息或继续专注
- 📝 **数据库注释**：业务库表/字段添加注释，实体类添加完整JavaDoc
- 🌐 **国际化修复**：修复以下页面的国际化遗漏
  - 统计页面导航菜单
  - 提醒页面（艾宾浩斯区域、筛选标签、表单标签）
  - 习惯页面打卡日志
  - 更新历史页面标题
  - 反馈页面完整国际化

### v1.4.0 (2026-02-23)
- ✨ 新增：**国际化支持**（i18n模块）
  - 支持中文/英文双语切换
  - 语言设置持久化存储
  - 所有页面添加语言切换按钮
  - 翻译覆盖：登录、任务、习惯、番茄钟、统计、提醒、个人信息等模块
- 🔒 新增：**安全增强功能**
  - 用户名格式验证（3-20位字母数字下划线）
  - 密码强度验证（至少6位）
  - 登录失败次数限制（5次失败锁定10分钟）
  - 任务CRUD操作添加完整权限验证
  - 数据字段长度验证和安全控制
- 🎨 优化：登录页面添加语言切换器
- 🎨 优化：统一各页面导航栏国际化支持

### v1.3.2 (2026-02-23)
- 新增：构建信息功能（打包记录Git提交信息、启动打印、API查询）
- 新增：习惯与专注联动（右键习惯开始专注、自动填充任务名称）
- 新增：专注页面显示任务名称
- 新增：打卡日历默认选中当天
- 优化：Maven打包配置（资源过滤、二进制文件排除）
- 优化：外部配置文件支持config目录
- 修复：主类名称错误问题

### v1.3.1 (2026-02-23)
- 新增：更新历史记录页面（changelog.html）
- 新增：用户反馈功能（feedback.html）
- 新增：版本历史管理API
- 新增：用户反馈管理API
- 优化：页面UI全面优化（统一风格、层次分明）
- 优化：添加过渡动画效果（丝滑流畅）
- 优化：交互反馈效果增强
- 优化：性能优化（GPU加速、减少重排）
- 修复：Auth.getAuthHeaders方法缺失问题
- 修复：版本历史API认证拦截问题

### v1.3 (2026-02-23)
- 新增：个人信息管理页面（profile.html）
- 新增：头像上传功能（支持本地上传和外部链接）
- 新增：密码修改功能
- 新增：网站favicon图标
- 优化：前端资源本地化（无需外部网络访问）
- 优化：Maven打包分离依赖（减少更新上传时间）
- 优化：导航栏头像支持显示自定义图片

### v1.2 (2026-02-23)
- 新增：打卡日志功能（支持按习惯/按日期查看）
- 新增：日历年份/月份快速切换功能
- 新增：中国节假日显示（2025-2027年）
- 新增：节假日管理API
- 优化：导出数据编码字段转换为人类可读格式
- 优化：Excel列宽自适应内容长度
- 优化：专注完成弹框添加取消按钮
- 优化：习惯卡片添加删除按钮
- 修复：打卡心情选择功能
- 修复：导出数据401认证错误
- 重构：所有日期字段改为字符串格式存储

### v1.1 (2026-02-22)
- 初始版本发布
- 实现用户认证、任务管理、番茄专注、习惯打卡等核心功能

---

## 十二、联系方式

如有问题，请联系项目负责人或在项目仓库提交Issue。

---

**文档版本**：v1.4.1
**最后更新**：2026-02-23
