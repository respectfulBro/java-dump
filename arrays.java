import java.util.Scanner;

public class arrays {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        String[] arr = {"Pineapple", "Mango", "Tomato"};

        System.out.print("Enter the fruit to check availability: ");
        
        String check = sc.nextLine();

        boolean isThere=false;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i].equals(check)){
                System.out.println(check+" is available for sale.");
                isThere = true;
            }
        }

        if (!isThere){
            System.out.println(check+" is not available for sale.");
        }

        sc.close();
    }
}
