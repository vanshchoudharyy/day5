package day5;

public class Car {

    String make;
    String model;
    int year;
    double currentSpeed;
    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.currentSpeed = 0;
    }

    void accelerate(double speedIncrease) {
        currentSpeed += speedIncrease;
    }

    void brake(double speedDecrease) {
        currentSpeed -= speedDecrease;

        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
    }

    public static void main(String[] args) {

        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("BMW", "X5", 2023);

        car1.accelerate(50);
        car2.accelerate(80);

        car1.brake(10);
        car2.brake(20);

        System.out.println("Car1 Speed: " + car1.currentSpeed);
        System.out.println("Car2 Speed: " + car2.currentSpeed);
    }
}