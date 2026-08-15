import java.util.Scanner;

public class compoundInterestCalculator {
    public static void main(String[]args){
        // Amount = P[1+(r/t)]^(nt)
        // Compound Interest = [1+(r/t)]^(nt)

        Scanner sc = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate=sc.nextDouble()/100;

        System.out.print("Enter the # of times compounded per year: ");
        timesCompounded = sc.nextInt();

        System.out.print("Enter the # years: ");
        years = sc.nextInt();

        amount = principal * Math.pow(1+rate/timesCompounded, timesCompounded*years);

        System.out.printf("The amount after %d years is: %.2f", years, amount);

        sc.close();
    }
}
