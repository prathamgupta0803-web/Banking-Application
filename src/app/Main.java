package app;

import service.BankService;
import service.bankService.BankServiceImplementation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankServiceImplementation();
        boolean running = true;
        System.out.println("Welcome To Console");
        while(running) {
            // """ """ -> Triple quotes Are used for formated String
            System.out.println("""
                1) Open Account
                2) Deposit
                3) Withdraw
                4) Transfer
                5) Account Statement
                6) List Account
                7) Search Account By Customer Name
                0) Exit
                """);
            System.out.print("Choose: ");
            Scanner sc = new Scanner(System.in);
            String choice = sc.nextLine().trim();
            System.out.println("Choice: "+choice);

            switch(choice) {
                case "1" -> openAccount(sc,bankService);
                case "2" -> deposit(sc,bankService);
                case "3" -> withdraw(sc,bankService);
                case "4" -> transfer(sc,bankService);
                case "5" -> statement(sc,bankService);
                case "6" -> listAccounts(bankService);
                case "7" -> searchAccount(sc,bankService);
                case "0" -> running = false;
            }
        }
    }

    private static void openAccount(Scanner sc,BankService bankService) {
        System.out.println("Customer Name: ");
        String name = sc.nextLine().trim();
        System.out.println("Customer Email: ");
        String email = sc.next().trim();
        System.out.println("Account Type (SAVING/CURRENT): ");
        String type = sc.next().trim();
        System.out.println(bankService.openAccount(name,email,type));
    }

    private static void deposit(Scanner sc,BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = sc.next();
        System.out.println("Enter Amount to be Deposited: ");
        double amount = sc.nextDouble();
        System.out.println("Enter a Note ");
        String note = sc.nextLine();
        bankService.deposit(accountNumber,amount,note);
        System.out.println("Transaction Successful");
    }

    private static void withdraw(Scanner sc,BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = sc.next();
        System.out.println("Enter Amount to be Deposited: ");
        double amount = sc.nextDouble();
        System.out.println("Enter a Note ");
        String note = sc.nextLine();
        bankService.withdraw(accountNumber,amount,note);
        System.out.println("Transaction Successful");
    }

    private static void transfer(Scanner sc,BankService bankService) {
        System.out.println("From Account: ");
        String from = sc.next();
        System.out.println("To Account: ");
        String to = sc.next();
        System.out.println("Enter Amount to be Transfer: ");
        double amount = sc.nextDouble();
        bankService.transfer(from,to,amount,"Transfer");
    }

    private static void statement(Scanner sc,BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = sc.next();
        bankService.getStatement(accountNumber).forEach(transaction -> System.out.println(transaction.toString()));
        // Test Statement 02:03:00
    }

    private static void listAccounts(BankService bankService) {
        bankService.listAccounts().forEach(a -> {
            System.out.println(a.getAccountNumber() + " | "+ a.getAcountType() + " | "+ a.getBalance());
        });
    }

    private static void searchAccount(Scanner sc,BankService bankService) {
        System.out.println("Enter The Name Of Customer: ");
        String q = sc.nextLine().trim();
        bankService.searchAccountByCustomerName(q).forEach(account -> System.out.println(account.toString()));
    }
}
