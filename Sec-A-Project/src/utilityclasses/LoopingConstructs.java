package utilityclasses;

/*
Author :
Date   : 20-01-26
This is the demonstrate the looping constructs in Java
1. for loop (for each)
2. while loop 
3. do while loop
*/
import java.util.Scanner;

public class LoopingConstructs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int multiplier = 16, number1 = 2345, digit;

        // do while
        byte option;
        do {
            System.out.println("Menu Options");
            System.out.println("============");
            System.out.println("Option1. Multiplication Table");
            System.out.println("Option2. Print all digits of a Number");
            System.out.println("Option3. Exit");
            System.out.println("=======================================");
            System.out.println("");
            System.out.print("Enter the option:");
            option = sc.nextByte();
            switch (option) {
                case 1: {
                    // print the multiplication table of 16
                    System.out.printf("\nEnter the multiplier:");
                    multiplier = sc.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(multiplier + " * " + i + " = " + (i * multiplier));
                    }
                    break;
                }
                case 2:
                    // problem to print the digits using while
                    System.out.printf("\nEnter a Number:");
                    number1 = sc.nextInt();
                    while (number1 > 0) {
                        digit = number1 % 10;
                        System.out.println("Digit = " + digit);
                        // number1 = number1 / 10;
                        number1 /= 10;
                    }
                    break;
                case 3:
                    System.out.println("Thanks for using program!!!");
                    break;
                default:
                    System.out.println("Please enter a valid option(1-3)");
                    break;
            }
        } while (option != 3);
        System.out.println("Exited...loop");
    }
}
