package Arrays;

public class ArrayReverse {
    

    public static void main(String[] args) {
        // Reverse an array of integers
        int[] numbers = {5, 3, 8, 1, 15, 7, 2, 6};


        // Print original copy
        System.out.print("Original array:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }


        // Reverse the array
        int[] reversedArray = new int[numbers.length];
        for (int i=0; i < numbers.length; i++) {
        reversedArray[i] = numbers[numbers.length - 1 -i];
        }


        // Print revered array
        System.out.print("\nReversed array: ");
        for (int number : reversedArray) {
             System.out.print(number + " ");
              }
          }
      }