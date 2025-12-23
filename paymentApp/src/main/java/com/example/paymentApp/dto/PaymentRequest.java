package com.example.paymentApp.dto;

import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class PaymentRequest {
    @NotNull
    private PaymentType paymentType;
    @NotNull
    @Size(max=200)
    private String customer;
    @NotNull
    @Positive
    private double amount;
    @NotNull
    private StatusType statusType;

    public PaymentRequest() {}

    public PaymentRequest(PaymentType paymentType, String customer, double amount, StatusType statusType){
        this.paymentType = paymentType;
        this.customer = customer;
        this.amount = amount;
        this.statusType = statusType;
    }

    public @NotNull PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(@NotNull PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public @NotNull @Size(max = 200) String getCustomer() {
        return customer;
    }

    public void setCustomer(@NotNull @Size(max = 200) String customer) {
        this.customer = customer;
    }

    @NotNull
    @Positive
    public double getAmount() {
        return amount;
    }

    public void setAmount(@NotNull @Positive double amount) {
        this.amount = amount;
    }

    public @NotNull StatusType getStatusType() {
        return statusType;
    }

    public void setStatusType(@NotNull StatusType statusType) {
        this.statusType = statusType;
    }
}
