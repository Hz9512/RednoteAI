package com.example.contentai.module.ai;

public class ModelConfig {

    private String modelName;
    private String apiBaseUrl;
    private String modelId;
    private boolean enabled;
    private double temperature;
    private int maxTokens;

    public ModelConfig() {
    }

    public ModelConfig(String modelName, String apiBaseUrl, String modelId, boolean enabled, double temperature, int maxTokens) {
        this.modelName = modelName;
        this.apiBaseUrl = apiBaseUrl;
        this.modelId = modelId;
        this.enabled = enabled;
        this.temperature = temperature;
        this.maxTokens = maxTokens;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getApiBaseUrl() {
        return apiBaseUrl;
    }

    public void setApiBaseUrl(String apiBaseUrl) {
        this.apiBaseUrl = apiBaseUrl;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getMaxTokens() {
        return maxTokens;
    }

    public void setMaxTokens(int maxTokens) {
        this.maxTokens = maxTokens;
    }
}
