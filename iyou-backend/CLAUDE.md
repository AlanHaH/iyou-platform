# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 构建与运行

```bash
mvn spring-boot:run          # 启动应用（端口 8080）
mvn clean package            # 构建 JAR 包到 target/ 目录
mvn test                     # 运行测试（暂无测试）
```

Java 1.8，Spring Boot 2.7.18，Maven。使用 Lombok（`@Data`、`@Entity` 等）。

## 架构

标准 Spring Boot 分层架构 — `com.iyou.backend`：

- **`entity/`** — JPA 实体，映射 MySQL 表。`Game`、`News`、`User`、`Guide`，其中 `Guide` 通过 `@ManyToOne` 关联 `Game`。
- **`repository/`** — Spring Data JPA 接口。`NewsRepository` 含 `incrementViews()` 更新方法；`GuideRepository` 含按 gameId 和按时间排序查询。
- **`service/`** — 业务逻辑层，使用 `@Service` + `@Transactional`。阅读量自增方法用 `@Transactional` 确保一致性。
- **`controller/`** — `@RestController` 类，均启用 `@CrossOrigin(origins = "*")`：
  - `GameController` — `/api/games` 完整 CRUD
  - `NewsController` — `/api/news` 完整 CRUD + `/api/news/headlines` + `/api/news/hot`；GET /{id} 时自增阅读量
  - `GuideController` — `/api/guides` 完整 CRUD + `/api/guides/latest`；支持 `?gameId=` 参数按游戏筛选
  - `AuthController` — `POST /api/auth/login`（验证密码返回 JWT）、`POST /api/auth/register`（BCrypt 加密存储）
- **`dto/`** — `LoginRequest`、`RegisterRequest`、`JwtResponse`（均为 Lombok `@Data` POJO）
- **`security/`** — JWT 认证体系：
  - `JwtTokenProvider` — 读取 `jwt.secret`/`jwt.expiration` 生成与验证 HS256 JWT
  - `JwtAuthenticationFilter` — 继承 `OncePerRequestFilter`，从 Authorization header 提取 token 设置 SecurityContext
  - `SecurityConfig` — 继承 `WebSecurityConfigurerAdapter`，放行所有 GET 请求，POST/PUT/DELETE 需认证；提供 `BCryptPasswordEncoder` Bean

## 数据库

MySQL 8（`iyou_db`）。完整建表语句与种子数据在 `iyou_db_init.sql` 中。表结构：`users`（含 role 字段）、`games`、`news`、`guides`（`guides.game_id` FK → `games.id`，CASCADE 删除）。种子数据：admin 用户（BCrypt 加密密码 "123456"）、2 个游戏、2 条新闻、2 条攻略。

`application.properties` 中 `spring.jpa.hibernate.ddl-auto=update` — Hibernate 自动同步实体变更。数据库连接：`localhost:3306/iyou_db`，用户名 `root` / 密码 `123456`。

## 权限策略

- `SecurityConfig` 中 GET `/api/**` 全部放行
- POST/PUT/DELETE 需携带有效 JWT（`Authorization: Bearer <token>`）
- 认证通过 `POST /api/auth/login` 获取 token，admin 用户默认密码 123456
- 注册接口 `/api/auth/register` 同样放行

## 待完善项

- 无单元测试
- 当前缺少评论（comments）和收藏（favorites）实体与 API
- 图片上传功能未实现（当前使用 URL 字段存储图片路径）
