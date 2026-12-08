import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //BANKING PROGRAM
        Scanner scanner = new Scanner(System.in);
        double balance = 0;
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
                    System.out.println("Deposit asked");
                    break;
                case 3:
                    System.out.println("Withdraw asked");
                    break;
                case 4:
                    run = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        //SHOWBALANCE() METHOD
        
        //DEPOSIT() AND WITHDRAW()
        
        //EXIT MESSAGE
        scanner.close();
    }
    static void showBalance(double balance){ 
        System.out.println("---------------");
        System.out.printf("Balance: £%.2f%n" , balance);
    }
}
