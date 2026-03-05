package com.pm.expensetracker.dto;

public record UpdateExpenseTracker(
        String description,
        Double amount,
        String date,
        String status
) {
}
