import java.util.Scanner;

public class weightConverter {
    public static void main(String[]args){
        //Weight Conversion Problem

        Scanner sc = new Scanner(System.in);

        // Declare variables
        double weight;
        double result;
        int option;

        // Welcome Message
        System.out.println("Welcome to the weight converter!");

        // Prompt for user input
        System.out.println("Please enter the weight you want to convert: ");
        weight = sc.nextDouble();

        System.out.println("Enter '1' to convert lbs to kg.");
        System.out.println("Enter '2' to convert kg to lbs.");
        option=sc.nextInt();

        if (option!=1&&option!=2){
            // else print not a valid choice
            System.out.println("Invalid choice of option");
        }
        else{
            // option 1 convert lbs to kg
            if (option==1){
                result=weight*0.453592;
            }
            // option 2 convert kg to lbs
            else{
                result=weight*2.20462;
            }
            System.out.printf("The resulting weight is: %.2f", result);
        }

        sc.close();
    }
}
