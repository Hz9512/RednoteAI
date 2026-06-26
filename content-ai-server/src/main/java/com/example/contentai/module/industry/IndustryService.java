package com.example.contentai.module.industry;

import com.example.contentai.common.exception.BusinessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

@Service
public class IndustryService {

    private final JdbcTemplate jdbcTemplate;

    public IndustryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<IndustryTemplate> list() {
        String sql = """
                SELECT id, industry_name, industry_desc, pain_points, common_selling_points,
                       default_tags, recommended_angles
                FROM industry_template
                WHERE status = 1
                ORDER BY id ASC
                """;
        return jdbcTemplate.query(sql, this::mapTemplate);
    }

    public IndustryTemplate findByName(String industryName) {
        String sql = """
                SELECT id, industry_name, industry_desc, pain_points, common_selling_points,
                       default_tags, recommended_angles
                FROM industry_template
                WHERE status = 1 AND industry_name = ?
                LIMIT 1
                """;
        List<IndustryTemplate> result = jdbcTemplate.query(sql, this::mapTemplate, industryName);
        if (result.isEmpty()) {
            throw new BusinessException("暂不支持该行业模板");
        }
        return result.get(0);
    }

    private IndustryTemplate mapTemplate(ResultSet rs, int rowNum) throws SQLException {
        IndustryTemplate template = new IndustryTemplate();
        template.setId(rs.getLong("id"));
        template.setIndustryName(rs.getString("industry_name"));
        template.setIndustryDesc(rs.getString("industry_desc"));
        template.setPainPoints(splitLines(rs.getString("pain_points")));
        template.setCommonSellingPoints(splitLines(rs.getString("common_selling_points")));
        template.setRecommendedAngles(splitLines(rs.getString("recommended_angles")));
        template.setDefaultTags(splitTags(rs.getString("default_tags")));
        template.setTargetUsers(targetUsersFor(template.getIndustryName()));
        template.setRecommended(rowNum == 0);
        return template;
    }

    private List<String> targetUsersFor(String industryName) {
        return switch (industryName) {
            case "眼镜店" -> List.of("学生党", "上班族", "第一次配镜用户", "高度近视用户");
            case "美甲店" -> List.of("通勤女性", "新娘", "节日造型用户", "学生党");
            case "餐饮店" -> List.of("同城吃货", "情侣约会", "朋友聚餐", "家庭聚会");
            case "摄影工作室" -> List.of("写真用户", "证件照用户", "情侣拍摄", "毕业生");
            case "宠物店" -> List.of("新手养宠人", "猫狗主人", "附近社区用户");
            case "健身私教" -> List.of("减脂用户", "健身新手", "体态改善用户", "久坐上班族");
            case "装修设计" -> List.of("新房业主", "旧房改造用户", "小户型业主");
            case "家政清洁" -> List.of("上班族家庭", "新房入住用户", "租房用户", "老人家庭");
            default -> List.of("本地潜在客户", "有明确需求的用户");
        };
    }

    private List<String> splitLines(String value) {
        if (!StringUtils.hasText(value)) {
            return List.of();
        }
        return Arrays.stream(value.split("\\r?\\n"))
                .map(String::trim)
                .filter(StringUtils::hasText)
                .toList();
    }

    private List<String> splitTags(String value) {
        if (!StringUtils.hasText(value)) {
            return List.of();
        }
        return Arrays.stream(value.split("\\s+"))
                .map(String::trim)
                .filter(StringUtils::hasText)
                .toList();
    }
}
