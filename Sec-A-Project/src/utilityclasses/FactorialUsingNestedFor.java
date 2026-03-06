package utilityclasses;

import java.util.Scanner;

public class FactorialUsingNestedFor {
    public static void main(String[] args) {
        Scanner scObj = new Scanner(System.in);
        int number, i, j, factNum;
        System.out.print("Enter upto which number you want to print the factorial:");
        number = scObj.nextInt();
        // use the nested for loop
        for (i = 1; i <= number; i++) {
            for (j = 1, factNum = 1; j <= i; j++) {
                factNum *= j;
            }
            System.out.println("Factorial of " + i + " is " + factNum);
        }
        scObj.close();
    }
}
