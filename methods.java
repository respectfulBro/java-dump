public class methods {
    public static void main(String[]args){

       double numberSquared=square(5);
       System.out.println(numberSquared);

       double numberCubed=cube(5);
       System.out.println(numberCubed);

       String fullName = fullName("Aman", "Singh");
       System.out.println(fullName);

       System.out.println(checkAge(18));

    }

    static boolean checkAge(int age){return (age>=18) ? true:false;}

    static String fullName(String first, String last){return first+" "+last;}

    static double cube(double number){
        return Math.pow(number, 3);
    }

    static double square(double number){
        return number*number;
    }

    static void happyBirthday(String name, int age){
        System.out.println("Happy Birthday to you");
        System.out.printf("Happy Birthday dear %s\n", name);
        System.out.printf("You are %d years old\n", age);
        System.out.println("Happy Birthday to you!\n");
    }
}
