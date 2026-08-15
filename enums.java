import java.util.Scanner;

public class enums {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day of the week: ");

        String response = sc.nextLine().toUpperCase();
        
        try {
            Day day = Day.valueOf(response);

            switch (day.getDayNumber()) {
                case 2, 3, 4, 5, 6 -> System.out.println("It is a weekday");

                case 7, 1 -> System.out.println("It is a weekend");
            }
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
            System.out.println("Please enter a valid day.");
        }
        sc.close();

    }
}
