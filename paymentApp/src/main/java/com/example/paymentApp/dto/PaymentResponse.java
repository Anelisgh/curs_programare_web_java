package com.example.paymentApp.dto;

import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;

public class PaymentResponse {
    private PaymentType paymentType;
    private String customer;
    private double amount;
    private StatusType statusType;

    public PaymentResponse(){

    }

    public PaymentResponse(PaymentType paymentType, String customer, double amount, StatusType statusType){
        this.paymentType = paymentType;
        this.customer = customer;
        this.amount = amount;
        this.statusType = statusType;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public StatusType getStatusType() {
        return statusType;
    }

    public void setStatusType(StatusType statusType) {
        this.statusType = statusType;
    }
}
