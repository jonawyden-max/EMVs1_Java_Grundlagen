public class Temperatur {

    static double temperatureInC;
    // warum nicht privet double


    public Temperatur(){
        temperatureInC = 18.32;
    }
    public Temperatur(Double temperatureInC){
        this.temperatureInC = temperatureInC;
    }

    //Methoden

    public static void printCelsius(){
        System.out.println(temperatureInC + "° Celsius");
    }

    public static void HotOrCold(){
        if (temperatureInC > 24.99){
            System.out.println("It is Hot");
        }else{
            System.out.println("It is Cold");
        }
    }

    public static  void calculateCelsiusToFahrenheit(){
        double temperatureInFarenheit = (temperatureInC * 9.0 / 5.0) + 32;
        System.out.println(temperatureInFarenheit + " Farenheit");
    }

    public static void  calculateCelsiusToKelvin(){
        double temperatureInKelvin = temperatureInC + 273.15;
        System.out.println(temperatureInKelvin + " Kelvin");
    }





}
