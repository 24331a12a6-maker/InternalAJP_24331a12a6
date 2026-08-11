class Vehicle {
    String brand;
    int speed;
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    String model;
    Car(String brand, int speed, String model) {
        super(brand, speed);
        this.model = model;
    }
    void displayCar() {
        super.display();
        System.out.println("Model: " + model);
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180, "Fortuner");
        car.displayCar();
    }
}