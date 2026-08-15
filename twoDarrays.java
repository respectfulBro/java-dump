public class twoDarrays {
    public static void main(String[]args){
        String[][] groceries = {{"apple", "orange", "banana"},
                                {"potato","onion","carrot"},
                                {"chicken", "pork", "beef", "fish"}
                            };

        for (String[] foods: groceries){
            for(String i:foods){
                System.out.print(i+" ");
            }
            System.out.println();
            }
    }
}
