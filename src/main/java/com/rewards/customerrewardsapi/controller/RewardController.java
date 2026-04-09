package com.rewards.customerrewardsapi.controller;

import com.rewards.customerrewardsapi.dto.RewardResponse;
import com.rewards.customerrewardsapi.service.RewardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@Tag(name = "Reward API", description = "APIs for calculating customer reward points")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @Operation(
            summary = "Get reward points",
            description = "Calculates monthly and total reward points for all customers"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved rewards"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public List<RewardResponse> getRewards() {
        return rewardService.getRewards();
    }
}