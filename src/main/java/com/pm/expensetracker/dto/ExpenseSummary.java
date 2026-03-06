package com.pm.expensetracker.dto;

import java.util.Map;

public record ExpenseSummary(
        String userName,
        int totalExpenses,
        double totalAmount,
        Map<String, Double>byCategory
) {
}
