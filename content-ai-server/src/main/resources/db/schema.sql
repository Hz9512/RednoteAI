CREATE DATABASE IF NOT EXISTS content_ai
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_0900_ai_ci;

USE content_ai;

CREATE TABLE IF NOT EXISTS `user` (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100),
    phone VARCHAR(30),
    email VARCHAR(100),
    password VARCHAR(255),
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_phone (phone),
    UNIQUE KEY uk_user_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS industry_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    industry_name VARCHAR(100) NOT NULL,
    industry_desc TEXT,
    pain_points TEXT,
    common_selling_points TEXT,
    default_tags TEXT,
    forbidden_words TEXT,
    recommended_angles TEXT,
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_industry_name (industry_name),
    KEY idx_industry_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS prompt_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_name VARCHAR(100) NOT NULL,
    template_type VARCHAR(50) NOT NULL,
    prompt_content TEXT NOT NULL,
    output_format VARCHAR(50) DEFAULT 'json',
    version VARCHAR(20),
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_prompt_name_version (template_name, version),
    KEY idx_prompt_type_status (template_type, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS generation_task (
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
    need_comment_guide TINYINT DEFAULT 1,
    need_private_message_script TINYINT DEFAULT 1,
    input_json JSON,
    output_json JSON,
    status VARCHAR(30),
    error_message TEXT,
    token_usage INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    KEY idx_task_user_created (user_id, created_at),
    KEY idx_task_industry_created (industry, created_at),
    KEY idx_task_goal_created (content_goal, created_at),
    KEY idx_task_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS ai_model_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    model_name VARCHAR(100) NOT NULL,
    api_base_url VARCHAR(255) NOT NULL,
    api_key VARCHAR(255) NOT NULL,
    model_id VARCHAR(100) NOT NULL,
    temperature DECIMAL(3,2) DEFAULT 0.70,
    max_tokens INT DEFAULT 4000,
    is_default TINYINT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_model_name (model_name),
    KEY idx_model_default_status (is_default, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO industry_template (
    industry_name,
    industry_desc,
    pain_points,
    common_selling_points,
    default_tags,
    forbidden_words,
    recommended_angles,
    status
) VALUES
('眼镜店', '适合做验光避坑、镜片科普、学生配镜和本地到店转化。', '看不懂验光单\n担心配贵\n不知道怎么选镜片\n戴眼镜头晕\n不知道蔡司、依视路、国产镜片区别', '专业验光\n品牌镜片可选\n售后调整方便\n价格透明', '#配眼镜 #眼镜店 #近视眼镜 #验光 #镜片推荐 #配镜避坑 #本地生活', '最强\n第一\n百分百\n保证有效\n永久解决', '配镜避坑\n镜片科普\n验光单解读\n学生配镜\n高度近视配镜\n防蓝光镜片科普', 1),
('美甲店', '适合做款式推荐、显白避坑、通勤美甲和到店预约。', '不知道做什么款式\n担心显黑\n担心不耐看\n想找适合通勤的美甲\n想要拍照出片', '款式原创\n修甲细致\n持久度好\n适合肤色推荐', '#美甲 #美甲款式 #显白美甲 #通勤美甲 #本地美甲店 #女生变美', '永久不掉\n最显白\n全城第一', '显白美甲\n通勤美甲\n新娘美甲\n春夏美甲\n手黑适合什么颜色\n美甲避坑', 1),
('餐饮店', '适合做探店分享、招牌菜推荐、约会聚餐和同城美食。', '不知道附近吃什么\n想找性价比高的店\n想找适合约会或聚餐的地方\n怕踩雷\n想知道招牌菜', '招牌菜稳定\n人均清晰\n位置方便\n适合聚餐', '#本地美食 #探店 #餐厅推荐 #周末去哪吃 #美食分享 #同城美食', '必吃第一\n全网最好吃\n吃了就瘦', '探店分享\n招牌菜推荐\n人均消费\n约会餐厅\n聚餐推荐\n本地美食攻略', 1),
('摄影工作室', '适合做客片展示、拍摄攻略、证件照和写真套餐转化。', '不会摆姿势\n担心修图过度\n不知道怎么选套餐\n怕成片不自然', '自然修图\n引导师专业\n交付稳定\n拍摄体验轻松', '#摄影工作室 #写真拍摄 #证件照 #本地摄影 #拍照攻略', '保证出片\n全城最会拍\n永久保留', '拍摄准备\n客片展示\n写真避坑\n证件照攻略\n姿势教学', 1),
('宠物店', '适合做宠物护理、洗护避坑、用品种草和附近门店引流。', '不知道怎么选洗护\n担心宠物应激\n用品不会买\n不知道护理周期', '分宠物性格服务\n环境干净\n护理细致\n用品可试用', '#宠物店 #养宠日常 #宠物洗护 #本地生活 #新手养宠', '治愈疾病\n保证不应激\n最安全', '洗护避坑\n新手养宠\n用品推荐\n宠物护理\n门店服务流程', 1),
('健身私教', '适合做训练科普、减脂误区、体态改善和私教咨询。', '坚持不下来\n动作不会做\n担心受伤\n不知道怎么安排训练', '动作纠正\n阶段计划\n饮食建议\n训练反馈', '#健身私教 #减脂 #体态改善 #健身新手 #本地健身', '保证瘦\n快速暴瘦\n永久不反弹', '减脂避坑\n体态改善\n新手训练\n动作纠正\n饮食建议', 1),
('装修设计', '适合做装修避坑、户型解析、材料选择和咨询转化。', '预算超支\n材料不会选\n担心设计落地差\n不知道施工顺序', '预算透明\n空间规划\n施工衔接\n材料建议', '#装修设计 #装修避坑 #小户型装修 #本地装修 #装修经验', '零甲醛\n最低价\n绝不超预算', '装修避坑\n小户型设计\n材料选择\n预算规划\n户型解析', 1),
('家政清洁', '适合做深度清洁、收纳技巧、家电清洗和预约转化。', '没时间打扫\n清洁死角多\n不知道服务标准\n担心隐形收费', '明码服务\n工具齐全\n阿姨经验足\n服务流程清晰', '#家政清洁 #深度清洁 #收纳整理 #本地服务 #家电清洗', '百分百洁净\n全城最低价\n永久除菌', '深度清洁\n收纳整理\n家电清洗\n新房开荒\n服务标准', 1)
ON DUPLICATE KEY UPDATE
    industry_desc = VALUES(industry_desc),
    pain_points = VALUES(pain_points),
    common_selling_points = VALUES(common_selling_points),
    default_tags = VALUES(default_tags),
    forbidden_words = VALUES(forbidden_words),
    recommended_angles = VALUES(recommended_angles),
    status = VALUES(status),
    updated_at = CURRENT_TIMESTAMP;

INSERT INTO prompt_template (
    template_name,
    template_type,
    prompt_content,
    output_format,
    version,
    status
) VALUES (
    '本地商家内容包默认模板',
    'content_generation',
    '你是一名资深小红书本地生活运营专家，擅长帮助本地商家生成真实、自然、有转化能力的小红书内容。请根据 {{industry}}、{{shopName}}、{{city}}、{{targetUser}}、{{sellingPoints}}、{{contentGoal}}、{{contentStyle}} 生成 {{generateCount}} 条结构化内容包。内容必须包含选题、内容角度、目标用户、发布目的、3 个标题、2 个封面文案、完整正文、8-12 个标签、评论引导和私信回复话术。不要使用绝对化承诺，不要输出虚假案例，返回 JSON。',
    'json',
    'v1.0',
    1
)
ON DUPLICATE KEY UPDATE
    template_type = VALUES(template_type),
    prompt_content = VALUES(prompt_content),
    output_format = VALUES(output_format),
    status = VALUES(status),
    updated_at = CURRENT_TIMESTAMP;

INSERT INTO ai_model_config (
    model_name,
    api_base_url,
    api_key,
    model_id,
    temperature,
    max_tokens,
    is_default,
    status
) VALUES (
    'Mock Local Writer',
    'mock://local',
    'replace-with-real-api-key',
    'mock-local-content-writer',
    0.70,
    4000,
    1,
    1
)
ON DUPLICATE KEY UPDATE
    api_base_url = VALUES(api_base_url),
    api_key = VALUES(api_key),
    model_id = VALUES(model_id),
    temperature = VALUES(temperature),
    max_tokens = VALUES(max_tokens),
    is_default = VALUES(is_default),
    status = VALUES(status),
    updated_at = CURRENT_TIMESTAMP;
