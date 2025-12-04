import java.util.Scanner;

public class Calculator {
    private double currentValue; // Stores the current calculation result

    // Constructor - Initializes value to zero
    public Calculator() {
        currentValue = 0.0;
    }

    public void add(double val) {
        currentValue += val;
    }

    public void subtract(double val) {
        currentValue -= val;
    }

    public void multiply(double val) {
        currentValue *= val;
    }

    public void divide(double val) {
        if (val != 0) { // Prevent division by zero
            currentValue /= val;
        } else {
            System.out.println("Error: Cannot divide by zero.");
        }
    }

    public void clear() {
        currentValue = 0.0; // Reset stored value
    }

    public double getValue() {
        return currentValue;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner keyboard = new Scanner(System.in);
        double num1 = keyboard.nextDouble();
        double num2 = keyboard.nextDouble();

        // 1. The initial value
        System.out.println(calc.getValue());

        // 2. The value after adding num1
        calc.add(num1);
        System.out.println(calc.getValue());

        // 3. The value after multiplying by 3
        calc.multiply(3);
        System.out.println(calc.getValue());

        // 4. The value after subtracting num2
        calc.subtract(num2);
        System.out.println(calc.getValue());

        // 5. The value after dividing by 2
        calc.divide(2);
        System.out.println(calc.getValue());

        // 6. The value after calling the clear() method
        calc.clear();
        System.out.println(calc.getValue());
    }
}



class PhoneFormatter {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        System.out.print("Enter a 10-digit phone number: ");
        long phoneNumber = scnr.nextLong();
        scnr.close();

        // Extract different parts of the phone number
        int areaCode = (int) (phoneNumber / 10000000);
        int prefix = (int) ((phoneNumber / 10000) % 1000);
        int lineNumber = (int) (phoneNumber % 10000);      // Last 4 digits

        // Output formatted phone number
        System.out.printf("Formatted Number: (%d) %d-%04d\n", areaCode, prefix, lineNumber);
    }
}



