public class Car {

    // Attributes (Zustand)
    public byte doorsAmount = 2;
    public byte seatsAmount = 2;
    public boolean isSportCar = true;
    public boolean isNew = true;
    public String color = "black";
    public String brand = "default-car";
    public short maxSpeed = 265;
    public short currentSpeedInKMH = 0;
    public boolean lightsOn = false;

    // Constructors (Konstruktoren & Überladen)
    public Car() {
        System.out.println("Car created!");
    }

    public Car(String brand) {
        this.brand = brand;
    }

    public Car(String color, String brand) {
        this.color = color;
        this.brand = brand;
    }

    // Methods (Verhalten)
    public void accelerate() {
        this.currentSpeedInKMH += 10;
    }

    public void accelerate(short amount) {
        this.currentSpeedInKMH += amount;
    }

    public void brake() {
        this.currentSpeedInKMH -= 10;
    }

    public void brake(short amount) {
        this.currentSpeedInKMH -= amount;
    }

    public void honk() {
        System.out.println("honk honk");
    }

    public void turnLightsOn() {
        this.lightsOn = true;
    }

    public void turnLightsOff() {
        this.lightsOn = false;
    }
}