public class variableArguments {
    public static void main(String[]args){
        System.out.println(avg(1, 2, 3, 4));

    }
    static double avg(double... numbers){
        double result = 0;

        if(numbers.length==0){
            return 0;
        }


        for (double i : numbers) {
            result += i;
        }
        return result/numbers.length;
    }
}
