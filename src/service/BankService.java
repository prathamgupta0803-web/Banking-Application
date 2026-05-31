package service;

import domain.Account;
import domain.Transaction;

import java.util.List;

public interface BankService {
    String openAccount(String name,String email,String type);

    List<Account> listAccounts();

    void deposit(String accountNumber, double amount, String note);

    void withdraw(String accountNumber, double amount, String note);

    void transfer(String from, String to, double amount, String transfer);

    List<Transaction> getStatement(String accountNumber);

    List<Account> searchAccountByCustomerName(String q);
}
