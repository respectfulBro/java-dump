import java.util.Scanner;

public class threading{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);

        System.out.println("You have 10 seconds to enter your name");

        thread.setDaemon(true);

        thread.start();
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello "+name);


        sc.close();
    }
}
