package service.bankService;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.TransactionType;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImplementation implements BankService {
    private final AccountRepository accRepo = new AccountRepository();
    private final TransactionRepository txRepo = new TransactionRepository();
    private final CustomerRepository customerRepo = new CustomerRepository();
    @Override
    public String openAccount(String name, String email, String type) {
        String customerID = UUID.randomUUID().toString();
        String accountNumber = getAccountNumber();
        Account ac = new Account(customerID,accountNumber,0.0,type);
        accRepo.save(ac);
        Customer c = new Customer(UUID.randomUUID().toString(),name,email);
        customerRepo.save(c);
        return("Account Opened Successfully And Here Is Your Account Number :) "+accountNumber);
    }

    private String getAccountNumber() {
        int size = accRepo.findAll().size()+1;
        return String.format("AC%06d", size);
    }

    @Override
    public List<Account> listAccounts() {
        return accRepo.findAll().stream().sorted(Comparator.comparing(account -> getAccountNumber())).collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, double amount, String note) {
        Account acount = accRepo.getAccountByAccNumber(accountNumber).orElseThrow(() -> new RuntimeException("Account Not Found: "+accountNumber));
        acount.setBalance(acount.getBalance()+amount);
        Transaction transaction = new Transaction(UUID.randomUUID().toString(), TransactionType.Deposit,
                acount.getAccountNumber(),amount, LocalDateTime.now(),note);
        txRepo.add(transaction);
    }

    @Override
    public void withdraw(String accountNumber, double amount, String note) {
        Account account = accRepo.getAccountByAccNumber(accountNumber).orElseThrow(() -> new RuntimeException("Account Not Found: "+accountNumber));
        if(account.getBalance()<amount) throw new RuntimeException("Insufficient Balance :( ");
        account.setBalance(account.getBalance()-amount);
        Transaction transaction = new Transaction(UUID.randomUUID().toString(),TransactionType.Withdraw,
                account.getAccountNumber(),amount,LocalDateTime.now(),note);
        txRepo.add(transaction);
    }

    @Override
    public void transfer(String from, String to, double amount, String transfer) {
        if(from.equals(to)) throw new RuntimeException("Cannot Transfer From Same Account");
        Account fromAcc = accRepo.getAccountByAccNumber(from)
                .orElseThrow(() -> new RuntimeException("Account Not Found: "+from));
        Account toAcc = accRepo.getAccountByAccNumber(to)
                .orElseThrow(() -> new RuntimeException("Account Not Found: "+to));

        if(fromAcc.getBalance()<amount) throw new RuntimeException("Insufficient Balance :( ");

        fromAcc.setBalance(fromAcc.getBalance()-amount);
        Transaction transactionFrom = new Transaction(UUID.randomUUID().toString(),TransactionType.Transfer_Out,
                fromAcc.getAccountNumber(), amount,LocalDateTime.now(),transfer);
        txRepo.add(transactionFrom);

        toAcc.setBalance(toAcc.getBalance()+amount);
        Transaction transactionTo = new Transaction(UUID.randomUUID().toString(),TransactionType.Transfer_In,
                toAcc.getAccountNumber(), amount,LocalDateTime.now(),transfer);
        txRepo.add(transactionTo);
    }

    @Override
    public List<Transaction> getStatement(String accountNumber) {
        List<Transaction> statement = txRepo.getStatementByAccNumber(accountNumber).stream().
                sorted(Comparator.comparing(transaction->transaction.getTimeStamp())).toList();
        return statement;
    }

    @Override
    public List<Account> searchAccountByCustomerName(String q) {
        String query = (q==null) ? "" : q.toLowerCase();
        List<Account> result = new ArrayList<>();
        for(Customer c : customerRepo.findAll()) {
            if(c.getName().toLowerCase().contains(query)) {
                result.addAll(accRepo.findCustomerById(c.getId()));
            }
        }
        result.sort(Comparator.comparing(account -> account.getAccountNumber()));
        return result;
    }
}
