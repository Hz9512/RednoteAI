package com.example.contentai.module.prompt;

import java.time.LocalDateTime;

public class PromptTemplate {

    private Long id;
    private String templateName;
    private String templateType;
    private String promptContent;
    private String outputFormat;
    private String version;
    private int status;
    private LocalDateTime updatedAt;

    public PromptTemplate() {
    }

    public PromptTemplate(Long id, String templateName, String templateType, String promptContent,
            String outputFormat, String version, int status, LocalDateTime updatedAt) {
        this.id = id;
        this.templateName = templateName;
        this.templateType = templateType;
        this.promptContent = promptContent;
        this.outputFormat = outputFormat;
        this.version = version;
        this.status = status;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getTemplateType() {
        return templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }

    public String getPromptContent() {
        return promptContent;
    }

    public void setPromptContent(String promptContent) {
        this.promptContent = promptContent;
    }

    public String getOutputFormat() {
        return outputFormat;
    }

    public void setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
