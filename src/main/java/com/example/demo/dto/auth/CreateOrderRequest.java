package com.example.demo.dto.auth;

/** Optional body for Razorpay order create; server fills defaults if omitted. */
public class CreateOrderRequest {

    /** Amount in smallest currency unit (e.g. paise for INR). Default 50000 (= ₹500). */
    private Long amount;
    private String currency;
    private String receipt;

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }
}
