package com.example.paymentApp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name="payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Enumerated(EnumType.STRING)
    @Column(name="type", nullable=false)
    private PaymentType paymentType;
    private String customer;
    @Positive
    private double amount;
    @Enumerated(EnumType.STRING)
    @Column(name="status", nullable=false)
    private StatusType statusType;

    public Payment(){
    }

    public Payment(long id, PaymentType paymentType, String customer, double amount, StatusType statusType) {
        this.id = id;
        this.paymentType = paymentType;
        this.customer = customer;
        this.amount = amount;
        this.statusType = statusType;
    }

    public Payment(PaymentType paymentType, String customer, double amount, StatusType statusType) {
        this.paymentType = paymentType;
        this.customer = customer;
        this.amount = amount;
        this.statusType = statusType;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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
