public class logicalOperators {
    public static void main(String[]args){
        double temp=27;
        boolean isSunny=false;

        if (temp<=30 && temp>=0 && isSunny){
            System.out.println("The weather is GOOD!");
        }
        else if(temp<=30 && temp>=0 && !isSunny){
            System.out.println("The weather is GOOD!");
            System.out.println("It is CLOUDY outside");
        }
        else if(temp>30 || temp<0){
            System.out.println("The weather is bad!");
        }
    }
}
