
	package com.atm;

	import java.util.*;
	import java.io.*;

	public class ATMSystem {

	    static HashMap<Long, Account> accounts = new HashMap<>();
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        loadAccounts();

	        while (true) {
	            System.out.println("\n1. Create Account");
	            System.out.println("2. Login");
	            System.out.println("3. Save Accounts");
	            System.out.println("4. Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    createAccount();
	                    break;

	                case 2:
	                    login();
	                    break;

	                case 3:
	                    saveAccounts();
	                    break;

	                case 4:
	                    System.out.println("Thank you!");
	                    return;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }

	    // Create Account
	    static void createAccount() {
	        System.out.print("Enter Account Number: ");
	        long accNo = sc.nextLong();

	        if (accounts.containsKey(accNo)) {
	            System.out.println("Account already exists!");
	            return;
	        }

	        System.out.print("Enter PIN: ");
	        int pin = sc.nextInt();

	        System.out.print("Enter Balance: ");
	        double balance = sc.nextDouble();

	        accounts.put(accNo, new Account(accNo, pin, balance));
	        log("Account created: " + accNo);

	        System.out.println("Account created successfully!");
	    }

	    // Login
	    static void login() {
	        System.out.print("Enter Account Number: ");
	        long accNo = sc.nextLong();

	        System.out.print("Enter PIN: ");
	        int pin = sc.nextInt();

	        Account acc = accounts.get(accNo);

	        if (acc != null && acc.getPin() == pin) {
	            log("Login success: " + accNo);
	            System.out.println("Login successful!");
	            menu(acc);
	        } else {
	            log("Login failed: " + accNo);
	            System.out.println("Invalid account or PIN!");
	        }
	    }

	    // Menu
	    static void menu(Account acc) {
	        while (true) {
	            System.out.println("\n1. Balance");
	            System.out.println("2. Deposit");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            try {
	                switch (choice) {

	                    case 1:
	                        System.out.println("Balance: ₹" + acc.getBalance());
	                        break;

	                    case 2:
	                        System.out.print("Enter amount: ");
	                        double dep = sc.nextDouble();
	                        acc.deposit(dep);
	                        log("Deposit " + dep + " to " + acc.getAccountNumber());
	                        break;

	                    case 3:
	                        System.out.print("Enter amount: ");
	                        double wd = sc.nextDouble();
	                        acc.withdraw(wd);
	                        log("Withdraw " + wd + " from " + acc.getAccountNumber());
	                        break;

	                    case 4:
	                        return;

	                    default:
	                        System.out.println("Invalid choice!");
	                }

	            } catch (Exception e) {
	                System.out.println("Error: " + e.getMessage());
	                log("Error: " + e.getMessage());
	            }
	        }
	    }

	    // Load from file
	    static void loadAccounts() {
	        try (BufferedReader br = new BufferedReader(new FileReader("accounts.txt"))) {

	            String line;
	            while ((line = br.readLine()) != null) {
	                String[] data = line.split(",");

	                long accNo = Long.parseLong(data[0]);
	                int pin = Integer.parseInt(data[1]);
	                double bal = Double.parseDouble(data[2]);

	                accounts.put(accNo, new Account(accNo, pin, bal));
	            }

	        } catch (Exception e) {
	            System.out.println("No previous data found.");
	        }
	    }

	    // Save to file
	    static void saveAccounts() {
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter("accounts.txt"))) {

	            for (Account acc : accounts.values()) {
	                bw.write(acc.getAccountNumber() + "," +
	                         acc.getPin() + "," +
	                         acc.getBalance());
	                bw.newLine();
	            }

	            System.out.println("Accounts saved successfully!");

	        } catch (Exception e) {
	            System.out.println("Save failed!");
	        }
	    }

	    // Logging
	    static void log(String message) {
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter("logging.txt", true))) {

	            bw.write(java.time.LocalDateTime.now() + " : " + message);
	            bw.newLine();

	        } catch (Exception e) {
	            System.out.println("Logging failed!");
	        }
	    }
	}



	
	