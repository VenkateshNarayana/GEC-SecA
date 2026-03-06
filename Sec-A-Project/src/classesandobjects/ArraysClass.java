package classesandobjects;

public class ArraysClass {
    public static void main(String[] args) {
        int[] arr1;
        int arr2[] = { 1, 2, 3, 4, 5 };
        arr1 = new int[] { 1, 2, 3, 4, 5 };
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println("\nArray Elements using toString method:");
        System.out.println(java.util.Arrays.toString(arr2));
    }
}
