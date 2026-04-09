package com.rewards.customerrewardsapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;
@Schema(description = "Response object containing reward details for a customer")
public class RewardResponse {

    @Schema(description = "Customer ID", example = "C1")
    private String customerId;

    @Schema(
            description = "Monthly reward points (Month -> Points)",
            example = "{\"JANUARY\": 120, \"FEBRUARY\": 80}"
    )
    private Map<String, Integer> monthlyPoints;

    @Schema(description = "Total reward points", example = "200")
    private int totalPoints;

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public Map<String, Integer> getMonthlyPoints() { return monthlyPoints; }
    public void setMonthlyPoints(Map<String, Integer> monthlyPoints) {
        this.monthlyPoints = monthlyPoints;
    }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }
}