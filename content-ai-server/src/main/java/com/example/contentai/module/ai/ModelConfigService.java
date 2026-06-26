package com.example.contentai.module.ai;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class ModelConfigService {

    private final JdbcTemplate jdbcTemplate;

    public ModelConfigService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ModelConfig defaultConfig() {
        String sql = """
                SELECT model_name, api_base_url, model_id, status, temperature, max_tokens
                FROM ai_model_config
                WHERE status = 1
                ORDER BY is_default DESC, id ASC
                LIMIT 1
                """;
        return jdbcTemplate.query(sql, rs -> {
            if (!rs.next()) {
                return new ModelConfig("Mock Local Writer", "mock://local", "mock-local-content-writer", true, 0.7, 4000);
            }
            return new ModelConfig(
                    rs.getString("model_name"),
                    rs.getString("api_base_url"),
                    rs.getString("model_id"),
                    rs.getInt("status") == 1,
                    rs.getDouble("temperature"),
                    rs.getInt("max_tokens")
            );
        });
    }
}
