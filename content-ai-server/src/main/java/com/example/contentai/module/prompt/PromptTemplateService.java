package com.example.contentai.module.prompt;

import com.example.contentai.common.exception.BusinessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PromptTemplateService {

    private final JdbcTemplate jdbcTemplate;

    public PromptTemplateService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<PromptTemplate> list() {
        String sql = """
                SELECT id, template_name, template_type, prompt_content, output_format, version, status, updated_at
                FROM prompt_template
                ORDER BY updated_at DESC, id DESC
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> new PromptTemplate(
                rs.getLong("id"),
                rs.getString("template_name"),
                rs.getString("template_type"),
                rs.getString("prompt_content"),
                rs.getString("output_format"),
                rs.getString("version"),
                rs.getInt("status"),
                rs.getTimestamp("updated_at").toLocalDateTime()
        ));
    }

    public PromptTemplate save(PromptTemplate template) {
        if (template.getId() == null) {
            String sql = """
                    INSERT INTO prompt_template (
                        template_name, template_type, prompt_content, output_format, version, status, created_at, updated_at
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                    """;
            LocalDateTime now = LocalDateTime.now();
            jdbcTemplate.update(sql,
                    template.getTemplateName(),
                    template.getTemplateType(),
                    template.getPromptContent(),
                    template.getOutputFormat() == null ? "json" : template.getOutputFormat(),
                    template.getVersion(),
                    template.getStatus(),
                    Timestamp.valueOf(now),
                    Timestamp.valueOf(now));
            return list().get(0);
        }

        String sql = """
                UPDATE prompt_template
                SET template_name = ?, template_type = ?, prompt_content = ?, output_format = ?,
                    version = ?, status = ?, updated_at = ?
                WHERE id = ?
                """;
        int rows = jdbcTemplate.update(sql,
                template.getTemplateName(),
                template.getTemplateType(),
                template.getPromptContent(),
                template.getOutputFormat() == null ? "json" : template.getOutputFormat(),
                template.getVersion(),
                template.getStatus(),
                Timestamp.valueOf(LocalDateTime.now()),
                template.getId());
        if (rows == 0) {
            throw new BusinessException("提示词模板不存在");
        }
        return template;
    }
}
