package service;

import database.AccountDAO;
import database.TransactionDAO;

public class BankService {
    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public BankService(AccountDAO accountDAO, TransactionDAO transactionDAO) {
        this.accountDAO = accountDAO;
        this.transactionDAO = transactionDAO;
    }

    public String createAccount(int userId) {
        boolean created = accountDAO.createAccount(userId);
        return created ? "SUCCESS Account created" : "ERROR Account creation failed";
    }

    public String getBalance(int accountId) {
        double balance = accountDAO.getBalance(accountId);
        if (balance < 0) {
            return "ERROR Account not found";
        }
        return "SUCCESS Balance: " + balance;
    }

    public synchronized String deposit(int accountId, double amount) {
        if (amount <= 0) {
            return "ERROR Invalid deposit amount";
        }

        double current = accountDAO.getBalance(accountId);
        if (current < 0) {
            return "ERROR Account not found";
        }

        double updated = current + amount;
        boolean ok = accountDAO.updateBalance(accountId, updated);

        if (ok) {
            transactionDAO.recordTransaction(accountId, "DEPOSIT", amount);
            return "SUCCESS New balance: " + updated;
        }

        return "ERROR Deposit failed";
    }

    public synchronized String withdraw(int accountId, double amount) {
        if (amount <= 0) {
            return "ERROR Invalid withdrawal amount";
        }

        double current = accountDAO.getBalance(accountId);
        if (current < 0) {
            return "ERROR Account not found";
        }

        if (current < amount) {
            return "ERROR Insufficient funds";
        }

        double updated = current - amount;
        boolean ok = accountDAO.updateBalance(accountId, updated);

        if (ok) {
            transactionDAO.recordTransaction(accountId, "WITHDRAW", amount);
            return "SUCCESS New balance: " + updated;
        }

        return "ERROR Withdrawal failed";
    }
}