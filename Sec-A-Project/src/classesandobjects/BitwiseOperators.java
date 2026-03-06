package classesandobjects;

/*
Author :
Date   : 20-01-26
THis program demonstrates the usage of bitwise operators
*/
public class BitwiseOperators {
    public static void main(String[] args) {
        int operand1 = 10, operand2 = 3;
        // bitwise and(&)/or(|)/XOR(^)/not(~)
        int result = operand1 & operand2;
        System.out.printf("Result AND of %d & %d is %d\n", operand1, operand2, result);
        result = operand1 | operand2;
        System.out.printf("Result OR of %d | %d is %d\n", operand1, operand2, result);
        result = operand1 ^ operand2;
        System.out.printf("Result XOR of %d ^ %d is %d\n", operand1, operand2, result);
        result = ~operand1;
        System.out.printf("Result of NOT of %d is %d", operand1, result);
    }
}
