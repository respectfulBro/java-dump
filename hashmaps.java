import java.util.HashMap;

public class hashmaps {
    public static void main(String[] args) {
        HashMap<String, Double> map = new HashMap<>();

        map.put("apple", 0.50);
        map.put("orange", 0.75);
        map.put("banana", 0.25);
        map.put("coconut", 1.00);

        //System.out.println(map.get("apple"));

        // if(map.containsKey("apple")){
        //     System.out.println(map.get("pineapple"));
        // }
        // else{
        //     System.out.println("Key not found");
        // }

        // System.out.println(map.containsValue(1.00));

        // System.out.println(map.size());

        for (String string : map.keySet()) {
            System.out.println(string + " : $"+map.get(string));
        }

    }
}
