import java.util.Arrays;

public class PassinginFunctions {
    public static void main(String[] args) {
     int[] arr = {1,4,5,12};
        System.out.println(Arrays.toString(arr));
        Change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void Change(int[] arr ){
      arr[0] = 99;
    }
}
