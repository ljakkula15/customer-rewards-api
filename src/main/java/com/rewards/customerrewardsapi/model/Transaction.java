package com.rewards.customerrewardsapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transactions") // ✅ IMPORTANT FIX
@Schema(description = "Transaction entity representing a customer purchase")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Transaction ID", example = "1")
    private Long id;

    @Schema(description = "Customer ID", example = "C1")
    private String customerId;

    @Schema(description = "Transaction amount", example = "120")
    private double amount;

    @Schema(description = "Transaction date", example = "2023-01-10")
    private LocalDate date;

    public Transaction() {}

    public Transaction(Long id, String customerId, double amount, LocalDate date) {
        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
        this.date = date;
    }

    public Long getId() { return id; }
    public String getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }

    public void setId(Long id) { this.id = id; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(LocalDate date) { this.date = date; }
}