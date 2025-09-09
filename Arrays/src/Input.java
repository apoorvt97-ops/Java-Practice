import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Array of primitives
        int arr[] = new int[5];
        arr[0] = 23;
        arr[1] = 45;
        arr[2] = 96;
        arr[3] = 102;
        arr[4] = 445;
        // [23, 45, 96, 102....]
        System.out.println(arr[3]);

        // Input using for loops
//        for (int i = 0; i < 5; i++) {
//            arr[i] = in.nextInt();
//           // System.out.print(arr[i]); // or
//            System.out.println(Arrays.toString(arr));

        //}
//        for (int i = 0; i < 5; i++) {
//            System.out.print(arr[i] + " ");
                       //or
//          for(int num : arr){ // for every element in array, print the element
//            System.out.println(num + " "); // here num represents element of the array+++
//        }
        // System.out.println(arr[5]); // index out of bound error

        // Array of objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));

    }
}
