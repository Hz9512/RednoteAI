package com.example.contentai.module.generation.dto;

import java.util.List;

public class GeneratedTopic {

    private String topicTitle;
    private String contentAngle;
    private String targetUser;
    private String publishGoal;
    private List<String> titles;
    private List<String> coverTexts;
    private String body;
    private List<String> tags;
    private String commentGuide;
    private String privateMessageScript;

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public String getContentAngle() {
        return contentAngle;
    }

    public void setContentAngle(String contentAngle) {
        this.contentAngle = contentAngle;
    }

    public String getTargetUser() {
        return targetUser;
    }

    public void setTargetUser(String targetUser) {
        this.targetUser = targetUser;
    }

    public String getPublishGoal() {
        return publishGoal;
    }

    public void setPublishGoal(String publishGoal) {
        this.publishGoal = publishGoal;
    }

    public List<String> getTitles() {
        return titles;
    }

    public void setTitles(List<String> titles) {
        this.titles = titles;
    }

    public List<String> getCoverTexts() {
        return coverTexts;
    }

    public void setCoverTexts(List<String> coverTexts) {
        this.coverTexts = coverTexts;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getCommentGuide() {
        return commentGuide;
    }

    public void setCommentGuide(String commentGuide) {
        this.commentGuide = commentGuide;
    }

    public String getPrivateMessageScript() {
        return privateMessageScript;
    }

    public void setPrivateMessageScript(String privateMessageScript) {
        this.privateMessageScript = privateMessageScript;
    }
}
