package com.example.spring.core.project.account;

import java.math.BigDecimal;

public class Account {

    private final int id;

    private final int userId;

    private BigDecimal deposit;

    public Account(
            int id,
            int userId,
            BigDecimal deposit) {
        this.id = id;
        this.userId = userId;
        this.deposit = deposit;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }

    public void setDeposit(BigDecimal deposit) {
        this.deposit = deposit;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", deposit=" + deposit +
                '}';
    }
}
