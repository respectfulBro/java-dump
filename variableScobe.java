public class variableScobe {

    static int x = 3; //Class
    public static void main(String[]args){

        //Local variables prevail over Class variables.

        int x = 1; //Local

        System.out.println(x);

        doSomething();
    }

    static void doSomething(){
        int x = 2; //Local
        System.out.println(x);
    }
}
