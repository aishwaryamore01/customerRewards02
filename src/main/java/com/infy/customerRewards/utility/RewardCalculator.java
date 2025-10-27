package com.infy.customerRewards.utility;

import com.infy.customerRewards.dto.TransactionDTO;
import com.infy.customerRewards.entity.Transaction;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RewardCalculator {

    private final ModelMapper modelMapper;

    public RewardCalculator(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public RewardCalculationResult calculateRewards(List<Transaction> transactions) {
        Map<String, Integer> monthlyRewards = new HashMap<>();
        List<TransactionDTO> transactionDTOs = new ArrayList<>();
        int totalRewards = 0;

        for (Transaction transaction : transactions) {
            int points = calculatePoints(transaction.getAmount());
            totalRewards += points;

            String monthKey = YearMonth.from(transaction.getDate()).toString();
            monthlyRewards.put(monthKey, monthlyRewards.getOrDefault(monthKey, 0) + points);

            TransactionDTO dto = modelMapper.map(transaction, TransactionDTO.class);
            dto.setRewardPoints(points);
            transactionDTOs.add(dto);
        }

        return new RewardCalculationResult(transactionDTOs, monthlyRewards, totalRewards);
    }

    public int calculatePoints(double amount) {
        if (amount <= 50) return 0;
        if (amount <= 100) return (int) (amount - 50);
        return (int) ((amount - 100) * 2 + 50);
    }

    // Record to hold reward calculation results
    public record RewardCalculationResult(
        List<TransactionDTO> transactionDTOs,
        Map<String, Integer> monthlyRewards,
        int totalRewards
    ) {}
}