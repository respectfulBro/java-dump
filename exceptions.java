import java.util.InputMismatchException;
import java.util.Scanner;

public class exceptions {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int number = sc.nextInt();
            System.out.println(number);
        }
        catch(InputMismatchException e){
            System.out.println("That wasn't a number!");
        }
        catch(ArithmeticException e){
            System.out.println("YOU CAN'T DIVIDE BY 0!");
        }
        catch(Exception e){
            System.out.println("Something went wrong!");
        }
        finally{
            System.out.println("This always executes.");
        }
    }
}
