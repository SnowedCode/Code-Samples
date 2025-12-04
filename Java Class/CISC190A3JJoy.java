/*
James Joy / jjoy001@student.sdccd.edu
CISC 190 / Scovil
Assignment 3
*/
import java.util.Scanner;

public class CISC190A3JJoy {


    public static double f2cConverter(double inputTemp){
        return (inputTemp - 32.0) * (5.0 / 9.0);
    }
    public static double f2kConverter(double inputTemp){
        return (inputTemp - 32.0) * (5.0 / 9.0) + 273.15;
    }
    public static double k2fConverter(double inputTemp){
        return (inputTemp - 273.15) * (9.0 / 5.0) + 32;
    }


    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        double[] inputTemps = new double[3];

        System.out.println("Please enter 3 Temperatures in Fahrenheit.");
        inputTemps[0] = scnr.nextDouble();
        inputTemps[1] = scnr.nextDouble();
        inputTemps[2] = scnr.nextDouble();

        for(double inputFahrenheit : inputTemps){
            double tempCelsius = f2cConverter(inputFahrenheit);
            double tempKelvin = f2kConverter(inputFahrenheit);
            double calcFahrenheit = k2fConverter(tempKelvin);

            System.out.printf("%.2f F %.2f C %.2f K %.2f F\n", inputFahrenheit, tempCelsius, tempKelvin, calcFahrenheit);
        }
    }

}
//Written on IntelliJ
/*
import java.util.Scanner;
import java.util.ArrayList;

public class LabProgram {
   static int recursions = 0;   // Count recursive calls
   static int comparisons = 0;  // Count comparisons

   // Read and return an ArrayList of integers.
   private static ArrayList<Integer> readNums(Scanner scnr) {
      int size = scnr.nextInt();
      ArrayList<Integer> nums = new ArrayList<Integer>();
      for (int i = 0; i < size; ++i) {
         nums.add(scnr.nextInt());
      }
      return nums;
   }

   static public int binarySearch(int target, ArrayList<Integer> integers, int lower, int upper) {
      if (lower > upper) {
         return -1; // Not found
      }

      recursions++;  // Count each recursive call
      int mid = (lower + upper) / 2;

      comparisons++; // Increment every time we compare target with an element

      if (integers.get(mid) == target) {
         return mid; // Target found
      }
      else if (integers.get(mid) < target) {
         return binarySearch(target, integers, mid + 1, upper);
      }
      else {
         return binarySearch(target, integers, lower, mid - 1);
      }
   }

   public static void main(String [] args) {
      Scanner scnr = new Scanner(System.in);
      ArrayList<Integer> integers = readNums(scnr); // Read input list

      int target = scnr.nextInt(); // Read target value

      int index = binarySearch(target, integers, 0, integers.size() - 1);

      // Output results
      System.out.printf("index: %d, recursions: %d, comparisons: %d\n", index, recursions, comparisons);
   }
}
*/