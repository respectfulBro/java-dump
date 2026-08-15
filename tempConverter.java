import java.util.Scanner;

public class tempConverter {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        double temp;
        double result;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = sc.nextDouble();
        sc.nextLine();

        System.out.print("Convert to Celcius or Fahrenheit? (C or F): ");
        unit = sc.nextLine().toUpperCase();

        result = (unit.toLowerCase().equals("c")) ? (temp-32)*5/9:(temp*5/9)+32;
        System.out.printf("The converted temperature is %.1f°%s", result, unit);

        sc.close();
    }
}
