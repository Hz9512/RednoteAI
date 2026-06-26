package com.example.contentai.module.generation;

import com.example.contentai.common.result.ApiResponse;
import com.example.contentai.module.auth.AuthService;
import com.example.contentai.module.auth.dto.AuthUser;
import com.example.contentai.module.generation.dto.GenerateRequest;
import com.example.contentai.module.generation.dto.GenerateResponse;
import com.example.contentai.module.generation.dto.HistoryPageResponse;
import com.example.contentai.module.generation.dto.HistoryRecord;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/content")
public class GenerationController {

    private final GenerationService generationService;
    private final AuthService authService;

    public GenerationController(GenerationService generationService, AuthService authService) {
        this.generationService = generationService;
        this.authService = authService;
    }

    @PostMapping("/generate")
    public ApiResponse<GenerateResponse> generate(
            @Valid @RequestBody GenerateRequest request,
            @RequestHeader(value = "Authorization", required = false) String token) {
        AuthUser user = authService.optionalUser(token);
        return ApiResponse.success(generationService.generate(request, user == null ? null : user.getId()));
    }

    @GetMapping("/history")
    public ApiResponse<HistoryPageResponse> history(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String contentGoal,
            @RequestHeader(value = "Authorization", required = false) String token) {
        AuthUser user = authService.optionalUser(token);
        return ApiResponse.success(generationService.history(page, pageSize, industry, contentGoal, user == null ? null : user.getId()));
    }

    @GetMapping("/detail/{taskId}")
    public ApiResponse<HistoryRecord> detail(
            @PathVariable Long taskId,
            @RequestHeader(value = "Authorization", required = false) String token) {
        AuthUser user = authService.optionalUser(token);
        return ApiResponse.success(generationService.detail(taskId, user == null ? null : user.getId()));
    }

    @DeleteMapping("/{taskId}")
    public ApiResponse<Void> delete(
            @PathVariable Long taskId,
            @RequestHeader(value = "Authorization", required = false) String token) {
        AuthUser user = authService.optionalUser(token);
        generationService.delete(taskId, user == null ? null : user.getId());
        return ApiResponse.success("删除成功");
    }
}
