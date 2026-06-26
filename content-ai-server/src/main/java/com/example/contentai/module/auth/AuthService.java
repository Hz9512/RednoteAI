package com.example.contentai.module.auth;

import com.example.contentai.common.exception.BusinessException;
import com.example.contentai.module.auth.dto.AuthResponse;
import com.example.contentai.module.auth.dto.AuthUser;
import com.example.contentai.module.auth.dto.LoginRequest;
import com.example.contentai.module.auth.dto.RegisterRequest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordHasher passwordHasher;
    private final Map<String, AuthUser> sessions = new ConcurrentHashMap<>();

    public AuthService(JdbcTemplate jdbcTemplate, PasswordHasher passwordHasher) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordHasher = passwordHasher;
    }

    public AuthResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        String phone = request.getPhone().trim();
        String email = StringUtils.hasText(request.getEmail()) ? request.getEmail().trim() : null;
        String password = passwordHasher.hash(request.getPassword());
        try {
            jdbcTemplate.update("""
                    INSERT INTO `user` (username, phone, email, password, status)
                    VALUES (?, ?, ?, ?, 1)
                    """, username, phone, email, password);
        } catch (DuplicateKeyException exception) {
            throw new BusinessException("手机号或邮箱已被注册");
        }
        return loginByUser(loadByAccount(phone));
    }

    public AuthResponse login(LoginRequest request) {
        UserRow user = loadByAccount(request.getAccount());
        if (!passwordHasher.verify(request.getPassword(), user.password())) {
            throw new BusinessException("账号或密码不正确");
        }
        return loginByUser(user);
    }

    public AuthUser currentUser(String token) {
        if (!StringUtils.hasText(token)) {
            throw new BusinessException("请先登录");
        }
        AuthUser user = sessions.get(cleanToken(token));
        if (user == null) {
            throw new BusinessException("登录已失效，请重新登录");
        }
        return user;
    }

    public AuthUser optionalUser(String token) {
        if (!StringUtils.hasText(token)) {
            return null;
        }
        return sessions.get(cleanToken(token));
    }

    public void logout(String token) {
        if (StringUtils.hasText(token)) {
            sessions.remove(cleanToken(token));
        }
    }

    private AuthResponse loginByUser(UserRow row) {
        AuthUser user = new AuthUser(row.id(), row.username(), row.phone(), row.email());
        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, user);
        return new AuthResponse(token, user);
    }

    private UserRow loadByAccount(String account) {
        if (!StringUtils.hasText(account)) {
            throw new BusinessException("请输入账号");
        }
        List<UserRow> users = jdbcTemplate.query("""
                SELECT id, username, phone, email, password
                FROM `user`
                WHERE status = 1 AND (username = ? OR phone = ? OR email = ?)
                LIMIT 1
                """, this::mapUser, account.trim(), account.trim(), account.trim());
        if (users.isEmpty()) {
            throw new BusinessException("账号或密码不正确");
        }
        return users.get(0);
    }

    private UserRow mapUser(ResultSet rs, int rowNum) throws SQLException {
        return new UserRow(
                rs.getLong("id"),
                rs.getString("username"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("password")
        );
    }

    private String cleanToken(String token) {
        return token.replace("Bearer ", "").trim();
    }

    private record UserRow(Long id, String username, String phone, String email, String password) {
    }
}
