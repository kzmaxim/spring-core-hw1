package com.tkachev.models;



public class Account {
    private static Long currentUserId = 0L;
    private Long id;
    private Long userId;

    private Double moneyAmount;

    public Account() {
        this.id = ++currentUserId;
    }

    public Account(Long userId, Double moneyAmount) {
        this.id = ++currentUserId;
        this.userId = userId;
        this.moneyAmount = moneyAmount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(Double moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", moneyAmount=" + moneyAmount +
                '}';
    }
}
