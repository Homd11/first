package Task4;

import java.util.Scanner;
import java.util.function.*;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Function<Double, Double> celsiusToFahrenheit = celsius -> (celsius * 9.0 / 5.0) + 32;

        System.out.println("=== Temperature Converter ===");
        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = celsiusToFahrenheit.apply(celsius);

        System.out.printf("%.2f°C = %.2f°F%n", celsius, fahrenheit);

        scanner.close();
    }
}