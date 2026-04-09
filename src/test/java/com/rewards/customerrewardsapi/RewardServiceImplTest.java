package com.rewards.customerrewardsapi;



import com.rewards.customerrewardsapi.dto.RewardResponse;
import com.rewards.customerrewardsapi.model.Transaction;
import com.rewards.customerrewardsapi.repository.TransactionRepository;
import com.rewards.customerrewardsapi.service.impl.RewardServiceImpl;
import com.rewards.customerrewardsapi.util.RewardCalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    private List<Transaction> transactions;

    @BeforeEach
    void setup() {
        transactions = List.of(
                new Transaction(1L, "C1", 120, LocalDate.of(2023, 1, 10)),
                new Transaction(2L, "C1", 75, LocalDate.of(2023, 2, 5)),
                new Transaction(3L, "C2", 200, LocalDate.of(2023, 3, 15)),
                new Transaction(4L, "C2", 40, LocalDate.of(2023, 1, 20))
        );
    }

    // Positive Test
    @Test
    void testCalculateRewards_success() {
        when(repository.findAll()).thenReturn(transactions);

        List<RewardResponse> result = rewardService.getRewards();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    // Empty Data Test
    @Test
    void testNoTransactions() {
        when(repository.findAll()).thenReturn(Collections.emptyList());

        List<RewardResponse> result = rewardService.getRewards();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // Multiple Customers Test
    @Test
    void testMultipleCustomers() {
        when(repository.findAll()).thenReturn(transactions);

        List<RewardResponse> result = rewardService.getRewards();

        Set<String> customerIds = new HashSet<>();
        for (RewardResponse res : result) {
            customerIds.add(res.getCustomerId());
        }

        assertEquals(2, customerIds.size());
        assertTrue(customerIds.contains("C1"));
        assertTrue(customerIds.contains("C2"));
    }

    //  Boundary Tests
    @Test
    void testBoundaryValues() {
        assertEquals(0, RewardCalculator.calculatePoints(50));
        assertEquals(50, RewardCalculator.calculatePoints(100));
    }

    // Negative Amount Test
    @Test
    void testNegativeAmountThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            RewardCalculator.calculatePoints(-10);
        });

        assertEquals("Amount cannot be negative", exception.getMessage());
    }

    // Exact Reward Calculation Test
    @Test
    void testRewardCalculationAccuracy() {
        assertEquals(90, RewardCalculator.calculatePoints(120));
        assertEquals(25, RewardCalculator.calculatePoints(75));
        assertEquals(250, RewardCalculator.calculatePoints(200));
        assertEquals(0, RewardCalculator.calculatePoints(40));
    }
}