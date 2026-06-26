package com.example.contentai.module.industry;

import com.example.contentai.common.result.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/industry")
public class IndustryController {

    private final IndustryService industryService;

    public IndustryController(IndustryService industryService) {
        this.industryService = industryService;
    }

    @GetMapping("/list")
    public ApiResponse<List<IndustryTemplate>> list() {
        return ApiResponse.success(industryService.list());
    }
}
