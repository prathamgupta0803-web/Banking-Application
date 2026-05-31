package domain;

public class Account {
    private String accountNumber;
    private String customerID;
    private Double balance;
    private String acountType;

    public Account(String accountNumber, String customerID, Double balance, String acountType) {
        this.accountNumber = accountNumber;
        this.customerID = customerID;
        this.balance = balance;
        this.acountType = acountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerID() {
        return customerID;
    }

    public Double getBalance() {
        return balance;
    }

    public String getAcountType() {
        return acountType;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setAcountType(String acountType) {
        this.acountType = acountType;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", customerID='" + customerID + '\'' +
                ", balance=" + balance +
                ", acountType='" + acountType + '\'' +
                '}';
    }
}
