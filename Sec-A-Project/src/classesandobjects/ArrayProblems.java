package classesandobjects;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayProblems {
    public static void main(String[] args) {
        Scanner scObj = new Scanner(System.in);
        System.out.print("Enter the no of rotaions:");
        int k = scObj.nextInt();

        int[] arr = { 2, 5, 7, 8, 9, 10 };
        int i;
        System.out.println(Arrays.toString(arr));

        for (int j = k; j > 0; j--) {
            // rotate 1
            int temp = arr[0];
            for (i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[i] = temp;// last element to be replaced
            System.out.println(Arrays.toString(arr));
        }
        // solution 2
        // copying the array
        int tempArr[] = new int[arr.length * 2];
        System.out.print("Length of temp:" + tempArr.length);
        for (i = 0; i < tempArr.length;) {
            for (int j = 0; j < arr.length; j++) {
                tempArr[i++] = arr[j];
                // System.out.println(arr[j]);
            }
        }
        System.out.println(Arrays.toString(tempArr));
    }
}
