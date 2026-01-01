package atm.service;

import atm.model.Account;

/**
 * @author Bharath
 **/
public class ATMService {
    private Account account=new Account(101,10000);

    public void checkBlance(){
        System.out.println("Balanace: "+account.getBalance());
    }
    public void deposite(double amount){
        if(amount<=0){
            System.out.println("Invalid ammount");
            return;
        }
        account.setBalance(account.getBalance()+amount);
        System.out.println("Deposited: "+amount);
    }
    public void withdraw(double amount){
        if(amount<0){
            System.out.println("Invalid ammount");
        }
        else if(amount<=account.getBalance()){
        account.setBalance(account.getBalance()-amount);
        System.out.println("Withdraw: "+amount);}
        else{
            System.out.println("Insufficant balance");
        }
    }

}
