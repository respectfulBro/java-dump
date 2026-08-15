import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class arrayList {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the number of food you'd like: ");
        int numOfFood = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= numOfFood; i++) {
            System.out.print("Enter a food #"+i+": ");
            String food = sc.nextLine();
            foods.add(food);
        }
        Collections.sort(foods);

        System.out.println(foods);

        sc.close();
    }
}
