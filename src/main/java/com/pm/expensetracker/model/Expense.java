package com.pm.expensetracker.model;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private double amount;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private ExpenseStatus status;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Expense() {
    }

    public Expense(Category category, String description, double amount, LocalDate date, ExpenseStatus status, User user) {
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.status = ExpenseStatus.PENDING;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public ExpenseStatus getStatus() {
        return status;
    }

    public User getUser() {
        return user;
    }

    public Category getCategory() {
        return category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(ExpenseStatus status) {
        this.status = status;
    }

}
