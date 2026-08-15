import java.util.Scanner;

public class ternaryOperator {
    public static void main(String[]args){
        // E.g.1:
        // W/o ternary operator 
        int score = 70;
        if (score>=60){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
        // Ternary Operator

        String passOrFail = (score >=60) ? "Pass" : "Fail";
        System.out.println(passOrFail);

        // E.g.2:

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        String adultOrNot = (age>=18) ? "Adult" : "Not an Adult";
        System.out.println(adultOrNot);

        //E.g.3:

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        String evenOrOdd = (number%2==0) ? "Even" : "Odd";
        System.out.println(evenOrOdd);
        
        sc.close();
    }
}
