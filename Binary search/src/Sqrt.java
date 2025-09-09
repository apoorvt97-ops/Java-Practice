public class Sqrt {
    class Solution {
        public int mySqrt(int x) {
            if(x == 0 || x == 1){
                return x;
            }

            int start = 0;
            int end = x/2;
            int ans = 0;

            while(start <= end){
                int mid = start + (end - start)/2;

                if(mid*mid == x){
                    return mid;
                }

                if(mid*mid < x){
                    start = mid +1;
                    ans = mid;
                }
                else{

                    end = mid-1;
                }
            }
            return ans;
        }
        public void main(String[] args){
            Solution sol = new Solution();
            int x = 10;
            System.out.println(sol.mySqrt(x));
        }
    }
}

