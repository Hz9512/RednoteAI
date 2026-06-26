package com.example.contentai.module.generation.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GenerateRequest {

    @NotBlank(message = "请选择行业")
    private String industry;

    @Size(max = 40, message = "店铺名称不能超过 40 个字符")
    private String shopName;

    @Size(max = 20, message = "城市不能超过 20 个字符")
    private String city;

    @NotBlank(message = "请填写目标人群")
    @Size(max = 100, message = "目标人群不能超过 100 个字符")
    private String targetUser;

    @NotBlank(message = "请填写核心卖点")
    @Size(max = 300, message = "核心卖点不能超过 300 个字符")
    private String sellingPoints;

    @NotBlank(message = "请选择内容目标")
    private String contentGoal;

    @NotBlank(message = "请选择内容风格")
    private String contentStyle;

    @Min(value = 1, message = "生成数量至少为 1")
    @Max(value = 10, message = "生成数量不能超过 10")
    private int generateCount = 3;

    private boolean needCommentGuide = true;
    private boolean needPrivateMessageScript = true;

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

    public String getTargetUser() {
        return targetUser;
    }

    public void setTargetUser(String targetUser) {
        this.targetUser = targetUser;
    }

    public String getSellingPoints() {
        return sellingPoints;
    }

    public void setSellingPoints(String sellingPoints) {
        this.sellingPoints = sellingPoints;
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

    public boolean isNeedCommentGuide() {
        return needCommentGuide;
    }

    public void setNeedCommentGuide(boolean needCommentGuide) {
        this.needCommentGuide = needCommentGuide;
    }

    public boolean isNeedPrivateMessageScript() {
        return needPrivateMessageScript;
    }

    public void setNeedPrivateMessageScript(boolean needPrivateMessageScript) {
        this.needPrivateMessageScript = needPrivateMessageScript;
    }
}
