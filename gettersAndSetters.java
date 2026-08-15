public class gettersAndSetters {
    public static void main(String[] args) {
        FourWheeler car = new FourWheeler("Charger", "Yellow", 10000);

        car.setColour("Red");
        car.setPrice(5000);

        System.out.println(car.getColour()+" "+car.getModel()+" "+car.getPrice());
    }
}
