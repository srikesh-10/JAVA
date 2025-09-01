public class TemperatureConversion2 {
    public static void main(String[] args) {

        double fahrenheit = 77.0;
        
        double celsiusResult = (fahrenheit - 32) * 5/9;
        
        System.out.println("The " + fahrenheit + " Fahrenheit is " + celsiusResult + " Celsius.");
    }
}
