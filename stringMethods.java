public class stringMethods {
    public static void main(String[]args){
        String name = "   Aman Singh    ";

        // int length = name.length();

        // char letter = name.charAt(0);

        int index = name.indexOf("n");

        int lastIndex = name.lastIndexOf("n");

        name = name.toUpperCase();
        System.out.println(name);
        name = name.toLowerCase();
        System.out.println(name);
        name=name.trim();
        System.out.println(name);
        name=name.replace("a", "o");
        System.out.println(name);
        System.out.println(name.isBlank());


        System.out.println(index);
        System.out.println(lastIndex);
    }
}
