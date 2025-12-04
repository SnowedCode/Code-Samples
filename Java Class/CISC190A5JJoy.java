/*
James Joy / jjoy001@student.sdccd.edu
CISC 190 / Scovil
Assignment 4
*/

import java.util.*;

public class CISC190A5JJoy {
    public static void main(String[] args) {
        List<Integer> numbers = initializeList();
        processInput(numbers);
        sortData(numbers);
        displayResults(numbers);
    }

    public static List<Integer> initializeList() {
        return new ArrayList<>();
    }

    public static void processInput(List<Integer> numbers) {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter a string of numbers (empty line to finish):");

        while (true) {
            String input = scnr.nextLine();
            if (input.isEmpty()) break;

            for (String s : input.split("\\s+")) {
                if (s.matches("\\d+")) {
                    numbers.add(Integer.parseInt(s));
                }
            }
        }
    }

    public static void sortData(List<Integer> numbers) {
        for (int i = 1; i < numbers.size(); i++) {
            int key = numbers.get(i);
            int j = i - 1;


            while (j >= 0 && numbers.get(j) > key) {
                numbers.set(j + 1, numbers.get(j));
                j--;
            }
        }
    }


    public static void displayResults(List<Integer> numbers) {
        System.out.println("\nJames Joy CISC 190 - Assignment 5\n");

        if (numbers.isEmpty()) {
            System.out.println("No valid integers were input. Cannot compute results.");
            return;
        }

        System.out.println("Number of integers input: " + numbers.size());

        System.out.println("Sorted values:");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.printf("%4d ", numbers.get(i));
            if ((i + 1) % 10 == 0) System.out.println();
        }

        System.out.println("\nLowest value: " + numbers.get(0));
        System.out.println("Highest value: " + numbers.get(numbers.size() - 1));
        System.out.printf("Average: %.2f%n", calculateAverage(numbers));
        System.out.println("Mode: " + computeMode(numbers));
    }

    public static double calculateAverage(List<Integer> numbers) {
        return numbers.stream().mapToDouble(Integer::doubleValue).average().orElse(0.0);
    }

    public static int computeMode(List<Integer> numbers) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : numbers) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        return Collections.max(frequencyMap.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}