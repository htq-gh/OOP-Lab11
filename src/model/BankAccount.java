package model;

import exceptions.*;

public class BankAccount {
    private String customerName;
    private Long accountNumber;
    private long userId;
    private String userPassword;
    private Double accountBalance;

    public BankAccount(String customerName, Long accountNumber, long userId, String userPassword) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.userId = userId;
        setUserPassword(userPassword);
        this.accountBalance = 0.0;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        if (userPassword == null || userPassword.length() < 8 || !userPassword.matches(".*[0-9].*"))
            throw new IncorrectPasswordException("Invalid Password");
        this.userPassword=userPassword;
    }

    public Double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(Double accountBalance) {
        if (accountBalance == null || !Double.isFinite(accountBalance) || accountBalance < 0)
            throw new IllegalAmountException("Invalid balance");
        this.accountBalance = accountBalance;
    }

    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0)
            throw new IllegalAmountException("Invalid deposit amount");
        this.setAccountBalance(this.accountBalance + amount);
    }

    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0)
            throw new IllegalAmountException("Invalid withdrawal amount");
        else if (amount > this.accountBalance)
            throw new InsufficientFundsException("Insufficient funds");

        this.accountBalance -= amount;
    }
}