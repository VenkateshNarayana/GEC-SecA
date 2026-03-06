package utilityclasses;

/*
Author :
Date   : 20-01-26
Printing of numbers from 1 to 5 in words using SWITCH CASE
*/
public class PrintNumbersInWords {
    public static void main(String[] args) {
        int number = 2;
        switch (number) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            default:
                System.out.println("Invalid value");
        }

    }

}
