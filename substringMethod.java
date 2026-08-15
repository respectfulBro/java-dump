import java.util.Scanner;

public class substringMethod {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);


        String email;
        System.out.print("Enter your email: ");
        email = sc.nextLine();

        if(email.contains("@")){
            String username = email.substring(0, email.indexOf("@"));
            String domain = email.substring(email.indexOf("@")+1,email.length());
            System.out.println("Username: "+username);
            System.out.println("Domain: "+domain);
        }
        else{
            System.out.println("Invalid email entered!");
        }
        

        sc.close();


    }
}
