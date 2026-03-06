package utilityclasses;

/*
Author :
Date   : 20-01-26
This program will print the Grade based on the average score obtained for 3 subject

100-90 - O
80-90  - E
70-80  - A
60-70  - B
50-60  - C
40-50  - D
0-40   - F
*/
public class PrintGrade {
    public static void main(String[] args) {
        float sub1Marks = 45.7f, sub2Marks = 67.8f, sub3Marks = 99.5f;
        float avgMarks = (sub1Marks + sub2Marks + sub3Marks) / 3;
        int myMarks = (int) avgMarks / 10;
        System.out.printf("The Grade obtained is(Avg=%.2f):", avgMarks);
        switch (myMarks) {
            case 9, 10:
                System.out.println("O");
                break;
            case 8:
                System.out.println("E");
                break;
            case 7:
                System.out.println("A");
                break;
            case 6:
                System.out.println("B");
                break;
            case 5:
                System.out.println("C");
                break;
            case 4:
                System.out.println("D");
                break;
            default:
                System.out.println("F");
                break;
        }

    }

}
