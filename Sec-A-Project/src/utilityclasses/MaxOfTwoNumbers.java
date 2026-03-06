package utilityclasses;

/*
Author :
Date   : 20-01-26
This program will use conditional construct and relational operators
to find the maximum of 2 numbers

1. if 
2. if /else
3. if /else if/else
4. nested if
5. switch case
6. ternary operator(?:)
*/
public class MaxOfTwoNumbers {
    public static void main(String[] args) {
        short firstNumber = 24, secondNumber = 25;
        System.out.println("Number1=" + firstNumber + ", Number2=" + secondNumber);
        System.out.printf("Number1 = %d, Number2 = %d\n", firstNumber, secondNumber);
        // solution 1
        if (firstNumber >= secondNumber) {
            System.out.println("Greatest is 1st Number:" + firstNumber);
        } else {
            System.out.println("Greatest is 2nd Number:" + secondNumber);
        }
        // solution 2
        short maxOf2 = (firstNumber > secondNumber) ? firstNumber : secondNumber;
        System.out.println("Greatest is " + maxOf2);
    }
}
