import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Do you have temperature in (C/F)? ");
        String type = sc.nextLine();

        System.out.print("Enter the temperature: ");
        double temp = sc.nextDouble();

        double celsiusTemp = 0;
        boolean isValidInput = true;

        if (type.equalsIgnoreCase("F")) {
            celsiusTemp = (temp - 32) * 5 / 9;
            System.out.println("Temperature in Celsius: " + celsiusTemp);
        } else if (type.equalsIgnoreCase("C")) {
            celsiusTemp = temp;
            double fahrenheit = (temp * 9 / 5) + 32;
            System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        } else {
            System.out.println("Invalid input");
            isValidInput = false;
        }

        if (isValidInput) {
            System.out.print("Weather condition: ");
            if (celsiusTemp <= 0) {
                System.out.println("Freezing 🥶");
            } else if (celsiusTemp > 0 && celsiusTemp <= 19) {
                System.out.println("Cold ❄️");
            } else if (celsiusTemp > 19 && celsiusTemp <= 25) {
                System.out.println("Warm 🌤️");
            } else {
                System.out.println("Hot ☀️");
            }
        }

        sc.close();
    }
}