package com.example.spring.core.project.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountProperties {
    private final BigDecimal defaultAmount;
    private final BigDecimal commissionRate;

    public AccountProperties(
            @Value("${account.default-amount}") BigDecimal defaultAmount,
            @Value("${account.transfer-commission}") BigDecimal commissionRate
    ) {
        this.defaultAmount = defaultAmount;
        this.commissionRate = commissionRate;
    }

    public BigDecimal getDefaultAmount() {
        return defaultAmount;
    }

    public BigDecimal getCommissionRate() {
        return commissionRate;
    }
}
