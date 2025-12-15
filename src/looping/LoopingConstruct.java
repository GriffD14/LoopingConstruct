package looping;

import java.util.Scanner;

public class LoopingConstruct {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double total = 0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;

        int count = 0;

        System.out.println("Enter 5 floating-point values:");

        while (count < 5) {
            System.out.print("Value " + (count + 1) + ": ");
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                total += value;

                if (value > max) max = value;
                if (value < min) min = value;

                count++;
            } else {
                System.out.println("Please enter a floating-point value.");
                scanner.next();
            }
        }

        double average = total / 5;
        double interest = total * 0.20;

        System.out.println("\nResults:");
        System.out.printf("Total: %.2f%n", total);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Maximum: %.2f%n", max);
        System.out.printf("Minimum: %.2f%n", min);
        System.out.printf("Interest (20%%): %.2f%n", interest);

        scanner.close();
    }
}