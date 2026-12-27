/**
 * ReverseArray.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        24.11.2026
 */

public class ReverseArray {

    public static void reverseArray(int[] arr, int left, int right) {

        // Step 1: Base case - nothing left to swap.
        if (left >= right) {
            return;
        }

        // Step 2: Store the value at the left index in a temporary variable.
        int temp = arr[left];

        // Step 3: Move the value at the right index to the left index.
        arr[left] = arr[right];

        // Step 4: Put the temporary value at the right index.
        arr[right] = temp;

        // Step 5: Recursive call (left forward, right backward).
        reverseArray(arr, left + 1, right - 1);
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println();
        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}

/*
 * Measurement        Complexity    Explanation
 * Time complexity    O(n)          Each call does one swap (O(1)) and moves both indexes one
 *                                  step closer, so there are about n/2 recursive calls.
 *                                  n/2 * O(1) = O(n).
 * (Space complexity  O(n)          Because of the recursion call stack - about n/2 frames.
 *                                  No extra array is used.)
 */
