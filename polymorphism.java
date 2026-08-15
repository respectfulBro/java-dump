public class polymorphism {
    public static void main(String[] args) {
    Cars car = new Cars();
    Bike bike = new Bike();
    Boat boat = new Boat();

    Vehicle[] vehicles = {car, bike, boat};

    for (Vehicle vehicle : vehicles) {
        vehicle.go();
    }

    }
}
