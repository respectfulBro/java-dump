import java.util.Scanner;

public class banking {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[]args) throws InterruptedException{
        // JAVA BANKING PROGRAM

        // DECLARE VARIABLES
        

        double balance=10.99;
        boolean isRunning = true;
        int choice;

        while(isRunning){


        // DISPLAY MENU
        System.out.println("***************");

        System.out.println("Banking Program");

        System.out.println("***************");

        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");

        System.out.println("***************");

        // GET AND PROCESS USER'S CHOICE

        System.out.print("Enter your choice (1-4): ");
        choice = sc.nextInt();

        switch (choice) {
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();
            case 3 -> balance=withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE");
        }
        Thread.sleep(1000);
    }
        // EXIT MESSAGE
        System.out.println("****************************************");

        System.out.println("Thank you for using the banking service!");
        System.out.println("****************************************");


        
    }
    // showBalance()
    static void showBalance(double balance){ 
            System.out.printf("Your Balance is: $%.2f\n", balance);
        }

    // deposit()
    static double deposit(){
        double amount;

        System.out.print("Enter an amount to be deposited: ");

        amount = sc.nextDouble();

        if (amount<0){
            System.out.println("Amount can't be negative");
            return 0;
        }
        else{

            System.out.printf("You deposited: %.2f\n", amount);
            return amount;
        }
    }
    // withdrawal()
    static double withdraw(double balance){
        double withdrawalAmount;
        double bal = balance;
        System.out.print("Enter the Withdrawal Amount: ");
        withdrawalAmount = sc.nextDouble();
        if (withdrawalAmount>bal){
            System.out.println("Withdrawal Amount Out of Bounds");
            return bal;
        }
        else if(withdrawalAmount<0){
            System.out.println("Negative Withdrawal is now allowed");
            return bal;
        }
        else{
            bal-=withdrawalAmount;
            System.out.printf("You withdrew $%.2f\n", withdrawalAmount);
            return bal;
        }
    }

}
