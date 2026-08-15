import java.util.Scanner;

public class whileLoop {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        //While Loop

        String name="";

        while (name.isEmpty()){
            System.out.print("Enter your name: ");
            name=sc.nextLine();
        }

        System.out.println("Hello "+name);

        //Do-While Loop

        int number=0;

        do {
            System.out.print("Enter a number between 1 - 10: ");
            number = sc.nextInt();
        } while(number<1||number>10);

        System.out.println("You picked: "+number);

        sc.close();
    }
}
