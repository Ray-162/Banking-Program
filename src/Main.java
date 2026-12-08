import java.util.Scanner;

public class Main { 
    static Scanner scanner = new Scanner(System.in);
    static double balance = 0;
    public static void main(String[] args) {
        //BANKING PROGRAM
        
        
        boolean run = true;
        int choice;

        while(run){
            System.out.println("Banking Program");
            System.out.println("---------------");
            System.out.printf("1. Show Balance%n2. Deposit%n3. Withdraw%n4. Exit%n");
            System.out.println("---------------");
            System.out.print("Enter choice (1-4): ");
            choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    showBalance(balance);
                    break;
                case 2:
                    balance = balance + deposit();
                    break;
                case 3:
                    balance = balance - withdraw();
                    break;
                case 4:
                    run = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        System.out.printf("---------------%nGoodbye!");
        scanner.close();
    }
    static void showBalance(double balance){ 
        System.out.println("---------------");
        System.out.printf("Balance: £%.2f%n" , balance);
    }
    static double deposit(){
        double amount;

        System.out.print("Enter an amount to be desposited: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("Amount cant be negative");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double withdraw(){
        double amount;
        
        System.out.print("Enter an amount to withdraw: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("Amount cant be negative");
            return 0;
        }
        else if(amount > balance){
            System.out.println("Cant withdraw more than balance");
            return 0;
        }
        else {
            return amount;
        }

    }
}
