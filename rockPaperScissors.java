import java.util.Random;
import java.util.Scanner;

public class rockPaperScissors {
    public static void main(String[] args) {
        // ROCK PAPER SCISSORS GAME
        System.out.println("****************************************");
        System.out.println("WELCOME TO THE ROCK PAPER SCISSORS GAME!");
        System.out.println("****************************************");

        Scanner sc = new Scanner(System.in);

        Random rnd = new Random();

        boolean playAgain = false;


        do {// GET CHOICE FROM USER
            System.out.print("Enter your choice (Rock/Paper/Scissors): ");
            String userChoice = sc.nextLine();

            // GET RANDOM CHOICE FROM THE COMPUTER
            int randChoice = rnd.nextInt(0,3);
            String[] elements = {"Rock", "Paper", "Scissors"};
            String compChoice = elements[randChoice];

            // CHECK WIN CONDITIONS
            if (userChoice.equalsIgnoreCase(compChoice)){
                System.out.println("The computer chose "+compChoice);
                System.out.println("It is a tie!");
            }
            else if(userChoice.equalsIgnoreCase("Paper") && compChoice.equalsIgnoreCase("Rock")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("You win!");
            }
            else if(compChoice.equalsIgnoreCase("Paper") && userChoice.equalsIgnoreCase("Rock")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("Computer wins!");
            }
            else if(userChoice.equalsIgnoreCase("Rock") && compChoice.equalsIgnoreCase("Scissors")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("You win!");
            }
            else if(compChoice.equalsIgnoreCase("Rock") && userChoice.equalsIgnoreCase("Scissors")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("Computer wins!");
            }
            else if(userChoice.equalsIgnoreCase("Scissors") && compChoice.equalsIgnoreCase("Paper")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("You win!");
            }
            else if(compChoice.equalsIgnoreCase("Rock") && userChoice.equalsIgnoreCase("Scissors")){
                System.out.println("The computer chose "+compChoice);
                System.out.println("Computer wins!");
            }
            else{
                System.out.println("Invalid choice!");
            }
            // ASK TO PLAY AGAIN
            System.out.println("Would you like to play again (Yes/No): ");

            String check = sc.nextLine();

            switch (check) {
                case "Yes" -> playAgain = true;
                case "No" -> playAgain = false;
                default -> {while(!(check.equals("Yes")||check.equals("No")))
                    {System.out.println("Invalid Entry please enter 'Yes' or 'No'!");
                        check = sc.nextLine();
                        switch (check) {
                            case "Yes" -> playAgain = true;
                            case "No" -> playAgain = false;
                        }
                    }}
            }} while (playAgain);
        // GOODBYE MESSAGE

        System.out.println("**********************");
        System.out.println("Thank you for playing!");
        System.out.println("**********************");

        sc.close();
    }
}