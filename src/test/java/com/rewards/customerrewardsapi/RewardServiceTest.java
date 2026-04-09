package com.rewards.customerrewardsapi;

import com.rewards.customerrewardsapi.service.RewardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RewardServiceTest {

    @Autowired
    private RewardService rewardService;

    @Test
    void testRewardsNotEmpty() {
        var result = rewardService.getRewards();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
}