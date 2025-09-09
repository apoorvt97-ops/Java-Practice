public class Practice {
    public static void main(String[] args) {
        int[] arr = {1, 33, 43, 34,55};
        System.out.println(max(arr));
    }
    static int max(int[] arr) {
        int MaxVal = arr[0];
        for (int i = 1; i <= arr.length-1; i++) {
            if (arr[i] > MaxVal) {
                MaxVal = arr[i];
            }

        }
        return MaxVal;
    }
}
