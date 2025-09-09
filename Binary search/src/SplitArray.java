public class SplitArray {
    //Q: "Split Array Largest Sum"
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(splitArray(arr, 6));
    }
    public static int splitArray(int[] nums, int m){
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length; i++) {
            start = Math.max(start, nums[i]); // This will contain the max value in array after the loop will end
            end += nums[i];
        }
        // binary search
        while(start < end){
            // try for mid as potential ans
            int mid = start + (end - start) / 2;

            // calculate how many pieces you can divide this in with this max sum
            int sum = 0;
            int pieces = 1;
            for(int num : nums){
                if (sum + num > mid){
                    // you cannot add this in subarray, make new one
                    // say you add this in new subarray, sum = num
                    sum = num;
                    pieces++;
                } else{
                    sum += num;
                }
                if(pieces > m){
                    start = mid + 1;
                }else{
                    mid = end;
                }
            }
        }
        return end; // start == end
    }

}
