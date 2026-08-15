import java.util.Scanner;

public class areaOfRectangle {
    public static void main(String[]args){
        //Calculate the area of the Rectange
        double width =0;
        double height =0;
        double area =0;

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter the width...");
        width=scanner.nextDouble();
        System.out.println("Enter the height...");
        height=scanner.nextDouble();
        area=height*width;
        System.out.println("The area of the rectangle is "+area);

        scanner.close();
    }
}
