package com.retail.rewards.service;

import com.retail.rewards.model.RewardSummary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class RewardServiceTest {

    private RewardService rewardService;

    @BeforeEach
    public void setUp() {
        rewardService = new RewardService();
    }

    @Test
    public void testCalculatePoints() throws Exception {
        Method calculatePoints = RewardService.class.getDeclaredMethod("calculatePoints", Double.class);
        calculatePoints.setAccessible(true);

        assertEquals(90, calculatePoints.invoke(rewardService, 120.0));
        assertEquals(50, calculatePoints.invoke(rewardService, 100.0));
        assertEquals(30, calculatePoints.invoke(rewardService, 80.0));
        assertEquals(0, calculatePoints.invoke(rewardService, 50.0));
        assertEquals(0, calculatePoints.invoke(rewardService, 40.0));
        assertEquals(250, calculatePoints.invoke(rewardService, 200.0));
    }

    @Test
    public void testGetRewardsForCustomer() {
        RewardSummary summary = rewardService.getRewardsForCustomer(1001L);
        assertNotNull(summary);
        assertEquals(1001L, summary.getCustomerId());
        assertEquals(270, summary.getTotalPoints());
    }
}
