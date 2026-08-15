import java.util.Scanner;

public class hypotenuse {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        // HYPOTENUSE c =Math.sqrt(a^2+b^2)

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side A: ");
        a=sc.nextDouble();

        System.out.print("Enter the length of side B: ");
        b=sc.nextDouble();

        c=Math.sqrt(a*a+b*b);
        System.out.println("The hypotenuse is: "+c+"cm long.");

        sc.close();
    }
}
