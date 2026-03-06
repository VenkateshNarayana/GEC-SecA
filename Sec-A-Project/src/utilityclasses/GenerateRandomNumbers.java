package utilityclasses;

import java.util.Scanner;

public class GenerateRandomNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter minimum value: ");
        int min = sc.nextInt();

        System.out.print("Enter maximum value: ");
        int max = sc.nextInt();

        // Generate 10 random numbers in range
        System.out.println("\n=== RANDOM NUMBERS (" + min + " to " + max + ") ===");
        for (int i = 0; i < 10; i++) {
            int randomNum = generateRandom(min, max);
            System.out.println("Random #" + (i + 1) + ": " + randomNum);
        }

        sc.close();
    }

    // Method to generate random number in [min, max] inclusive
    public static int generateRandom(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
}
