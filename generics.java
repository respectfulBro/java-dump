public class generics {
    public static void main(String[] args) {
        
        Box<Integer> box = new Box<>();

        box.setItem(69);
        System.out.println(box.getItem());

        Product<String, Double> product = new Product<>("apple", 0.50);
        Product<String, Integer> product2 = new Product<>("ticket", 15);

        System.out.println(product.getItem());
        System.out.println(product.getPrice());

        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());
    }
}
