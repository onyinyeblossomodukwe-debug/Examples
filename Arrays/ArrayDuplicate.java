package Arrays;

public class ArrayDuplicate {
    public static void main(String[] args) {
        
    
    // Duplicate elements in array
    int[] numbers = { 5, 3, 1, 15, 7, 2, 6, 3, 8, 1, 3, 5};
    // Print original array
    System.out.print("Original array: ");
    for (int number : numbers) {
        System.out.print(number + " ");
          }
          // Find and print duplicate elements in an array
          System.out.print("\nDuplicate elemnts: ");
          for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                 System.out.print(numbers[i] + " ");
                 break; // To avoid printing the same duplicate multiple times
                }
            }
          }
     }

}
