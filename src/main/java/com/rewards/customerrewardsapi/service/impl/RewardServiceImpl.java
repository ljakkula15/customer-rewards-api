package com.rewards.customerrewardsapi.service.impl;



import com.rewards.customerrewardsapi.dto.RewardResponse;
import com.rewards.customerrewardsapi.model.Transaction;
import com.rewards.customerrewardsapi.repository.TransactionRepository;
import com.rewards.customerrewardsapi.service.RewardService;
import com.rewards.customerrewardsapi.util.RewardCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RewardServiceImpl implements RewardService {

    @Autowired
    private TransactionRepository repository;

    @Override
    public List<RewardResponse> getRewards() {

        List<Transaction> transactions = repository.findAll();

        Map<String, Map<String, Integer>> data = new HashMap<>();

        for (Transaction txn : transactions) {

            int points = RewardCalculator.calculatePoints(txn.getAmount());
            String month = txn.getDate().getMonth().toString();

            data.computeIfAbsent(txn.getCustomerId(), k -> new HashMap<>())
                    .merge(month, points, Integer::sum);
        }

        List<RewardResponse> responses = new ArrayList<>();

        for (Map.Entry<String, Map<String, Integer>> entry : data.entrySet()) {

            RewardResponse res = new RewardResponse();
            res.setCustomerId(entry.getKey());
            res.setMonthlyPoints(entry.getValue());

            int total = entry.getValue()
                    .values()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            res.setTotalPoints(total);

            responses.add(res);
        }

        return responses;
    }
}
