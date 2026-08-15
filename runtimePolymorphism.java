import java.util.Scanner;

public class runtimePolymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Would you like a Dog or cat? (1=Dog, 2=Cat): ");
        int choice = sc.nextInt();


        Animals animal;

        switch (choice) {
            case 1:
                animal = new Dogs();
                animal.speak();
                break;
            case 2:
                animal = new Cats();
                animal.speak();
                break;
        
            default:
                System.out.println("Invalid Choice");
                break;
        }
        sc.close();
    }
}
