# 爱游平台 (iYou Game Platform)

游戏资讯、攻略与展示平台，采用前后端分离架构。

## 技术栈

- **前端**：HTML/CSS/JS + Bootstrap 4.6 + jQuery + axios（纯静态，无需构建）
- **后端**：Spring Boot 2.7.18 + Spring Security + JWT + MySQL 8
- **后台管理**：Vue 2 + Element UI

## 项目结构

```
├── index/                  # 首页（轮播图、游戏展示、新闻、攻略入口）
├── games/                  # 游戏列表 + 详情页
├── news/                   # 新闻列表 + 详情页
├── guides/                 # 攻略目录 + 详情页
├── contact/                # 联系我们
├── auth/                   # 用户登录/注册
├── admin/                  # 后台管理系统
├── js/                     # 公共 JS（api.js, auth.js）
├── images/                 # 静态图片资源
├── iyou-backend/           # Spring Boot 后端
│   └── iyou_db_init.sql    # 数据库建表 + 种子数据
└── bootstrap-4.6.0-dist/   # Bootstrap 4.6 + jQuery
```

## 快速开始

### 1. 数据库

安装 MySQL 8，执行初始化脚本：

```bash
mysql -u root -p < iyou-backend/iyou_db_init.sql
```

默认创建 `iyou_db` 数据库，包含种子数据：
- 管理员：`admin` / `123456`
- 2 个游戏、2 条新闻、2 条攻略

### 2. 后端

修改 `iyou-backend/src/main/resources/application.properties` 中的数据库连接信息：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/iyou_db?...（按需修改时区）
spring.datasource.username=root
spring.datasource.password=你的MySQL密码
jwt.secret=你的JWT密钥
```

启动后端：

```bash
cd iyou-backend
mvn spring-boot:run
```

API 运行在 `http://localhost:8080`。

### 3. 前端

用 VS Code Live Server 或其他 HTTP 服务打开前端页面，入口为 `index/index.html`。

> 注意：必须通过 HTTP 访问（Live Server 或 http-server），直接双击 HTML 文件时 axios 无法发起请求。

### 4. 后台管理

访问 `admin/login.html`，使用 `admin` / `123456` 登录，进入后可管理游戏、新闻、攻略数据。

## API 概览

| 路径 | 方法 | 说明 | 认证 |
|------|------|------|------|
| `/api/auth/login` | POST | 用户登录，返回 JWT | 否 |
| `/api/auth/register` | POST | 用户注册 | 否 |
| `/api/games` | GET/POST/PUT/DELETE | 游戏 CRUD | 写操作需认证 |
| `/api/news` | GET/POST/PUT/DELETE | 新闻 CRUD | 写操作需认证 |
| `/api/news/headlines` | GET | 轮播头条 | 否 |
| `/api/news/hot` | GET | 热门排行 | 否 |
| `/api/guides` | GET/POST/PUT/DELETE | 攻略 CRUD | 写操作需认证 |
| `/api/guides/latest` | GET | 最新攻略 | 否 |

认证方式：请求头携带 `Authorization: Bearer <token>`。
