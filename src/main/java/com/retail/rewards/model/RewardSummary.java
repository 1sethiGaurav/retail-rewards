package com.retail.rewards.model;

import java.util.HashMap;
import java.util.Map;

public class RewardSummary {
    private Long customerId;
    private int totalPoints;
    private Map<String, Integer> monthlyPoints;

    public RewardSummary() {
        this.monthlyPoints = new HashMap<>();
    }

    public RewardSummary(Long customerId) {
        this.customerId = customerId;
        this.totalPoints = 0;
        this.monthlyPoints = new HashMap<>();
    }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }

    public Map<String, Integer> getMonthlyPoints() { return monthlyPoints; }
    public void setMonthlyPoints(Map<String, Integer> monthlyPoints) { this.monthlyPoints = monthlyPoints; }
    
    public void addPoints(String month, int points) {
        this.totalPoints += points;
        this.monthlyPoints.put(month, this.monthlyPoints.getOrDefault(month, 0) + points);
    }
}
