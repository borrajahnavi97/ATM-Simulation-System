
	package com.atm;

	public class Account {

	    //  Private variables (Encapsulation)
	    private long accountNumber;
	    private int pin;
	    private double balance;

	    //  Constructor
	    public Account(long accountNumber, int pin, double balance) {
	        this.accountNumber = accountNumber;
	        this.pin = pin;
	        this.balance = balance;
	    }

	    //  Getters (Controlled Access)
	    public long getAccountNumber() {
	        return accountNumber;
	    }

	    public int getPin() {
	        return pin;
	    }

	    public double getBalance() {
	        return balance;
	    }

	    //  Deposit Method
	    public void deposit(double amount) throws Exception {
	        if (amount <= 0) {
	            throw new Exception("Invalid deposit amount");
	        }
	        balance += amount;
	    }

	    //  Withdraw Method
	    public void withdraw(double amount) throws Exception {
	        if (amount <= 0) {
	            throw new Exception("Invalid withdrawal amount");
	        }

	        if (amount > balance) {
	            throw new Exception("Insufficient balance");
	        }

	        balance -= amount;
	    }
	}

