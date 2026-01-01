package atm.model;

/**
 * @author Bharath
 **/
public class Account {
    private int accountNumber;
    private double balance;

    public Account(int accountNumber,int balance){
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public int getAccountNumber(){
        return accountNumber;

    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
}
