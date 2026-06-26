# 本地商家小红书内容包生成器

这是根据 `local_business_xhs_content_ai_PRD.md` 创建的前后端 MVP 项目。

## 项目结构

```text
content-ai-web      Vue 3 + Vite + TypeScript + Tailwind CSS 前端
content-ai-server   Java 17 + Spring Boot 3 后端 API
```

## 已实现功能

- 首页、内容生成页、历史记录页、简版管理后台
- 行业模板卡片选择，内置 8 个本地生活行业
- 表单校验、示例数据填充、生成进度、右侧笔记预览
- 结构化内容包生成：选题、标题、封面、正文、标签、评论引导、私信话术
- 单模块复制、整篇笔记复制、历史记录查看和删除
- 后端接口：生成、历史、详情、删除、行业列表、提示词模板、模型配置
- MySQL 持久化：行业模板、提示词模板、模型配置和生成记录均从 `content_ai` 数据库读写

## 启动前端

```bash
cd content-ai-web
npm install
npm run dev
```

前端默认地址为 `http://localhost:5173`，会把 `/api` 代理到 `http://localhost:8080`。

## 启动后端

需要 Java 17，并确保本地 MySQL 已创建 `content_ai` 数据库，默认连接账号为 `root/root`。

```bash
cd content-ai-server
mvn spring-boot:run
```

后端默认地址为 `http://localhost:8080`。

## 核心接口

```http
GET    /api/industry/list
POST   /api/content/generate
GET    /api/content/history
GET    /api/content/detail/{taskId}
DELETE /api/content/{taskId}
GET    /api/admin/prompt/templates
POST   /api/admin/prompt/templates
GET    /api/admin/model/config
```

## 接入真实 AI 的位置

当前 `GenerationService` 使用本地 mock 生成逻辑，便于 MVP 跑通。后续可以新增 `AiClient` 接口，把 `GenerationService#createTopic` 替换为：

1. 读取启用的提示词模板
2. 替换 `{{industry}}`、`{{shopName}}` 等变量
3. 调用 OpenAI 兼容模型接口
4. 解析 JSON 并保存到 `generation_task`

## 数据库

MySQL 建表脚本位于：

```text
content-ai-server/src/main/resources/db/schema.sql
```

当前后端配置位于 `content-ai-server/src/main/resources/application.yml`，默认连接：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/content_ai
    username: root
    password: root
```
