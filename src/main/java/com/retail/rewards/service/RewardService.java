package com.retail.rewards.service;

import com.retail.rewards.model.RewardSummary;
import com.retail.rewards.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RewardService {

    // Using a mock data set as requested by the assignment
    private List<Transaction> transactions = new ArrayList<>();

    public RewardService() {
        // Setup mock transactions for 3 months
        LocalDate now = LocalDate.now();
        LocalDate lastMonth = now.minusMonths(1);
        LocalDate twoMonthsAgo = now.minusMonths(2);

        transactions.add(new Transaction(1L, 1001L, 120.0, now));
        transactions.add(new Transaction(2L, 1001L, 80.0, lastMonth));
        transactions.add(new Transaction(3L, 1001L, 40.0, twoMonthsAgo));
        transactions.add(new Transaction(4L, 1001L, 150.0, lastMonth));

        transactions.add(new Transaction(5L, 1002L, 200.0, now));
        transactions.add(new Transaction(6L, 1002L, 50.0, now));
        transactions.add(new Transaction(7L, 1002L, 90.0, twoMonthsAgo));
    }

    public List<RewardSummary> getRewardsForAllCustomers() {
        Map<Long, RewardSummary> summaryMap = new HashMap<>();

        for (Transaction transaction : transactions) {
            Long customerId = transaction.getCustomerId();
            RewardSummary summary = summaryMap.computeIfAbsent(customerId, RewardSummary::new);

            int points = calculatePoints(transaction.getAmount());
            String monthKey = transaction.getTransactionDate().getMonth().name() + " "
                    + transaction.getTransactionDate().getYear();

            summary.addPoints(monthKey, points);
        }

        return new ArrayList<>(summaryMap.values());
    }

    public RewardSummary getRewardsForCustomer(Long customerId) {
        List<RewardSummary> allRewards = getRewardsForAllCustomers();
        return allRewards.stream()
                .filter(r -> r.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }

    private int calculatePoints(Double amount) {
        int points = 0;
        int amt = amount.intValue(); // Assuming dollars only or rounding down cents as implied by the assignment
                                     // (e.g. 120)

        if (amt > 100) {
            points += 2 * (amt - 100);
            points += 50; // 1 point for every dollar between 50 and 100
        } else if (amt > 50) {
            points += 1 * (amt - 50);
        }

        return points;
    }
}
