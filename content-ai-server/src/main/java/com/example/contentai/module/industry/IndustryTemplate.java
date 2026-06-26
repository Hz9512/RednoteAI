package com.example.contentai.module.industry;

import java.util.List;

public class IndustryTemplate {

    private Long id;
    private String industryName;
    private String industryDesc;
    private List<String> targetUsers;
    private List<String> painPoints;
    private List<String> commonSellingPoints;
    private List<String> recommendedAngles;
    private List<String> defaultTags;
    private boolean recommended;

    public IndustryTemplate() {
    }

    public IndustryTemplate(Long id, String industryName, String industryDesc, List<String> targetUsers,
            List<String> painPoints, List<String> commonSellingPoints, List<String> recommendedAngles,
            List<String> defaultTags, boolean recommended) {
        this.id = id;
        this.industryName = industryName;
        this.industryDesc = industryDesc;
        this.targetUsers = targetUsers;
        this.painPoints = painPoints;
        this.commonSellingPoints = commonSellingPoints;
        this.recommendedAngles = recommendedAngles;
        this.defaultTags = defaultTags;
        this.recommended = recommended;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIndustryName() {
        return industryName;
    }

    public void setIndustryName(String industryName) {
        this.industryName = industryName;
    }

    public String getIndustryDesc() {
        return industryDesc;
    }

    public void setIndustryDesc(String industryDesc) {
        this.industryDesc = industryDesc;
    }

    public List<String> getTargetUsers() {
        return targetUsers;
    }

    public void setTargetUsers(List<String> targetUsers) {
        this.targetUsers = targetUsers;
    }

    public List<String> getPainPoints() {
        return painPoints;
    }

    public void setPainPoints(List<String> painPoints) {
        this.painPoints = painPoints;
    }

    public List<String> getCommonSellingPoints() {
        return commonSellingPoints;
    }

    public void setCommonSellingPoints(List<String> commonSellingPoints) {
        this.commonSellingPoints = commonSellingPoints;
    }

    public List<String> getRecommendedAngles() {
        return recommendedAngles;
    }

    public void setRecommendedAngles(List<String> recommendedAngles) {
        this.recommendedAngles = recommendedAngles;
    }

    public List<String> getDefaultTags() {
        return defaultTags;
    }

    public void setDefaultTags(List<String> defaultTags) {
        this.defaultTags = defaultTags;
    }

    public boolean isRecommended() {
        return recommended;
    }

    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }
}
