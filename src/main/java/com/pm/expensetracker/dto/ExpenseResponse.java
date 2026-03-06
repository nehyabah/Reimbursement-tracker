package com.pm.expensetracker.dto;

import java.time.LocalDate;

public record ExpenseResponse(Long id,
                              String description,
                              double amount,
                              LocalDate date,
                              String status,
                              String userName,
                              String categoryName) {
}
