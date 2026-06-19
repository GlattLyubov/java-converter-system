
import java.util.Scanner;

class Solution {

     public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n===== Conversion Systems =====");
            System.out.println("1 - Convert Celsius to Fahrenheit");
            System.out.println("2 - Convert Meters to Centimeters");
            System.out.println("3 - Convert Reais to Dollars");
            System.out.println("0 - Exit");
            System.out.println("=======================\n");
            System.out.print("Choose an option: ");

            option = input.nextInt();
            switch (option) {
                
                case 1:
                    convertCelsiusToFahrenheit(input);
                    break;
                
                case 2:
                    convertMetersToCentimeters(input);
                    break;

                case 3:
                    convertReaisToDollars(input);
                    break;

                case 0:
                    System.out.println("\nExting the System...\n");
                    break;
                
                default:
                    System.out.println("\nInvalid Option! Please, try again...\n");

            }
        } while (option != 0);
        

        input.close();

    }

    static void convertCelsiusToFahrenheit(Scanner input) {
        
        System.out.print("\nEnter the value of Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheit = (celsius * 1.8) + 32;

        System.out.printf("%nConversion of %.1f°C to Fahrenheit: %.1f%n", celsius, fahrenheit);
    }

    static void convertMetersToCentimeters(Scanner input) {
        
        System.out.print("\nEnter the value of Meters: ");
        double meters = input.nextDouble();

        double centimeters = meters * 100;

        System.out.printf("%nConversion of %.2fm to Centimeters: %.0fcm%n", meters, centimeters);
    }

    static void convertReaisToDollars(Scanner input) {
        
        System.out.print("\nEnter the value of Reais: ");
        double reais = input.nextDouble();
        double dollars = reais / 5.50;

        System.out.printf("%nConversion of R$ %.2f to Dollars: US$ %.2f%n", reais, dollars);

        
    }


}