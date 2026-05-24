package app;

import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[] numbers = new int[10];

        Random random = new Random();

        System.out.println("Original array:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100);
        }

        System.out.println(Arrays.toString(numbers));

        ArrayUtils.mergeSort(numbers);

        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(numbers));

        int target = numbers[4];

        int result = ArrayUtils.binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Element " + target +
                    " found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}