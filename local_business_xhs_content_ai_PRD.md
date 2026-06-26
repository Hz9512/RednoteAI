# 本地商家小红书内容包生成器 PRD

版本：V1.1  
文档类型：产品需求文档 / 可开发 PRD  
产品类型：AI 内容生成工具 / 垂直行业内容包生成器  
目标用户：本地生活商家、小红书新手博主、个体创业者、运营人员  
建议开发方式：先做前端静态原型，再接入后端和 AI API  
最终技术栈：Java 17 + Spring Boot 3.x + MySQL 8 + Vue 3 + Vite + TypeScript + Tailwind CSS  

---

## 1. 产品背景

很多本地商家有获客需求，但不会持续生产小红书内容。

普通 AI 对话工具虽然可以写文案，但用户仍然需要自己写提示词、反复追问、调整口吻、整理格式、生成标题、封面文案、标签和私信话术。对本地商家老板、小红书新手、代运营人员来说，这个过程依然复杂。

本产品希望把“AI 对话能力”封装成“可直接交付的小红书内容包生成器”。

用户不需要懂提示词，只需要填写行业、产品、目标人群、核心卖点、内容目标和内容风格，系统自动生成可发布的小红书内容包。

---

## 2. 产品定位

### 2.1 一句话定位

面向本地商家的小红书内容包生成器，输入行业和产品信息，一键生成选题、标题、封面文案、正文、标签、评论引导和私信话术。

### 2.2 核心价值

普通 AI 是聊天工具，本产品是内容生产工具。

普通 AI 给用户一段回答；本产品给用户一套可以直接复制、拆分、发布、保存和复用的内容资产。

### 2.3 产品差异化

本产品不做普通 AI 聊天框，而是做成垂直行业内容工作流。

核心差异：

1. 表单化输入，不要求用户懂提示词。
2. 行业模板内置，不同商家使用不同内容策略。
3. 结构化输出，一次生成完整内容包。
4. 卡片化预览，让结果像真实笔记，而不是普通文本。
5. 支持复制、保存、历史记录和后续批量生成。
6. 后续可拓展为模板包、会员和定制服务。

---

## 3. 目标用户

### 3.1 本地商家老板

典型行业：

- 眼镜店
- 美甲店
- 餐饮店
- 摄影工作室
- 宠物店
- 健身私教
- 家政清洁
- 装修设计
- 教培机构

痛点：

- 不知道每天发什么
- 不会写标题
- 不知道封面写什么字
- 不懂小红书内容结构
- 没时间研究 AI 提示词
- 希望通过小红书引流私信或到店

### 3.2 小红书新手博主

痛点：

- 起号没有选题
- 笔记内容容易像广告
- 标题不吸引人
- 不知道如何做封面
- 内容不够垂直

### 3.3 代运营 / 内容运营人员

痛点：

- 客户多，内容生产重复
- 需要批量生成选题和文案
- 需要快速交付内容初稿
- 希望减少人工写作时间

---

## 4. MVP 目标

### 4.1 MVP 要解决的问题

用户输入一组商家信息，系统输出一套可用于小红书发布的内容包。

### 4.2 MVP 核心目标

1. 用户可以填写行业、产品、目标人群、营销目标等信息。
2. 系统可以调用 AI 生成结构化内容。
3. 内容包括选题、标题、封面文案、正文、标签、评论引导、私信话术。
4. 用户可以复制生成结果。
5. 用户可以查看生成历史。
6. 管理员可以维护行业模板和提示词模板。

### 4.3 MVP 暂不做内容

以下功能不进入第一版：

- 在线支付
- 完整会员系统
- 多人团队协作
- 自动发布小红书
- 小红书账号授权
- 图片生成
- 数据分析
- 浏览器插件
- App 端
- 复杂后台权限系统

---

## 5. 产品核心流程

### 5.1 用户使用流程

1. 用户进入首页。
2. 用户点击“免费生成一次”。
3. 用户进入内容生成页。
4. 用户填写基础信息：
   - 行业
   - 店铺 / 产品名称
   - 所在城市
   - 目标人群
   - 核心卖点
   - 内容目标
   - 内容风格
   - 生成数量
   - 是否生成评论引导
   - 是否生成私信话术
5. 用户点击“生成内容包”。
6. 系统调用 AI。
7. AI 返回结构化内容。
8. 前端按模块展示：
   - 选题
   - 标题
   - 封面文案
   - 正文
   - 标签
   - 评论区引导
   - 私信回复话术
9. 用户复制内容。
10. 系统保存生成记录。
11. 用户可在历史记录中再次查看。

---

## 6. 页面结构

### 6.1 首页

页面目标：介绍产品价值，引导用户开始生成。

页面结构：

- 顶部导航
- Hero 首屏
- 产品演示区
- 行业卡片区
- 功能说明区
- 示例内容包区
- 用户使用流程区
- 底部 CTA

首页主文案：

> 一键生成适合本地商家的小红书内容包

首页副文案：

> 输入行业、产品和卖点，自动生成选题、标题、封面文案、正文、标签和私信话术。不用研究提示词，也能持续产出可发布内容。

按钮：

- 免费生成一次
- 查看示例内容

信任标签：

- 无需提示词
- 适合本地商家
- 内容可直接复制
- 支持多行业模板

---

### 6.2 内容生成页

页面目标：收集用户输入，生成内容包。

桌面端采用三栏布局：

- 左侧：输入表单
- 中间：生成进度与结果
- 右侧：小红书笔记预览

布局比例：

- 左侧 32%
- 中间 40%
- 右侧 28%

表单字段：

| 字段 | 类型 | 是否必填 | 示例 |
|---|---|---|---|
| 行业 | 下拉选择 / 行业卡片 | 是 | 眼镜店、美甲店、餐饮店 |
| 店铺/产品名称 | 输入框 | 否 | XX 眼镜店 |
| 所在城市 | 输入框 | 否 | 杭州 |
| 目标人群 | 输入框 | 是 | 20-35 岁上班族女性 |
| 核心卖点 | 多行文本 | 是 | 验光专业、蔡司镜片、售后好 |
| 内容目标 | 单选 | 是 | 涨粉、引流私信、到店转化、种草 |
| 内容风格 | 单选 | 是 | 真实分享、干货科普、避坑指南、种草推荐 |
| 生成数量 | 下拉选择 | 是 | 3 条、5 条、10 条 |
| 是否生成私信话术 | 开关 | 否 | 是 |
| 是否生成评论引导 | 开关 | 否 | 是 |

操作按钮：

- 生成内容包
- 清空表单
- 使用示例数据

---

### 6.3 生成结果页

页面目标：展示 AI 生成结果，方便用户复制和保存。

每条内容使用独立卡片展示。

结果模块：

1. 选题
2. 内容角度
3. 发布目的
4. 标题方案
5. 封面文案
6. 正文内容
7. 标签
8. 评论区引导
9. 私信回复话术

正文结构：

- 开头钩子
- 痛点描述
- 干货内容
- 商家自然植入
- 结尾引导

操作按钮：

- 复制标题
- 复制封面文案
- 复制正文
- 复制标签
- 复制整篇笔记
- 收藏
- 重新生成

---

### 6.4 历史记录页

页面目标：用户查看之前生成过的内容包。

历史记录建议采用卡片列表，不要做成传统后台表格。

每条历史记录展示：

- 行业
- 店铺名称
- 内容目标
- 生成数量
- 生成时间
- 内容摘要
- 查看详情按钮
- 删除按钮

筛选项：

- 行业
- 内容目标
- 生成日期

---

### 6.5 管理后台

管理后台可以稍微传统，但仍保持简洁。

后台页面：

- 行业模板管理
- 提示词模板管理
- 模型配置
- 生成记录管理
- 用户管理

---

## 7. 功能需求

### 7.1 内容包生成功能

功能描述：

用户填写表单后，系统根据用户输入和行业模板，调用 AI 生成小红书内容包。

输入示例：

```json
{
  "industry": "眼镜店",
  "shopName": "明眸眼镜工作室",
  "city": "杭州",
  "targetUser": "20-35岁上班族女性",
  "sellingPoints": "验光专业、蔡司镜片、售后调整方便",
  "contentGoal": "引流私信",
  "contentStyle": "干货科普",
  "generateCount": 5,
  "needCommentGuide": true,
  "needPrivateMessageScript": true
}
```

输出示例：

```json
{
  "topics": [
    {
      "topicTitle": "第一次配眼镜怎么避坑？",
      "contentAngle": "配镜避坑科普",
      "targetUser": "第一次配眼镜的人群",
      "publishGoal": "建立专业信任",
      "titles": [
        "第一次配眼镜，真的别只看价格",
        "配眼镜前一定要看懂这 5 个参数",
        "眼镜店老板不会主动告诉你的配镜细节"
      ],
      "coverTexts": [
        "配眼镜别只问多少钱",
        "验光单这样看才不踩坑"
      ],
      "body": "完整小红书正文内容",
      "tags": [
        "#配眼镜",
        "#眼镜店",
        "#近视眼镜"
      ],
      "commentGuide": "评论区引导话术",
      "privateMessageScript": "私信回复话术"
    }
  ]
}
```

验收标准：

- 用户提交表单后，可以生成内容。
- 内容必须按模块展示。
- 每条内容至少包含标题、封面文案、正文、标签。
- 生成失败时需要提示用户重试。
- 生成结果需要保存到数据库。

---

### 7.2 内容复制功能

功能描述：

用户可以一键复制单个模块内容。

复制按钮：

- 复制标题
- 复制封面文案
- 复制正文
- 复制标签
- 复制整篇笔记
- 复制完整内容包

验收标准：

- 点击复制后，内容进入剪贴板。
- 页面提示“复制成功”。
- 复制整篇笔记时，格式应包含标题、正文、标签。

---

### 7.3 生成历史功能

功能描述：

系统保存用户每一次生成记录，方便用户回看。

验收标准：

- 生成成功后自动保存。
- 用户可以查看历史列表。
- 用户可以打开历史详情。
- 用户可以删除历史记录。

---

### 7.4 行业模板功能

功能描述：

不同的行业使用不同的背景信息和内容策略。

第一版建议内置行业：

1. 眼镜店
2. 美甲店
3. 餐饮店
4. 摄影工作室
5. 宠物店
6. 健身私教
7. 装修设计
8. 家政清洁

每个行业模板包含：

- 行业介绍
- 常见目标人群
- 用户痛点
- 常见卖点
- 禁止表达
- 推荐内容方向
- 默认标签

---

### 7.5 提示词模板管理功能

功能描述：

管理员可以维护 AI 提示词，不需要每次修改代码。

提示词应支持变量：

```text
{{industry}}
{{shopName}}
{{city}}
{{targetUser}}
{{sellingPoints}}
{{contentGoal}}
{{contentStyle}}
{{generateCount}}
{{industryPainPoints}}
{{industryTags}}
```

验收标准：

- 管理员可以新增提示词模板。
- 管理员可以编辑提示词模板。
- 系统调用 AI 前，可以把变量替换为真实用户输入。
- 只使用启用状态的提示词模板。

---

## 8. 技术选型

### 8.1 后端技术栈

后端采用：

```text
Java 17
Spring Boot 3.x
Maven
MyBatis-Plus
MySQL 8
Redis，可选
Sa-Token / JWT
OkHttp / WebClient
Lombok
Hutool
EasyExcel，后续批量导入导出使用
```

选择理由：

- Java 技术路线适合用户现有技能。
- Spring Boot 3.x 适合新项目。
- MyBatis-Plus 提高 CRUD 开发效率。
- MySQL 适合保存用户、行业模板、提示词模板和生成记录。
- Redis 可用于后续做限流、验证码、缓存和生成次数控制。
- EasyExcel 可用于后续批量导入商品、批量生成内容。

### 8.2 前端技术栈

前端采用：

```text
Vue 3
Vite
TypeScript
Tailwind CSS
Pinia
Vue Router
Axios
Naive UI / Headless UI
Iconify
```

选择理由：

- Vue 3 上手快，适合快速开发。
- Vite 启动快，适合现代前端项目。
- TypeScript 方便维护接口类型。
- Tailwind CSS 适合做高级、自定义、卡片化 UI。
- Naive UI 可用于后台管理页。
- 前台用户端建议尽量自定义 UI，不要做成普通后台风格。

### 8.3 AI 接入方案

第一版建议做成可切换模型供应商结构，不把模型写死。

支持模型配置：

```text
OpenAI API
Kimi API
DeepSeek API
通义千问 API
豆包 API
其他兼容 OpenAI 格式的模型服务
```

后台模型配置字段：

- 模型名称
- API Base URL
- API Key
- 模型 ID
- 是否启用
- 默认模型
- 最大 Token
- 温度参数 temperature

---

## 9. 推荐项目架构

### 9.1 后端目录结构

```text
content-ai-server
├── src/main/java/com/example/contentai
│   ├── ContentAiApplication.java
│   ├── common
│   │   ├── result
│   │   ├── exception
│   │   ├── config
│   │   └── utils
│   ├── module
│   │   ├── auth
│   │   ├── user
│   │   ├── industry
│   │   ├── prompt
│   │   ├── generation
│   │   ├── ai
│   │   └── admin
│   └── security
└── pom.xml
```

### 9.2 前端目录结构

```text
content-ai-web
├── src
│   ├── assets
│   ├── components
│   │   ├── common
│   │   ├── layout
│   │   ├── business
│   │   └── preview
│   ├── pages
│   │   ├── home
│   │   ├── generate
│   │   ├── result
│   │   ├── history
│   │   └── admin
│   ├── router
│   ├── store
│   ├── api
│   ├── styles
│   └── main.ts
├── index.html
└── vite.config.ts
```

---

## 10. UI 设计规范

### 10.1 视觉定位

本产品 UI 不做传统管理后台，而是做成：

```text
高级
干净
轻盈
内容感
卡片化
创作者工具
小红书风格但不照搬
```

产品气质：

```text
Canva + 小红书创作中心 + AI 内容工作台
```

不要做成：

```text
企业后台
CMS 管理系统
普通 AI 聊天机器人
传统 Java 管理平台
```

### 10.2 参考方向

参考小红书的方向：

- 卡片式内容流
- 大圆角
- 浅色背景
- 轻阴影
- 内容预览优先
- 按钮轻量化
- 红色作为强调色

不参考的方向：

- 不使用小红书 Logo
- 不完全使用小红书品牌视觉
- 不让用户误以为是小红书官方产品
- 不做成社交 App
- 不做成传统后台表格风

### 10.3 色彩规范

主色：

```css
--color-primary: #FF2442;
--color-primary-hover: #E91E3A;
--color-primary-light: #FFF1F3;
```

背景色：

```css
--color-bg-page: #FAFAF8;
--color-bg-card: #FFFFFF;
--color-bg-soft: #F7F7F5;
--color-bg-pink: #FFF6F7;
```

文字色：

```css
--color-text-main: #1F1F1F;
--color-text-secondary: #666666;
--color-text-muted: #999999;
--color-text-light: #B5B5B5;
```

边框与阴影：

```css
--color-border: #EEEEEE;
--shadow-card: 0 8px 30px rgba(0, 0, 0, 0.04);
--shadow-hover: 0 12px 36px rgba(0, 0, 0, 0.08);
```

圆角：

```css
--radius-sm: 8px;
--radius-md: 14px;
--radius-lg: 20px;
--radius-xl: 28px;
```

卡片建议使用 20px 到 28px 圆角，按钮使用 999px 胶囊圆角。

---

## 11. 组件设计规范

### 11.1 顶部导航组件

组件名：

```text
AppHeader.vue
```

内容：

- 左侧 Logo / 产品名
- 中间导航：功能、示例、价格、更新日志
- 右侧：登录 / 免费生成

视觉：

- 高度 72px
- 半透明白色背景
- backdrop-blur
- 底部浅边框
- 滚动后轻阴影

---

### 11.2 内容卡片组件

组件名：

```text
NotePreviewCard.vue
```

用途：

模拟小红书笔记卡片。

字段：

```text
coverText
title
summary
tags
likeCount
commentCount
collectCount
```

视觉：

- 宽度 280px
- 圆角 20px
- 白底
- 封面区域比例 4:5
- 标题 15px 加粗
- 正文摘要 13px 灰色
- 底部互动数据 12px

注意：

互动数据只是视觉模拟，不要显示成真实数据，避免误导用户。

---

### 11.3 生成表单组件

组件名：

```text
GenerateForm.vue
```

字段：

```text
industry
shopName
city
targetUser
sellingPoints
contentGoal
contentStyle
generateCount
needCommentGuide
needPrivateMessageScript
```

交互要求：

- 必填项为空时提示。
- 核心卖点输入框显示字数。
- 行业选择后自动填充示例卖点。
- 支持一键填入示例数据。

---

### 11.4 结果卡片组件

组件名：

```text
GeneratedContentCard.vue
```

展示模块：

```text
选题
标题
封面
正文
标签
评论引导
私信话术
```

操作：

```text
复制标题
复制封面
复制正文
复制整篇
收藏
重新生成
```

---

### 11.5 行业选择组件

组件名：

```text
IndustryCardSelect.vue
```

建议不要做普通下拉框，后续可以做成行业卡片。

每个行业卡片展示：

- 图标
- 行业名称
- 一句话说明
- 是否推荐标签

---

## 12. 数据库设计建议

### 12.1 用户表 user

```sql
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100),
    phone VARCHAR(30),
    email VARCHAR(100),
    password VARCHAR(255),
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
);
```

MVP 可以先不做完整登录，使用匿名用户或简单手机号登录。

---

### 12.2 行业模板表 industry_template

```sql
CREATE TABLE industry_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    industry_name VARCHAR(100) NOT NULL,
    industry_desc TEXT,
    pain_points TEXT,
    common_selling_points TEXT,
    default_tags TEXT,
    forbidden_words TEXT,
    recommended_angles TEXT,
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
);
```

---

### 12.3 提示词模板表 prompt_template

```sql
CREATE TABLE prompt_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_name VARCHAR(100) NOT NULL,
    template_type VARCHAR(50) NOT NULL,
    prompt_content TEXT NOT NULL,
    output_format VARCHAR(50) DEFAULT 'json',
    version VARCHAR(20),
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
);
```

---

### 12.4 生成任务表 generation_task

```sql
CREATE TABLE generation_task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    industry VARCHAR(100),
    shop_name VARCHAR(100),
    city VARCHAR(100),
    target_user TEXT,
    selling_points TEXT,
    content_goal VARCHAR(100),
    content_style VARCHAR(100),
    generate_count INT,
    input_json JSON,
    output_json JSON,
    status VARCHAR(30),
    error_message TEXT,
    token_usage INT,
    created_at DATETIME,
    updated_at DATETIME
);
```

---

### 12.5 模型配置表 ai_model_config

```sql
CREATE TABLE ai_model_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    model_name VARCHAR(100) NOT NULL,
    api_base_url VARCHAR(255) NOT NULL,
    api_key VARCHAR(255) NOT NULL,
    model_id VARCHAR(100) NOT NULL,
    temperature DECIMAL(3,2) DEFAULT 0.7,
    max_tokens INT DEFAULT 4000,
    is_default TINYINT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
);
```

---

## 13. API 接口设计

### 13.1 生成内容包

接口：

```http
POST /api/content/generate
```

请求参数：

```json
{
  "industry": "眼镜店",
  "shopName": "明眸眼镜工作室",
  "city": "杭州",
  "targetUser": "20-35岁上班族女性",
  "sellingPoints": "验光专业、蔡司镜片、售后调整方便",
  "contentGoal": "引流私信",
  "contentStyle": "干货科普",
  "generateCount": 5,
  "needCommentGuide": true,
  "needPrivateMessageScript": true
}
```

返回参数：

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "taskId": 10001,
    "topics": []
  }
}
```

---

### 13.2 查询生成历史

接口：

```http
GET /api/content/history
```

请求参数：

```text
page=1&pageSize=10&industry=眼镜店
```

返回参数：

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "total": 20,
    "records": []
  }
}
```

---

### 13.3 查询生成详情

接口：

```http
GET /api/content/detail/{taskId}
```

返回参数：

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "taskId": 10001,
    "input": {},
    "output": {}
  }
}
```

---

### 13.4 删除生成记录

接口：

```http
DELETE /api/content/{taskId}
```

返回参数：

```json
{
  "code": 200,
  "message": "删除成功"
}
```

---

### 13.5 获取行业列表

接口：

```http
GET /api/industry/list
```

返回参数：

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "industryName": "眼镜店"
    }
  ]
}
```

---

## 14. AI 提示词设计

### 14.1 系统角色

```text
你是一名资深小红书本地生活运营专家，擅长帮助本地商家生成真实、自然、有转化能力的小红书内容。

你的任务不是写广告，而是生成像真实用户分享、干货科普、经验总结一样的小红书笔记。

内容要求：
1. 不要过度营销。
2. 不要使用夸张承诺。
3. 不要出现虚假案例。
4. 文案要口语化、真实、适合小红书发布。
5. 每条内容都要包含标题、封面文案、正文、标签、评论引导和私信话术。
6. 输出必须是 JSON 格式。
7. 不要使用“最强、第一、百分百、保证有效、永久解决”等绝对化表达。
```

### 14.2 用户提示词模板

```text
请根据以下商家信息，生成 {{generateCount}} 条小红书内容包。

行业：{{industry}}
店铺/产品名称：{{shopName}}
所在城市：{{city}}
目标人群：{{targetUser}}
核心卖点：{{sellingPoints}}
内容目标：{{contentGoal}}
内容风格：{{contentStyle}}

该行业常见用户痛点：
{{industryPainPoints}}

该行业推荐标签：
{{industryTags}}

请生成以下内容：
1. 选题标题
2. 内容角度
3. 目标用户
4. 发布目的
5. 3 个小红书标题
6. 2 个封面文案
7. 1 篇完整正文
8. 8-12 个标签
9. 评论区引导话术
10. 私信回复话术

输出 JSON 格式，不要输出多余解释。
```

---

## 15. 第一版内置行业数据

### 15.1 眼镜店

用户痛点：

- 不知道怎么选镜片
- 看不懂验光单
- 担心配贵了
- 戴眼镜头晕
- 不知道蔡司、依视路、国产镜片区别

内容方向：

- 配镜避坑
- 镜片科普
- 验光单解读
- 学生配镜
- 高度近视配镜
- 防蓝光镜片科普

默认标签：

```text
#配眼镜 #眼镜店 #近视眼镜 #验光 #镜片推荐 #配镜避坑 #本地生活
```

### 15.2 美甲店

用户痛点：

- 不知道做什么款式
- 担心显黑
- 担心不耐看
- 想找适合通勤的美甲
- 想要拍照出片

内容方向：

- 显白美甲
- 通勤美甲
- 新娘美甲
- 春夏美甲
- 手黑适合什么颜色
- 美甲避坑

默认标签：

```text
#美甲 #美甲款式 #显白美甲 #通勤美甲 #本地美甲店 #女生变美
```

### 15.3 餐饮店

用户痛点：

- 不知道附近吃什么
- 想找性价比高的店
- 想找适合约会/聚餐的地方
- 怕踩雷
- 想知道招牌菜

内容方向：

- 探店分享
- 招牌菜推荐
- 人均消费
- 约会餐厅
- 聚餐推荐
- 本地美食攻略

默认标签：

```text
#本地美食 #探店 #餐厅推荐 #周末去哪吃 #美食分享 #同城美食
```

---

## 16. 非功能需求

### 16.1 性能要求

- 单次生成响应时间建议控制在 10-30 秒内。
- 生成过程中需要显示 loading。
- AI 超时需要提示用户稍后重试。
- 后端需要设置接口超时时间，避免请求一直阻塞。

### 16.2 安全要求

- 后台接口需要登录权限。
- 用户输入需要做长度限制。
- 禁止用户输入过长内容导致 token 消耗过高。
- API Key 不允许暴露在前端。
- 生成内容需要保存原始输入，方便排查问题。
- 用户密码需要加密存储。

### 16.3 内容合规

生成内容不得包含：

- 虚假承诺
- 绝对化用语
- 医疗保证
- 夸大效果
- 诱导违规私信
- 侵犯他人品牌权益的内容

---

## 17. 响应式设计

### 17.1 桌面端

- 三栏布局
- 适合 1280px 以上屏幕
- 右侧预览可 sticky 固定

### 17.2 平板端

- 左侧表单 + 下方结果
- 右侧预览隐藏或折叠

### 17.3 手机端

- 单栏布局
- 顶部导航简化
- 表单分步骤填写
- 生成结果卡片上下排列
- 复制按钮固定在卡片底部

---

## 18. 开发计划

### 第一阶段：前端静态原型

目标：

- 做出首页、生成页、结果页、历史页
- 确认高级视觉风格
- 使用 mock 数据展示生成结果
- 不接后端

交付物：

- 单文件 HTML 静态页面
- 可打开预览
- 可用于后续拆分 Vue 项目

### 第二阶段：Vue 前端工程化

目标：

- 使用 Vue 3 + Vite + TypeScript + Tailwind CSS 重构静态页面
- 拆分组件
- 配置路由
- 接入 mock API

交付物：

- Vue 前端项目
- 页面组件
- 路由结构

### 第三阶段：基础后端接口

目标：

- 创建 Spring Boot 项目
- 创建 MySQL 表结构
- 完成行业列表接口
- 完成内容生成接口
- 完成生成记录保存
- 完成历史记录查询

交付物：

- 可运行后端服务
- 可调用 AI 生成内容
- 可保存生成记录

### 第四阶段：管理后台

目标：

- 行业模板管理
- 提示词模板管理
- 模型配置
- 生成记录管理

交付物：

- 管理员可配置行业模板
- 管理员可修改提示词
- 管理员可切换 AI 模型

### 第五阶段：上线测试

目标：

- 部署到服务器
- 配置域名
- 邀请真实用户体验
- 收集反馈
- 优化提示词和页面体验

交付物：

- 可公开访问的 MVP 网站
- 第一批真实用户反馈

---

## 19. 付费模式建议

MVP 先不急着做支付，但产品结构要为后续收费预留空间。

建议收费方式：

| 产品 | 价格 | 说明 |
|---|---:|---|
| 免费体验 | 0 元 | 每天生成 1 次 |
| 模板包 | 9.9 元 | 行业标题和封面文案模板 |
| 月会员 | 29 元/月 | 每天生成 20 次 |
| 行业内容包 | 49-99 元 | 某个行业 30 天小红书内容 |
| 定制内容方案 | 399-999 元 | 为商家定制一整套内容方案 |

---

## 20. UI 设计验收标准

页面是否合格，看以下标准：

1. 第一眼不能像传统 Java 后台。
2. 首页要有高级感和产品感。
3. 生成结果要像内容作品，而不是普通文本框。
4. 右侧要有小红书笔记预览感。
5. 主按钮、标签、重点状态使用红色强调。
6. 页面整体要留白充足。
7. 卡片圆角和阴影要统一。
8. 移动端也能正常生成和复制。
9. 用户看到结果后能直觉理解“这可以直接发”。
10. 不使用小红书 Logo，不误导用户以为是小红书官方产品。

---

## 21. 产品成功判断标准

这个产品是否值得继续做，不看技术复杂度，而看以下指标：

1. 是否有人愿意使用？
2. 是否有人愿意复制生成内容？
3. 是否有人愿意为行业模板包付费？
4. 是否有商家愿意让你帮他定制内容？
5. 是否有用户愿意连续使用 7 天以上？
6. 生成内容是否能帮助用户获得咨询、收藏、私信或到店转化？

MVP 上线后，优先验证这些指标。

---

## 22. 给开发智能体的前端生成提示词

如果使用 Codex、Cursor、Lovable、v0、Trae、Bolt 等工具生成前端，可以使用下面这段提示词：

```text
请为一个“本地商家小红书内容包生成器”设计并开发前端页面。

技术栈使用 Vue 3 + Vite + TypeScript + Tailwind CSS。

整体视觉风格要求：
高级、干净、轻盈、卡片化、内容创作工具风格。参考小红书的卡片流、浅色背景、大圆角、内容预览和红色强调，但不要使用小红书 Logo，也不要让用户误以为这是小红书官方产品。

页面包括：
1. 首页
2. 内容生成页
3. 生成结果页
4. 历史记录页

首页要求：
- 顶部导航
- Hero 首屏
- 左侧大标题和说明
- 右侧展示 3 张小红书风格内容预览卡片
- 主按钮“免费生成一次”
- 副按钮“查看示例内容”
- 背景使用米白色和淡粉色渐变光晕

内容生成页要求：
- 桌面端三栏布局
- 左侧是商家信息表单
- 中间是生成结果
- 右侧是小红书笔记实时预览卡片
- 表单字段包括行业、店铺名称、城市、目标人群、核心卖点、内容目标、内容风格、生成数量
- 生成按钮使用红色胶囊按钮
- 生成中展示步骤 loading

生成结果页要求：
- 每条内容用独立卡片展示
- 包含选题、标题、封面文案、正文、标签、评论引导、私信话术
- 每个模块都支持复制
- 右侧保留笔记预览

历史记录页要求：
- 使用卡片列表，不要使用传统表格
- 每条记录展示行业、店铺名、内容目标、生成时间和查看按钮

设计细节：
- 背景色 #FAFAF8
- 主色 #FF2442
- 卡片白底
- 圆角 20px 到 28px
- 轻阴影
- 字体使用系统字体
- 留白充足
- hover 时卡片轻微上浮
- 移动端自适应为单栏布局
```
