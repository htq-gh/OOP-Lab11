package model;

import exceptions.*;
import java.time.LocalDate;

public class CheckingAccount extends BankAccount {
    private double dailyWithdrawalLimit = 300;
    private double withdrawnToday = 0;
    private LocalDate lastWithdrawalDate = LocalDate.now();

    public CheckingAccount(String customerName, Long accountNumber, Long userId, String userPassword) {
        super(customerName, accountNumber, userId, userPassword);
    }

    public double getDailyWithdrawalLimit() {
        return this.dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(double dailyWithdrawalLimit) {
        if (!Double.isFinite((dailyWithdrawalLimit)) || dailyWithdrawalLimit < 0)
            throw new IllegalAmountException("Invalid withdrawal limit");

        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (!this.lastWithdrawalDate.equals(LocalDate.now())) {
            this.withdrawnToday = 0;
            this.lastWithdrawalDate = LocalDate.now();
        }
        else if (this.withdrawnToday + amount > this.dailyWithdrawalLimit)
            throw new WithdrawalLimitException("Daily withdrawal limit exceeded");

        super.withdraw(amount);
        this.withdrawnToday += amount;
    }
}