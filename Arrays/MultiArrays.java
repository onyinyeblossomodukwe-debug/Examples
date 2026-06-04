package Arrays;

public class MultiArrays {
    

    public static void main(String[] args) {
        

        // Declare and initialize a 2D array of integers
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Accessing elements in the 2D array
        System.out.println("Elements at (0,0):" + matrix[0][0]);
        System.out.println("Element at (1,2): " + matrix[1][2]);
        System.out.println("Element at (2,1): " + matrix[2][1]);

        // Print the lengthof the outer array
        System.out.println("Length of outer array: " + matrix.length);

        // using forloop to iterate through the 2D array
        System.out.println();
        for(int i = 0; i < matrix.length; i++)
         for(int j = 0; j < matrix[i].length; j++) {
            System.out.print(matrix[i][j] + " ");
         }
         System.out.println();
         
        }


}
