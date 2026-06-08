# 武纺新闻采集管理系统 — 服务端

Spring Boot 后端服务，提供新闻爬虫采集、REST API 接口。

## 环境要求

- JDK 17
- MySQL 8.0
- Maven（或 IntelliJ 内置）

## 快速开始

1. 创建数据库：
```sql
CREATE DATABASE news_system DEFAULT CHARACTER SET utf8mb4;
```

2. 修改 `application.yml` 中的数据库密码：
```yaml
spring:
  datasource:
    password: 你的MySQL密码
```

3. 运行 `WtuNewsServerApplication.java`

4. 采集新闻：浏览器访问 `http://localhost:8081/api/news/crawl`

5. 查看新闻列表：`http://localhost:8081/api/news/list`

## API 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/news/list | 新闻列表 |
| GET | /api/news/detail/{id} | 新闻详情 |
| GET | /api/news/crawl | 触发爬虫采集 |
| GET | /api/hot/list | 热榜 Top50 |
| POST | /api/user/register | 用户注册 |
| POST | /api/user/login | 用户登录 |
| GET | /api/user/list | 用户列表 |
| POST | /api/favorite/toggle | 收藏/取消收藏 |
| GET | /api/favorite/check | 检查收藏状态 |
| GET | /api/favorite/list/{userId} | 用户收藏列表 |

## 作者

- QXD
- WH