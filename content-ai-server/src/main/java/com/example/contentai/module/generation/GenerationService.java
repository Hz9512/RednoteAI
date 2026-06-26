package com.example.contentai.module.generation;

import com.example.contentai.common.exception.BusinessException;
import com.example.contentai.module.generation.dto.GenerateRequest;
import com.example.contentai.module.generation.dto.GenerateResponse;
import com.example.contentai.module.generation.dto.GeneratedTopic;
import com.example.contentai.module.generation.dto.HistoryPageResponse;
import com.example.contentai.module.generation.dto.HistoryRecord;
import com.example.contentai.module.industry.IndustryService;
import com.example.contentai.module.industry.IndustryTemplate;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GenerationService {

    private final IndustryService industryService;
    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public GenerationService(IndustryService industryService, JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.industryService = industryService;
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    public GenerateResponse generate(GenerateRequest request, Long userId) {
        IndustryTemplate template = industryService.findByName(request.getIndustry());
        List<GeneratedTopic> topics = new ArrayList<>();
        int count = Math.max(1, Math.min(request.getGenerateCount(), 10));

        for (int i = 0; i < count; i++) {
            topics.add(createTopic(request, template, i));
        }

        GenerateResponse response = new GenerateResponse(null, topics);
        Long taskId = saveTask(request, response, userId);
        response.setTaskId(taskId);
        updateOutputJson(taskId, response);
        return response;
    }

    public HistoryPageResponse history(int page, int pageSize, String industry, String contentGoal, Long userId) {
        int safePage = Math.max(page, 1);
        int safePageSize = Math.min(Math.max(pageSize, 1), 50);
        int offset = (safePage - 1) * safePageSize;

        List<Object> args = new ArrayList<>();
        StringBuilder where = new StringBuilder(" WHERE status = 'SUCCESS'");
        if (userId == null) {
            where.append(" AND user_id IS NULL");
        } else {
            where.append(" AND user_id = ?");
            args.add(userId);
        }
        if (StringUtils.hasText(industry)) {
            where.append(" AND industry = ?");
            args.add(industry);
        }
        if (StringUtils.hasText(contentGoal)) {
            where.append(" AND content_goal = ?");
            args.add(contentGoal);
        }

        Long total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM generation_task" + where, Long.class, args.toArray());
        args.add(safePageSize);
        args.add(offset);

        String sql = """
                SELECT id, industry, shop_name, city, content_goal, content_style, generate_count,
                       input_json, output_json, created_at
                FROM generation_task
                """ + where + " ORDER BY created_at DESC LIMIT ? OFFSET ?";

        List<HistoryRecord> records = jdbcTemplate.query(sql, historyMapper(), args.toArray());
        return new HistoryPageResponse(total == null ? 0 : total, records);
    }

    public HistoryRecord detail(Long taskId, Long userId) {
        String sql = """
                SELECT id, industry, shop_name, city, content_goal, content_style, generate_count,
                       input_json, output_json, created_at
                FROM generation_task
                WHERE id = ? AND (user_id <=> ?)
                LIMIT 1
                """;
        List<HistoryRecord> records = jdbcTemplate.query(sql, historyMapper(), taskId, userId);
        if (records.isEmpty()) {
            throw new BusinessException("生成记录不存在");
        }
        return records.get(0);
    }

    public void delete(Long taskId, Long userId) {
        int rows = jdbcTemplate.update("DELETE FROM generation_task WHERE id = ? AND (user_id <=> ?)", taskId, userId);
        if (rows == 0) {
            throw new BusinessException("生成记录不存在");
        }
    }

    private Long saveTask(GenerateRequest request, GenerateResponse response, Long userId) {
        String inputJson = writeJson(request);
        String outputJson = writeJson(response);
        KeyHolder keyHolder = new GeneratedKeyHolder();
        String sql = """
                INSERT INTO generation_task (
                    user_id, industry, shop_name, city, target_user, selling_points, content_goal, content_style,
                    generate_count, need_comment_guide, need_private_message_script, input_json, output_json,
                    status, token_usage, created_at, updated_at
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CAST(? AS JSON), CAST(? AS JSON), 'SUCCESS', 0, ?, ?)
                """;
        LocalDateTime now = LocalDateTime.now();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            if (userId == null) {
                ps.setObject(1, null);
            } else {
                ps.setLong(1, userId);
            }
            ps.setString(2, request.getIndustry());
            ps.setString(3, request.getShopName());
            ps.setString(4, request.getCity());
            ps.setString(5, request.getTargetUser());
            ps.setString(6, request.getSellingPoints());
            ps.setString(7, request.getContentGoal());
            ps.setString(8, request.getContentStyle());
            ps.setInt(9, request.getGenerateCount());
            ps.setInt(10, request.isNeedCommentGuide() ? 1 : 0);
            ps.setInt(11, request.isNeedPrivateMessageScript() ? 1 : 0);
            ps.setString(12, inputJson);
            ps.setString(13, outputJson);
            ps.setTimestamp(14, Timestamp.valueOf(now));
            ps.setTimestamp(15, Timestamp.valueOf(now));
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key == null) {
            throw new BusinessException("生成记录保存失败");
        }
        return key.longValue();
    }

    private void updateOutputJson(Long taskId, GenerateResponse response) {
        jdbcTemplate.update("UPDATE generation_task SET output_json = CAST(? AS JSON), updated_at = ? WHERE id = ?",
                writeJson(response), Timestamp.valueOf(LocalDateTime.now()), taskId);
    }

    private RowMapper<HistoryRecord> historyMapper() {
        return (rs, rowNum) -> {
            HistoryRecord record = new HistoryRecord();
            record.setTaskId(rs.getLong("id"));
            record.setIndustry(rs.getString("industry"));
            record.setShopName(rs.getString("shop_name"));
            record.setCity(rs.getString("city"));
            record.setContentGoal(rs.getString("content_goal"));
            record.setContentStyle(rs.getString("content_style"));
            record.setGenerateCount(rs.getInt("generate_count"));
            record.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            GenerateRequest input = readJson(rs.getString("input_json"), GenerateRequest.class);
            GenerateResponse output = readJson(rs.getString("output_json"), GenerateResponse.class);
            record.setInput(input);
            record.setOutput(output);
            record.setSummary(output.getTopics() == null || output.getTopics().isEmpty()
                    ? "内容包"
                    : output.getTopics().get(0).getTopicTitle());
            return record;
        };
    }

    private GeneratedTopic createTopic(GenerateRequest request, IndustryTemplate template, int index) {
        String city = StringUtils.hasText(request.getCity()) ? request.getCity() : "本地";
        String shopName = StringUtils.hasText(request.getShopName()) ? request.getShopName() : request.getIndustry();
        List<String> angles = template.getRecommendedAngles().isEmpty()
                ? List.of("避坑指南", "干货科普", "真实分享")
                : template.getRecommendedAngles();
        String angle = angles.get(index % angles.size());

        GeneratedTopic topic = new GeneratedTopic();
        topic.setTopicTitle(request.getIndustry() + angle + "：新手最容易忽略的 " + (index + 3) + " 个细节");
        topic.setContentAngle(angle);
        topic.setTargetUser(request.getTargetUser());
        topic.setPublishGoal(request.getContentGoal());
        topic.setTitles(List.of(
                city + request.getIndustry() + "老板：" + angle + "别只看价格",
                "第一次选" + request.getIndustry().replace("店", "") + "，这几个问题先问清楚",
                request.getContentStyle() + "｜" + request.getIndustry() + "新手避坑清单"
        ));
        topic.setCoverTexts(List.of(angle + "别踩这几个坑", "到店前先看这份清单"));
        topic.setBody("很多人来" + shopName + "前，最担心的不是买不到，而是不知道怎么判断是否适合自己。\n\n"
                + "如果你是" + request.getTargetUser() + "，建议先把需求说清楚：使用场景、预算范围、能接受的风格，以及以前踩过的坑。\n\n"
                + "我们在沟通时会重点看这几件事：" + request.getSellingPoints() + "。这些信息不是为了强推项目，而是让选择更稳一点。\n\n"
                + "如果你也在" + city + "找靠谱的" + request.getIndustry() + "，可以先把你的需求发来，我按你的情况给你列一份到店前问题清单。");
        topic.setTags(template.getDefaultTags().isEmpty() ? List.of("#本地生活", "#内容生成") : template.getDefaultTags());
        topic.setCommentGuide(request.isNeedCommentGuide() ? "评论区打“清单”，我发你一份" + request.getIndustry() + "到店前确认表。" : "");
        topic.setPrivateMessageScript(request.isNeedPrivateMessageScript()
                ? "你好，我看到你想了解" + request.getIndustry() + "。可以先告诉我预算、使用场景和你最担心的问题，我帮你初步判断适合的方向。"
                : "");
        return topic;
    }

    private String writeJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException exception) {
            throw new BusinessException("JSON 序列化失败");
        }
    }

    private <T> T readJson(String json, Class<T> type) {
        try {
            return objectMapper.readValue(json, type);
        } catch (JsonProcessingException exception) {
            throw new BusinessException("JSON 解析失败");
        }
    }
}
