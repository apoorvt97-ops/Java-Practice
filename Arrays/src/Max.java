public class Max {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 23, 5};
        System.out.println(maxRange(arr, 1,3) );
    }
    // task: Work on edge cases here , like array being null etc
    static int maxRange(int[] arr, int start, int end) {
        //EX edge case
        if(arr== null){
            return -1;
        }
        if (end>start){
            return -1;
        }

        int MaxVal = arr[start];
        for (int i = start; i <= end; i++) {
            if (arr[i] > MaxVal) {
                MaxVal = arr[i];//
            }
        }
        return MaxVal;
    }

    //Imagine that the arr is not empty
    static int max(int[] arr) {
        int MaxVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > MaxVal) {
                MaxVal = arr[i];//
            }
        }
        return MaxVal;
    }
}