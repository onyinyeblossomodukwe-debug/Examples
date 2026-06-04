package java_expressions;

public class MaxMin{

    public static void main(String[] args) {
        // Declare and initialize an array of integers
        int[] numbers = {5, 3, 8, 12, 15, 24, 2, 6};

        // Initialize max and min variables
        int max = numbers[0];
        int min = numbers[0];

        // Iterate through the array to find max and min 
        for(int number : numbers) {
            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }
        }


        // Print the results
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value:" + min);
///////////////////////////////////////////////////////////////////////////////////////////////////////
        int[] nums = {5, 3, 8, 1, 15, 7, 2, 6};
        

        // Copy array using System.arraycopy
        int[] copiedArray = new int[nums.length];
        System.arraycopy(nums, 0, copiedArray, 0, nums.length);
        // Print the copied array
        System.out.print("Copied array: ");
        for (int num : copiedArray) {
            System.out.print(num + " ");
        }


        // Using arrays.copyOf
        int[] copiedArray2 = java.util.Arrays.copyOf(nums, nums.length);
        // Print the copied array
        System.out.print("\nCopied array using  Array.copyOf: ");
        for (int num : copiedArray2) {
            System.out.print(num + " ");
        }
    }
    
}
