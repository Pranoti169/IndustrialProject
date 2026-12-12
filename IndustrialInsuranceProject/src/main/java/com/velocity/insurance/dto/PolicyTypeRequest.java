package com.velocity.insurance.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PolicyTypeRequest {

    @NotBlank(message = "Policy type name is required")
    private String name;

    @Size(max = 500)
    private String description;

    @NotNull(message = "Base premium is required")
    @DecimalMin(value = "0.01",
            message = "Base premium must be greater than zero")
    private BigDecimal basePremium;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getBasePremium() {
        return basePremium;
    }

    public void setBasePremium(BigDecimal basePremium) {
        this.basePremium = basePremium;
    }
}
