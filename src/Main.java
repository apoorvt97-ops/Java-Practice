import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 3, 4, 1, 2};
        insertion(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void insertion(int[] arr){
        for (int i = 0; i < arr.length -1 ; i++) {
            for (int j = i + 1; j > 0 ; j--) {
                if(arr[j] < arr[j -1]){
                    swap(arr, j, j -1);
                } else{
                    break;
                }
            }
        }
    }

    static void selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            int max = getMaxIndex(arr, 0, last);
            swap(arr, max,last);
        }
    }

    static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

     static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;

        for (int i = start; i < end; i++) {
            if(arr[max] < arr[i]){
                max = i;
            }
        }
        return max;
    }


    static void bubble(int[] arr){
        boolean swapped;
        swapped = false;
        // run the steps n-1 times
        for (int i = 0; i < arr.length; i++) {
            // for each step, max item will come at the last respective index
            for (int j = 1; j < arr.length - 1; j++) {
                // swap if the item is smaller than the prev item
                if (arr[j] < arr[j -1]){
                    //swap
                    int temp = arr[j];
                    arr[j -1] = arr[j];
                    arr[j -1] = temp;
                    swapped = true;
                }
            }
            // if you did not swap for the particular value of i, it means the array is sorted hence stop the prog.
            if(!swapped){
                break;
            }
        }
    }
}