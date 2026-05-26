# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

"爱游平台" — 游戏资讯、攻略与展示平台，采用前后端分离架构。前端为纯静态页面（HTML/CSS/JS + Bootstrap 4.6/jQuery + axios），后端为 Spring Boot 2.7.18 + Spring Security + JWT，数据库 MySQL 8。

## 构建与运行

```bash
# 后端
cd iyou-backend
mvn spring-boot:run          # 启动 API 服务，端口 8080
mvn clean package            # 打包 JAR

# 前端（无构建过程，直接用浏览器或 Live Server 打开）
# 入口页面: index/index.html
# 后台管理: admin/login.html（先用 admin/123456 登录，需数据库已初始化）
```

前端是纯静态文件，无需构建。后端 API 运行在 `localhost:8080`。所有 API 调用通过 `js/api.js` 统一配置。

## 架构

### 前端 (`/` 根目录各文件夹)

- **`index/`** — 首页（轮播图、游戏展示、新闻、攻略入口），数据从 API 动态加载
- **`games/`** — 游戏列表页；`games/introduction/detail.html?id=X` 为动态游戏详情页（替代了原来的 8 个静态 introduction1-8.html）
- **`news/`** — 新闻列表页；`news/detail.html?id=X` 为动态新闻详情页（替代了原来的 5 个静态新闻页）
- **`guides/`** — 攻略总目录；`guides/detail.html?id=X` 为动态攻略详情页（替代了原来的 list1/2/3 目录下所有静态页）
- **`contact/`** — 联系我们页面（静态，无需后端数据）
- **`admin/`** — 后台管理系统（Vue 2 + Element UI）：`login.html` 为登录页，`index.html` 为游戏/新闻/攻略 CRUD 管理面板
- **`auth/`** — 用户登录/注册页面
- **`js/`** — 公共 JS 工具：`api.js`（axios 配置 + API 封装）、`auth.js`（JWT 状态管理）
- **`images/`** — 所有静态图片资源
- **`bootstrap-4.6.0-dist/`** — Bootstrap 4.6 + jQuery 3.5.1 + Popper.js
- **`scroll.js`** — 公共滚动行为（导航栏变化、滚动动画、回到顶部/底部）

旧的静态详情页（introduction1-8.html、news1-5.html、list1/2/3/）保留作为参考，但主要导航已指向新的动态详情页。

### 后端 (`iyou-backend/`)

完整的 Spring Boot 分层架构，包路径 `com.iyou.backend`：

- **`entity/`** — JPA 实体：`Game`、`News`、`User`、`Guide`（全部使用 Lombok `@Data`）
- **`repository/`** — Spring Data JPA 接口，含自定义查询方法
- **`service/`** — 业务逻辑层（`GameService`、`NewsService`、`GuideService`、`UserService`），使用 `@Service` + `@Transactional`
- **`controller/`** — REST 控制器：
  - `GameController` — `/api/games` 完整 CRUD
  - `NewsController` — `/api/news` 完整 CRUD + `/api/news/headlines` + `/api/news/hot`，GET /{id} 自动增加阅读量
  - `GuideController` — `/api/guides` 完整 CRUD + `/api/guides/latest`，按 gameId 查询
  - `AuthController` — `POST /api/auth/login` + `POST /api/auth/register`
- **`dto/`** — 数据传输对象：`LoginRequest`、`RegisterRequest`、`JwtResponse`
- **`security/`** — JWT 认证：`JwtTokenProvider`（生成/验证 token）、`JwtAuthenticationFilter`（请求拦截）、`SecurityConfig`（GET 放行，POST/PUT/DELETE 需认证）

详细信息见 [iyou-backend/CLAUDE.md](iyou-backend/CLAUDE.md)。

### 数据库

数据库名称 `iyou_db`，完整建表与种子数据见 `iyou-backend/iyou_db_init.sql`。表：`users`、`games`、`news`、`guides`（guides.game_id FK 关联 games.id，CASCADE 删除）。种子数据包含 admin 用户（密码 123456）、2 个游戏、2 条新闻、2 条攻略。`application.properties` 中 `ddl-auto=update`。

## 权限策略

- GET 请求全部公开（游客可浏览）
- POST/PUT/DELETE 需要 JWT 认证（Bearer token）
- 管理后台先登录获取 token，后续请求自动携带
- 普通用户注册/登录后可获取 token（目前仅用于认证标识，暂无用户个性化功能）

## 注意事项

- 前端必须通过 HTTP 服务访问（Live Server 或 http-server），直接双击 HTML 文件时 axios 无法发起请求
- 后端必须先启动，前端页面才能正常加载数据
- 无单元测试
