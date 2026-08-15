import java.util.*;
public class array {
    //E1
    // public static void main(String[]args){
    //     String[] fruits ={"apple", "banana", "strawberry", "pineapple"};

    //     int numOfFruits = fruits.length;

    //     for (int i = 0; i < numOfFruits; i++) {
    //         System.out.println(fruits[i]);
    //     }
    //     Arrays.fill(fruits, "pineapple");

    //     for(String fruit : fruits){
    //         System.out.println(fruit);
    //     }
    // }

    //E2
    // public static void main(String[]args){
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("What # of food do you want?: ");
    //     int size = sc.nextInt();
    //     String[] foods = new String[size];
    //     sc.nextLine(); //clear input buffer

    //     for (int i = 0; i < foods.length; i++) {
    //         System.out.print("Enter a food: ");
    //         foods[i]=sc.nextLine();
    //     }

    //     for (String food : foods) {
    //         System.out.println(food);
    //     }
    //     sc.close();

    // }

    //E3
    public static void main(String[]args){
        int[] numbers = {1, 3, 3, 3, 3, 5 , 6, 8};
        int target = 6;
        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i]==target){
                System.out.print("Target found at index "+i+" of the array!");
                found = true;
                break;
            }
        }
        switch (found) {
            case true -> System.out.println();
        
            default -> System.out.println("The target is not in the given array!");
        }
        
    }
}
