package com.retail.rewards.controller;

import com.retail.rewards.model.RewardSummary;
import com.retail.rewards.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    @Autowired
    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping("/customers")
    public ResponseEntity<List<RewardSummary>> getAllCustomerRewards() {
        List<RewardSummary> summaries = rewardService.getRewardsForAllCustomers();
        return ResponseEntity.ok(summaries);
    }

    @GetMapping("/customers/{customerId}")
    public ResponseEntity<RewardSummary> getCustomerRewards(@PathVariable Long customerId) {
        RewardSummary summary = rewardService.getRewardsForCustomer(customerId);
        if (summary != null) {
            return ResponseEntity.ok(summary);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
