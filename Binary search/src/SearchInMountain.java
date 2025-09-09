public class SearchInMountain {
    public static void main(String[] args) {

}
    int search (int[] arr, int target){
        int peak = peakIndexInMountainArray(arr);
        int firstTry = orderAgnostic(arr, target, 0, peak);

        if(firstTry != -1){
            return firstTry;
        }
        // try to search in the second half
        return orderAgnostic(arr, target, peak+1, arr.length -1);
    }

    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length -1;

        while(start > end){
            int mid = start + (end - start) / 2;
            if(arr[mid] > arr[mid + 1]){
                // you are in dec part of array
                // this may be the ans but look at the mid
                // this is why end != mid -1
                end = mid;
            } else{
                // you are in asc part of arr
                start = mid +1; // because we know that mid +1 element > mid element

            }

        }
        // in the end, start == end and pointing towards the largest element cz of 2 above checks
        // start and end are always trying to find the max element in the above to checks
        // hence when they are pointing towards just one element, that is the max one because that is what the checks say
        // more elaboration : at every point of time for start amd end, they have the best possible ans till that time
        // if we are saying that only one item is remaining hence cuz of above line that is the best possible ans
        return start; // or return end as both are equal
    }
    static int orderAgnostic(int[] arr, int target, int start, int end) {

        // find whether the array is sorted in Asending or descending
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            // find the middle element
            //  int mid = (start + end) / 2; //might be possible that (start + end) exceeds the range of int in java
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (isAsc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else{
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
