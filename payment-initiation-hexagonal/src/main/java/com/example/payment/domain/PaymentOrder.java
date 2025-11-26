package com.example.payment.domain;

import java.util.Objects;

public class PaymentOrder {
    private String id;
    private String instructionId;
    private String debtorAccount;
    private String creditorAccount;
    private double amount;
    private String currency;
    private PaymentStatus status = PaymentStatus.PENDING;

    public enum PaymentStatus { PENDING, PROCESSING, COMPLETED, FAILED }

    public PaymentOrder() {}

    public PaymentOrder(String id, String instructionId, String debtorAccount, String creditorAccount, double amount, String currency) {
        this.id = id;
        this.instructionId = instructionId;
        this.debtorAccount = debtorAccount;
        this.creditorAccount = creditorAccount;
        this.amount = amount;
        this.currency = currency;
        this.status = PaymentStatus.PENDING;
    }

    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getInstructionId() { return instructionId; }
    public void setInstructionId(String instructionId) { this.instructionId = instructionId; }
    public String getDebtorAccount() { return debtorAccount; }
    public void setDebtorAccount(String debtorAccount) { this.debtorAccount = debtorAccount; }
    public String getCreditorAccount() { return creditorAccount; }
    public void setCreditorAccount(String creditorAccount) { this.creditorAccount = creditorAccount; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PaymentOrder)) return false;
        PaymentOrder that = (PaymentOrder) o;
        return Double.compare(that.amount, amount) == 0 && Objects.equals(id, that.id) &&
                Objects.equals(instructionId, that.instructionId);
    }
    @Override
    public int hashCode() { return Objects.hash(id, instructionId, amount); }
}
