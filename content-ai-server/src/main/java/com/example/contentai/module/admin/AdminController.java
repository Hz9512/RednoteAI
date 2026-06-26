package com.example.contentai.module.admin;

import com.example.contentai.common.result.ApiResponse;
import com.example.contentai.module.ai.ModelConfig;
import com.example.contentai.module.ai.ModelConfigService;
import com.example.contentai.module.prompt.PromptTemplate;
import com.example.contentai.module.prompt.PromptTemplateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final PromptTemplateService promptTemplateService;
    private final ModelConfigService modelConfigService;

    public AdminController(PromptTemplateService promptTemplateService, ModelConfigService modelConfigService) {
        this.promptTemplateService = promptTemplateService;
        this.modelConfigService = modelConfigService;
    }

    @GetMapping("/prompt/templates")
    public ApiResponse<List<PromptTemplate>> promptTemplates() {
        return ApiResponse.success(promptTemplateService.list());
    }

    @PostMapping("/prompt/templates")
    public ApiResponse<PromptTemplate> savePromptTemplate(@RequestBody PromptTemplate template) {
        return ApiResponse.success(promptTemplateService.save(template));
    }

    @GetMapping("/model/config")
    public ApiResponse<ModelConfig> modelConfig() {
        return ApiResponse.success(modelConfigService.defaultConfig());
    }
}
