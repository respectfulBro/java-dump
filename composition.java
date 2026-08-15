public class composition {
    public static void main(String[] args) {
        
        Auto car = new Auto("Corvetter", 2025, "V8");

        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);
        car.start();

    }
}
