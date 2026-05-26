# 爱游平台后端开发需求与设计文档

## 一、 项目背景与目标

“爱游平台”目前是一个基于纯前端技术（HTML/CSS/JS）实现的游戏资讯、攻略与展示平台。为了让平台具备动态数据管理、用户交互和后台管理能力，现需要为其开发配套的后端服务。

引入后端的目的包括：
1. **动态内容管理**：游戏列表、新闻资讯、游戏攻略能够通过后台动态发布和修改，不再硬编码在 HTML 文件中。
2. **用户系统**：支持用户注册、登录、评论和收藏功能，增强平台互动性。
3. **数据持久化**：所有平台数据持久化存储到数据库中。

---

## 二、 核心功能需求

基于当前前端页面的结构，后端需要支持以下核心业务模块：

### 1. 游戏展示模块 (Games)
- 游戏基本信息管理（名称、开发商、发行商、发售日期、配置要求等）。
- 游戏封面、轮播图和截图的存储与管理。
- 游戏分类与标签管理。

### 2. 游戏攻略模块 (Guides)
- 针对特定游戏发布分章节的图文攻略。
- 攻略内容的富文本存储。
- 攻略的阅读量统计。

### 3. 新闻资讯模块 (News)
- 新闻的发布、修改、删除和分页查询。
- 新闻轮播头条的设置。
- 热门新闻的点击量统计与排行。

### 4. 用户与互动模块 (User & Interaction)
- 用户注册与登录（支持 JWT 或 Session 认证）。
- 用户对游戏或新闻的评论功能。
- 用户收藏喜爱的游戏或攻略。

---

## 三、 技术选型建议

考虑到这是一个毕业设计项目，推荐使用以下主流且易于上手的技术栈：

### 方案 A：Node.js 栈 (全栈友好)
- **后端框架**：Express.js 或 NestJS
- **数据库**：MySQL 或 MongoDB
- **ORM/ODM**：Sequelize / Prisma (MySQL) 或 Mongoose (MongoDB)
- **优点**：前后端统一语言，学习成本低，非常适合毕设。

### 方案 B：Java 栈 (企业级标准)
- **后端框架**：Spring Boot (Spring MVC + Spring Data JPA / MyBatis)
- **数据库**：MySQL
- **优点**：国内企业使用最广泛，文档丰富，毕设答辩认可度高。

### 方案 C：Python 栈 (快速开发)
- **后端框架**：Django 或 FastAPI
- **数据库**：MySQL 或 PostgreSQL
- **优点**：代码简洁，开发速度极快。

*建议：如果是为了快速出成果，推荐 **方案A (Node.js + Express + MySQL)**。*

---

## 四、 数据库设计 (以关系型数据库 MySQL 为例)

### 1. 用户表 (`users`)
| 字段名 | 类型 | 描述 |
|---|---|---|
| `id` | INT (PK) | 用户ID |
| `username` | VARCHAR(50) | 用户名 |
| `password` | VARCHAR(255) | 密码（哈希加密） |
| `email` | VARCHAR(100) | 邮箱 |
| `avatar` | VARCHAR(255) | 头像URL |
| `created_at` | DATETIME | 注册时间 |

### 2. 游戏表 (`games`)
| 字段名 | 类型 | 描述 |
|---|---|---|
| `id` | INT (PK) | 游戏ID |
| `title` | VARCHAR(100) | 游戏名称 |
| `description` | TEXT | 游戏简介 |
| `developer` | VARCHAR(100) | 开发商 |
| `publisher` | VARCHAR(100) | 发行商 |
| `release_date` | DATE | 发售日期 |
| `cover_image` | VARCHAR(255) | 封面图URL |

### 3. 新闻表 (`news`)
| 字段名 | 类型 | 描述 |
|---|---|---|
| `id` | INT (PK) | 新闻ID |
| `title` | VARCHAR(200) | 新闻标题 |
| `content` | TEXT | 新闻内容 (富文本) |
| `cover_image` | VARCHAR(255) | 封面图URL |
| `views` | INT | 阅读量 |
| `is_headline` | BOOLEAN | 是否为轮播头条 |
| `created_at` | DATETIME | 发布时间 |

### 4. 攻略表 (`guides`)
| 字段名 | 类型 | 描述 |
|---|---|---|
| `id` | INT (PK) | 攻略ID |
| `game_id` | INT (FK) | 关联的游戏ID |
| `title` | VARCHAR(200) | 攻略标题 (如：第一章 黑风山) |
| `content` | TEXT | 攻略具体内容 |
| `chapter_num` | INT | 章节排序号 |

---

## 五、 API 接口设计草案 (RESTful)

### 1. 游戏相关 (Games)
- `GET /api/games`：获取游戏列表（支持分页）。
- `GET /api/games/:id`：获取单个游戏详情（包含配置要求、截图等）。

### 2. 新闻相关 (News)
- `GET /api/news`：获取新闻列表（分页，按时间倒序）。
- `GET /api/news/headlines`：获取轮播头条新闻。
- `GET /api/news/hot`：获取热门新闻排行。
- `GET /api/news/:id`：获取新闻详情，并增加阅读量。

### 3. 攻略相关 (Guides)
- `GET /api/games/:gameId/guides`：获取某游戏的所有攻略目录。
- `GET /api/guides/:id`：获取某章节的具体攻略内容。

### 4. 用户相关 (Users)
- `POST /api/auth/register`：用户注册。
- `POST /api/auth/login`：用户登录，返回 Token。
- `GET /api/user/profile`：获取当前登录用户信息。

---

## 六、 后续实施步骤建议

1. **确定技术栈**：根据你最熟悉的后端语言选择 Node.js、Java 或 Python。
2. **初始化后端项目**：搭建基本的项目框架，配置数据库连接。
3. **创建数据库表结构**：根据上述设计执行 SQL 建表语句。
4. **开发 API 接口**：逐步实现上述 RESTful API。
5. **前端数据接入 (前后端联调)**：
   - 在前端 HTML 中引入 `axios` 或使用原生 `fetch`。
   - 将 HTML 中写死的数据（如新闻列表、游戏列表）替换为调用后端接口获取的数据，并使用 JavaScript 动态渲染到 DOM 中。
6. **开发简单的后台管理系统**（可选，毕设加分项）：使用 Vue/React 配合 ElementUI 写一个简单的后台，用于增删改查新闻和游戏数据。