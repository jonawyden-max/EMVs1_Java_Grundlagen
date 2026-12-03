public class Main {
    public static void main(String[] args) {
        // Objekte mit verschiedenen Konstruktoren erstellen
        Car nissan = new Car("black", "nissan");
        Car ferrari = new Car("red", "ferrari");
        Car volvo = new Car("grey", "volvo");

        System.out.println("My cars are:");
        System.out.println(nissan.brand);
        System.out.println(ferrari.brand);
        System.out.println(volvo.brand);

        // Methoden aufrufen und testen
        nissan.honk();
        nissan.accelerate((short) 65);
        System.out.println("Current speed of Nissan: " + nissan.currentSpeedInKMH);

        nissan.brake((short) 20);
        System.out.println("Speed after braking: " + nissan.currentSpeedInKMH);
    }
}