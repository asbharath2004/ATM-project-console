import atm.service.ATMService;
import atm.service.AuthenticationService;

import java.util.Scanner;

/**
 * @author Bharath
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        AuthenticationService auth=new AuthenticationService();
        ATMService atmService=new ATMService();

        System.out.println("Enter PIN: ");
        int pin= scanner.nextInt();

        if(!auth.login(pin)){
            System.out.println("Exiting ATM...");
            return;
        }
        int choice;
        do{
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice=scanner.nextInt();
            switch (choice){
                case 1:
                    atmService.checkBlance();
                    break;
                case 2:
                    System.out.println("Enter deposite amount: ");
                    double depositeAmount=scanner.nextDouble();
                    atmService.deposite(depositeAmount);
                    break;
                case 3:
                    System.out.println("Enter withdraw amount: ");
                    double withdrawAmount=scanner.nextDouble();
                    atmService.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }while (choice!=4);

        scanner.close();

    }
}