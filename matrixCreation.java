import java.util.Scanner;

public class matrixCreation {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the number of rows you want: ");
        rows=sc.nextInt();

        System.out.print("Enter the number of columns you want: ");
        columns=sc.nextInt();

        System.out.print("Enter the symbol you want to use for the matrix: ");
        symbol=sc.next().charAt(0);

        for (int i = rows; i > 0; i--) {
            for (int j = columns; j > 0; j--) {
                System.out.print(symbol);
            }
            System.out.println();
        }

        sc.close();
    }
}
