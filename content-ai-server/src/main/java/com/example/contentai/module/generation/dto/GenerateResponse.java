package com.example.contentai.module.generation.dto;

import java.util.List;

public class GenerateResponse {

    private Long taskId;
    private List<GeneratedTopic> topics;

    public GenerateResponse() {
    }

    public GenerateResponse(Long taskId, List<GeneratedTopic> topics) {
        this.taskId = taskId;
        this.topics = topics;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public List<GeneratedTopic> getTopics() {
        return topics;
    }

    public void setTopics(List<GeneratedTopic> topics) {
        this.topics = topics;
    }
}
