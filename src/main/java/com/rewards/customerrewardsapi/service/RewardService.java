package com.rewards.customerrewardsapi.service;


import com.rewards.customerrewardsapi.dto.RewardResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(name = "Reward Service", description = "Business logic for reward calculation")
public interface RewardService {
    List<RewardResponse> getRewards();
}