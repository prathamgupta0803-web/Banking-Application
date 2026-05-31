package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    private final Map<String, Account> accountsByAccNumber = new HashMap<>();

    public void save(Account account) {
        accountsByAccNumber.put(account.getAccountNumber().toString(),account);
    }
    public List<Account> findAll() {
        return new ArrayList<>(accountsByAccNumber.values());
    }
    public Optional<Account> getAccountByAccNumber(String accNumber) {
        return Optional.ofNullable(accountsByAccNumber.get(accNumber));
    }

    public List<Account> findCustomerById(String ID) {
        List<Account> accounts = accountsByAccNumber.values().stream().filter(account -> account.getCustomerID()==ID).toList();
        return accounts;
    }
}
