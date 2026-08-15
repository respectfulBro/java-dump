import java.util.Random;
import java.util.Scanner;

public class numberGuessingGame {
    public static void main(String[]args){
        Random rnd = new Random();

        Scanner sc = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int min = 1;
        int max = 101;
        int randomNumber = rnd.nextInt(min, max);

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number b/w %d-%d\n", min, max-1);

        do{
            System.out.print("Enter a guess: ");
            guess=sc.nextInt();
            attempts++;

            if (guess<randomNumber){
                System.out.println("Too Low!! Try Again!");
            }
            else if(guess>randomNumber){
                System.out.println("Too High! Try Again");
            }
            else{
                System.out.println("CORRECT the number was "+randomNumber);
                System.out.println("It took you "+attempts+" attempts!");
            }
        }while(guess != randomNumber);

        sc.close();

        
    }
}
