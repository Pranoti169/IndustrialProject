package com.velocity.insurance.dto;

import java.math.BigDecimal;
import java.util.List;

public class PolicyDetailResponse {

    private Long policyId;
    private String policyName;
    private String category;
    private BigDecimal coverageAmount;
    private Integer durationInYears;
    private Integer viewCount;
    private List<String> terms;

    public PolicyDetailResponse() {
    }

    public PolicyDetailResponse(Long policyId, String policyName, String category,
                                BigDecimal coverageAmount, Integer durationInYears,
                                Integer viewCount, List<String> terms) {
        this.policyId = policyId;
        this.policyName = policyName;
        this.category = category;
        this.coverageAmount = coverageAmount;
        this.durationInYears = durationInYears;
        this.viewCount = viewCount;
        this.terms = terms;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Long policyId) {
        this.policyId = policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(BigDecimal coverageAmount) {
        this.coverageAmount = coverageAmount;
    }

    public Integer getDurationInYears() {
        return durationInYears;
    }

    public void setDurationInYears(Integer durationInYears) {
        this.durationInYears = durationInYears;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public List<String> getTerms() {
        return terms;
    }

    public void setTerms(List<String> terms) {
        this.terms = terms;
    }
}