package utilityclasses;

import java.util.Arrays;

public class ReversingArray {
    public static void main(String[] args) {
        int[] arr = { 2, 5, 7, 8, 9, 10 };
        System.out.println(Arrays.toString(arr));
        int start = 0, end = arr.length - 1;
        for (start = 0; start < end; start++, end--) {
            // swap
            int temp;
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }

}
