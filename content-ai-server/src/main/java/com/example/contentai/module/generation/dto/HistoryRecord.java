package com.example.contentai.module.generation.dto;

import java.time.LocalDateTime;

public class HistoryRecord {

    private Long taskId;
    private String industry;
    private String shopName;
    private String city;
    private String contentGoal;
    private String contentStyle;
    private int generateCount;
    private LocalDateTime createdAt;
    private String summary;
    private GenerateRequest input;
    private GenerateResponse output;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getContentGoal() {
        return contentGoal;
    }

    public void setContentGoal(String contentGoal) {
        this.contentGoal = contentGoal;
    }

    public String getContentStyle() {
        return contentStyle;
    }

    public void setContentStyle(String contentStyle) {
        this.contentStyle = contentStyle;
    }

    public int getGenerateCount() {
        return generateCount;
    }

    public void setGenerateCount(int generateCount) {
        this.generateCount = generateCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public GenerateRequest getInput() {
        return input;
    }

    public void setInput(GenerateRequest input) {
        this.input = input;
    }

    public GenerateResponse getOutput() {
        return output;
    }

    public void setOutput(GenerateResponse output) {
        this.output = output;
    }
}
