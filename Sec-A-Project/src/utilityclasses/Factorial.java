package utilityclasses;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        int fact = 1, digit, sumFact = 0, number, tempNumber;
        Scanner sc = new Scanner(System.in);
        System.out.printf("\nEnter the number to check if its Strong:");
        number = sc.nextInt();
        tempNumber = number; // store the orginal number
        while (number > 0) {
            digit = number % 10;
            fact = 1;
            // calculate the factorial using for loop
            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }
            sumFact += fact;
            number /= 10;
        }
        if (sumFact == tempNumber) {
            System.out.println("It is STRONG NUMBER");
        } else {
            System.out.println("NOT A STRONG NUMBER");
        }

    }
}
