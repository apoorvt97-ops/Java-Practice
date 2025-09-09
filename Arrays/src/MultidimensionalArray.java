import java.util.Arrays;
import java.util.Scanner;

public class MultidimensionalArray {
    public static void main(String[] args) {
        /*
          1, 2, 3
          4, 5, 6
          7, 8, 9
         */
        Scanner in = new Scanner(System.in);
        //        int [][] arr = new int [3][];
//
//        int [][] arr2d = {
//                {4, 5, 6,}, // 0th index
//                {6, 7, }, // 1st index
//                {8, 9, 10, 11}, // 2nd index -> arr2d[2] = {8, 9, 10, 11}
//        };
        // input
        int arr[][] = new int[3][3];
        //System.out.println(arr.length); // no. of rows

        for (int rows = 0; rows < arr.length; rows++) {
            // for every indivisual row
            for (int col = 0; col < arr[rows].length; col++) {
                arr[rows][col] = in.nextInt();
            }
        }
        // Output
//        for (int rows = 0; rows < arr.length; rows++) {
//            // for every indivisual row
//            for (int col = 0; col < arr[rows].length; col++) {
//                System.out.print(arr[rows][col] + " ");
//            }
//            System.out.println();
//        }
//        for (int row = 0; row < arr.length; row++) {
//            System.out.println(Arrays.toString(arr[row]));
//        }
        // Enhanced for loop
        for (int[] a : arr) {
            System.out.println(Arrays.toString(a));
        }
    }
}