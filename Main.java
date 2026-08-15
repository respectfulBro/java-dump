import java.util.Scanner;
public class Main {
    public static void main(String[]args){
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter you name: ");
        String name=scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.println("What is your GPA?");
        double gpa=scanner.nextDouble();

        System.out.println("Are you a student? (true/false)");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Hello "+ name+ "!");
        System.out.println("You are "+age+" years old.");
        System.out.println("Your GPA is "+gpa);
        if (isStudent){
            System.out.println("You're a student.");
        }
        else{
            System.out.println("You're not a student!");
        }

        //Input buffer problem

        System.out.print("Enter your age: ");
        int AGE=scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your favourite colour: ");
        String colour=scanner.nextLine();

        System.out.println("You are of the age "+AGE);
        System.out.println("You favourite colour is "+ colour);

        scanner.close();
        }
}
