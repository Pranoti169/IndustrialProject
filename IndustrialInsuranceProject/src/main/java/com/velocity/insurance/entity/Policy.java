package com.velocity.insurance.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "policies")
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_type_id", nullable = false)
    private PolicyType policyType;

    @NotBlank(message = "Policy name is required")
    @Column(name = "policy_name", nullable = false)
    private String policyName;

    @NotNull(message = "Coverage amount is required")
    @DecimalMin(value = "0.00",
            inclusive = false,
            message = "Coverage amount must be greater than zero")
    @Column(name = "coverage_amount",
            nullable = false,
            precision = 15,
            scale = 2)
    private BigDecimal coverageAmount;

    @NotNull(message = "Duration is required")
    @Min(value = 1,
            message = "Duration must be at least 1 year")
    @Column(name = "duration_in_years", nullable = false)
    private Integer durationInYears;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PolicyType getPolicyType() {
        return policyType;
    }

    public void setPolicyType(PolicyType policyType) {
        this.policyType = policyType;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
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
}
