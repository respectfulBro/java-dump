public class numberPad {
    public static void main(String[] args) {
        char [][] telephone={{'1','2','3'},
                             {'4','5','6'},
                             {'7','8','9'},
                             {'*','0','#'}};

        for (char[] cs : telephone) {
            for (char cs2 : cs) {
                System.out.print(cs2+" ");
            }
            System.out.println();
        }
    }
}
