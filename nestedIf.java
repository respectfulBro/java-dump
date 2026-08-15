import java.util.Scanner;

public class nestedIf {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        boolean isStudent;
        boolean isSenior;
        double price = 9.99;

        System.out.println("Are you a student? (true/false)");
        isStudent=sc.nextBoolean();
        System.out.println("Are you a senior? (true/false)");
        isSenior=sc.nextBoolean();

        //With Nested Ifs
        if (isStudent){
            if(isSenior){
                System.out.println("You get a senior and student discount of 25%");
                price*=0.75;
            }
            else{
                System.out.println("You get a student discount of 10%");
                price*=0.9;
            }
        }
        else{
            if(isSenior){
                System.out.println("You get a senior discount of 15%");
                price*=0.85;
            }
        }




        //Without Nested Ifs
        /*
        if(isSenior && isStudent){
            System.out.println("You get a senior and student discount of 25%");
            price*=0.75;
        }
        else if (isStudent){
            System.out.println("You get a student discount of 10%");
            price*=0.9;
        }

        else if(isSenior){
            System.out.println("You get a senior discount of 15%");
            price*=0.85;
        }
        
        else{
            price*=1;
        }
*/
        
        System.out.printf("Please pay $%.2f.", price);
        sc.close();
    }
}
