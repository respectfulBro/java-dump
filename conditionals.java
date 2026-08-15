import java.util.Scanner;

public class conditionals {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        String name;
        int age;
        boolean isStudent;

        System.out.print("Enter your name: ");
        name=sc.nextLine();

        System.out.print("Enter your age: ");
        age=sc.nextInt();

        System.out.print("Are you a student? (true/fasle):");
        isStudent=sc.nextBoolean();

        //GROUP 1
        if(name.isEmpty()){
            System.out.println("You didn't enter your name!");
        }
        else{
            System.out.println("Hello "+name+"!");
        }
        

        // GROUP 2
        if(age>=65){
            System.out.println("You're a senior");
        }
        else if (age>=18){
            System.out.println("You're an adult!");
        }
        else if(age==0){
            System.out.println("You're a baby!");
        }
        else if(age<0){
            System.out.println("You haven't been born yet!");
        }
        else{
           
            System.out.println("You're a child!");
        }

        //GROUP 3
        if (isStudent){
            System.out.println("You're a student!");
        }
        else{
            System.out.println("You're not a student!");
        }
        sc.close();
    }
}
