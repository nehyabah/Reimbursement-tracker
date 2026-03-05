package com.pm.expensetracker.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateExpenseRequest(
        @NotBlank (message = "description is required")
        String description,

        @Min(value = 1, message = "Amount must be at least 1")
        double amount,

        @NotBlank(message = "date is required")
        String date,

        @NotBlank(message = "User ID is required")
        Long userId,

        @NotBlank(message = "Category ID is required")
        Long categoryId
) {
}
