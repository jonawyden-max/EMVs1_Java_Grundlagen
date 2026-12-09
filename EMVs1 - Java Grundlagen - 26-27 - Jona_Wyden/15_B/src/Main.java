import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("hi");

        Temperatur temp1 = new Temperatur();

        System.out.println(temp1.temperatureInC);

        Temperatur temp2 = new Temperatur(20.02);
        System.out.println(temp2.temperatureInC);


        Temperatur.printCelsius();


        //09
        Scanner userInput = new Scanner(System.in);
        System.out.println("Gieb eine Temperatur ein: ");
        double input = userInput.nextDouble();
        Temperatur temp3 = new Temperatur(input);
        System.out.println(temp3.temperatureInC);


        //10
        Temperatur.HotOrCold();

        //11
        Temperatur.calculateCelsiusToFahrenheit();

        //14
        Temperatur.calculateCelsiusToKelvin();



    }
}