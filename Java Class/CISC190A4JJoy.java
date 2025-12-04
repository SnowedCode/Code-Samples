/*
James Joy / jjoy001@student.sdccd.edu
CISC 190 / Scovil
Assignment 4
*/
import java.util.Scanner;




public class CISC190A4JJoy {


    public static int getNumTemperatures(Scanner scnr) {
        int numTemps;
        do {
            System.out.print("Enter number of temperatures (1-35): ");
            numTemps = scnr.nextInt();
            if (numTemps < 1 || numTemps > 35) {
                System.out.println("Invalid number. Please enter a value between 1 and 35.");
            }
        } while (numTemps < 1 || numTemps > 35);
        return numTemps;
    }


    public static void getTemperatures(double[] temps, int numTemps, Scanner scnr) {
        for (int i = 0; i < numTemps; i++) {
            do {
                System.out.printf("Enter temperature %d (-150.0 to 350.0): ", i + 1);
                temps[i] = scnr.nextDouble();
                if (temps[i] < -150.0 || temps[i] > 350.0) {
                    System.out.println("Invalid Temperature. Please enter a value between -150.0 and 350.0.");
                }
            } while (temps[i] < -150.0 || temps[i] > 350.0);
        }
    }

    public static void selectionSort(double[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] > array[maxIndex]) {
                    maxIndex = j;
                }
            }
            double temp = array[maxIndex];
            array[maxIndex] = array[i];
            array[i] = temp;
        }
    }


    public static double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double toKelvin(double fahrenheit) {
        return toCelsius(fahrenheit) + 273.15;
    }

    public static double computeAverage(double[] temps) {
        double sum = 0.0;
        for (double temp : temps) {
            sum += temp;
        }
        return sum / temps.length;
    }

    public static double findMax(double[] temps) {
        return temps[0];
    }

    public static double findMin(double[] temps) {
        return temps[temps.length - 1];
    }

    public static void countTemps(double[] temps, double avgTemp) {
        int above = 0, below = 0, equal = 0;
        for (double temp : temps) {
            if (temp > avgTemp) above++;
            else if (temp < avgTemp) below++;
            else equal++;
        }
        System.out.printf("Above average: %d\nEqual to average: %d\nBelow average: %d\n", above, equal, below);
    }

    public static double computeStandardDeviation(double[] temps, double avgTemp) {
        if (temps.length < 2) return 0.0; // Avoid divide-by-zero error
        double sumSquaredDifferences = 0.0;
        for (double temp : temps) {
            sumSquaredDifferences += Math.pow(temp - avgTemp, 2);
        }
        return Math.sqrt(sumSquaredDifferences / (temps.length - 1));
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        //Calling for temperatures from user
        int numTemps = getNumTemperatures(scnr);
        double[] temperatures = new double[numTemps];

        getTemperatures(temperatures, numTemps, scnr);

        //Temperature Sort
        selectionSort(temperatures);

        //Stats time
        double avgTemp = computeAverage(temperatures);
        double maxTemp = findMax(temperatures);
        double minTemp = findMin(temperatures);
        double stdDev = computeStandardDeviation(temperatures, avgTemp);

        //Outputs
        System.out.println("Assignment 4 Temperature project, James Joy");
        System.out.println("\nSorted temperatures (Fahrenheit, Celsius, Kelvin):");
        for (double temp : temperatures) {
            System.out.printf("%8.1f %8.1f %8.1f\n", temp, toCelsius(temp), toKelvin(temp));
        }

        System.out.println("\nAverage temperatures:");
        System.out.printf("Fahrenheit: %8.1f\nCelsius:    %8.1f\nKelvin:     %8.1f\n", avgTemp, toCelsius(avgTemp), toKelvin(avgTemp));

        System.out.println("\nHighest & Lowest temperatures:");
        System.out.printf("Max - Fahrenheit: %8.1f, Celsius: %8.1f, Kelvin: %8.1f\n", maxTemp, toCelsius(maxTemp), toKelvin(maxTemp));
        System.out.printf("Min - Fahrenheit: %8.1f, Celsius: %8.1f, Kelvin: %8.1f\n", minTemp, toCelsius(minTemp), toKelvin(minTemp));

        System.out.println("\nTemperature distribution:");
        countTemps(temperatures, avgTemp);

        System.out.printf("\nStandard deviation (Fahrenheit): %.1f\n", stdDev);

    }

}