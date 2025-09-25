package com.example.common.model;

import java.io.Serializable;

public class PaymentRequest implements Serializable {

    private String orderId;
    private double amount;
    private String currency;
    private String customerId;

    public PaymentRequest() {
    }

    public PaymentRequest(String orderId, double amount, String currency, String customerId) {
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.customerId = customerId;
    }

    // --- Getters e Setters ---
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return "PaymentRequest{" +
                "orderId='" + orderId + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", customerId='" + customerId + '\'' +
                '}';
    }
}
