public class Car {
    String make;
    int year;
    String model;
    String colour;

    Car(String model, String colour, String make, int year){
        this.model = model;
        this.colour = colour;
        this.make =  make;
        this.year = year;
    }

    @Override

    public String toString(){
        return this.colour + " " + this.year + " " + this.make + " " + this.model;
    }
}
