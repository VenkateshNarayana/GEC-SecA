package inheritance;

public final class MyUtility {
    // Method to generate random number in [min, max] inclusive
    public static int generateRandom(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }

    public static void isStrong(int number) {
        int fact = 1, digit, sumFact = 0, tempNumber;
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
            System.out.println("\n" + tempNumber + " is STRONG NUMBER");
        } else {
            System.out.println("\n" + tempNumber + " NOT A STRONG NUMBER");
        }
    }

    public static void maxOf3(long _1stNumber, long _2ndNumber, long _3rdNumber) {
        // 1st Solution - Nested if
        if (_1stNumber > _2ndNumber) {
            if (_1stNumber > _3rdNumber) {
                System.out.println("\nGreatest is 1st Number: " + _1stNumber);
            } else {
                System.out.println("\nGreatest is 3rd Number: " + _3rdNumber);
            }
        } else {
            if (_2ndNumber > _3rdNumber) {
                System.out.println("\nGreatest is 2nd Number: " + _2ndNumber);
            } else {
                System.out.println("\nGreatest is 3rd Number: " + _3rdNumber);
            }
        }
    }

    public static void factorial(int var1) {
        int fact = 1;
        for (int i = 1; i <= var1; i++) {
            fact = fact * i;
        }
        System.out.println("\nFactorial of " + var1 + " is " + fact);
    }
}
