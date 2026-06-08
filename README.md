# 武纺新闻采集管理系统

武汉纺织大学校园新闻自动采集与展示系统，包含 Spring Boot 后端 + Android 客户端。

## 项目结构

```
├── wtu-news-server/    # Spring Boot 后端服务
│   ├── controller/     # REST API 接口
│   ├── service/        # 业务逻辑
│   ├── mapper/         # 数据库操作
│   ├── entity/         # 实体类
│   ├── util/           # 爬虫工具
│   └── scheduler/      # 定时任务
│
├── WtuNewsApp/         # Android 客户端（独立仓库）
│
└── 实践报告.md          # 课程实践报告
```

## 功能概览

- 🕷️ 自动爬取武纺新闻网（Jsoup），定时30分钟采集一次
- 📰 新闻列表、详情、分类查询
- 🔥 热榜排行（基于浏览量 + 收藏量 + 时间衰减）
- 👤 用户注册 / 登录
- ⭐ 新闻收藏（按用户隔离，服务端持久化）
- 📱 Android App（离线缓存、搜索、刘海屏适配）

## 快速启动

### 后端

1. 安装 MySQL 8.0，创建数据库：
```sql
CREATE DATABASE news_system DEFAULT CHARACTER SET utf8mb4;
```

2. 修改 `wtu-news-server/src/main/resources/application.yml` 中的数据库密码

3. IntelliJ 打开 `wtu-news-server` 项目，运行 `WtuNewsServerApplication.java`

4. 采集新闻：`http://localhost:8081/api/news/crawl`

### 客户端

详见 [WtuNewsApp/README.md](WtuNewsApp/README.md)

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 2.7 + MyBatis |
| 数据库 | MySQL 8.0 |
| 爬虫 | Jsoup 1.17 |
| 客户端 | Android 原生（Java） |
| 网络请求 | Retrofit 2.9 + OkHttp |
| 本地缓存 | Room 2.6 |

## 作者

- **QXD** — 客户端开发、爬虫开发、联调测试
- **WH** — 服务端开发、数据库设计、报告撰写

## License

本项目仅供课程学习使用。