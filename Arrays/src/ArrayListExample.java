import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        {
            Scanner in = new Scanner(System.in);
            //syntax
            ArrayList<Integer> list = new ArrayList<>(10);
//        list.add(66);
//        list.add(99);
//        list.add(90);
//        list.add(88);
//        list.add(23);
//        list.add(44);

//        System.out.println(list);
//        list.set(0,18); // To change the value of the array
//
//        list.remove(2); // To remove the element from the index
//        System.out.println(list);

            // input

            for (int i = 0; i < 5; i++) {
                list.add(in.nextInt());
            }
            // Get item at any index
            for (int i = 0; i < 5; i++) {
                System.out.println(list.get(i)); // pass index here, list[index] syntax will not work here
            }

        }
    }
}