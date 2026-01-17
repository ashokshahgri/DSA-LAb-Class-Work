// practicing oops concept
class Car {
    String brand;
    String model;
    double price;

    public Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Price: " + price);
    }
}

public class CarTest {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Corolla", 25000.0);
        Car car2 = new Car("Honda", "Civic", 28000.0);
        car1.displayDetails();
        car2.displayDetails();
    }
}