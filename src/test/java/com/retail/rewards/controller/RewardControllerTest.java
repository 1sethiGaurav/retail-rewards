package com.retail.rewards.controller;

import com.retail.rewards.model.RewardSummary;
import com.retail.rewards.service.RewardService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class RewardControllerTest {

    @Mock
    private RewardService rewardService;

    @InjectMocks
    private RewardController rewardController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllCustomerRewards() {
        RewardSummary summary1 = new RewardSummary(1001L);
        RewardSummary summary2 = new RewardSummary(1002L);
        when(rewardService.getRewardsForAllCustomers()).thenReturn(Arrays.asList(summary1, summary2));

        ResponseEntity<List<RewardSummary>> response = rewardController.getAllCustomerRewards();
        assertEquals(200, response.getStatusCode().value());
        assertEquals(2, response.getBody().size());
    }

    @Test
    public void testGetCustomerRewardsFound() {
        RewardSummary summary = new RewardSummary(1001L);
        when(rewardService.getRewardsForCustomer(1001L)).thenReturn(summary);

        ResponseEntity<RewardSummary> response = rewardController.getCustomerRewards(1001L);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1001L, response.getBody().getCustomerId());
    }

    @Test
    public void testGetCustomerRewardsNotFound() {
        when(rewardService.getRewardsForCustomer(9999L)).thenReturn(null);

        ResponseEntity<RewardSummary> response = rewardController.getCustomerRewards(9999L);
        assertEquals(404, response.getStatusCode().value());
    }
}
