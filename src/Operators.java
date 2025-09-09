import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println('a' + 'b');
        System.out.println("a" + "b");
        System.out.println((char)'a' + 3);

        System.out.println("a" + 1);
        // integer will be converted into integer that will call toString()

        System.out.println("Apoorv" + new ArrayList<>());
        System.out.println("Apoorv" + new Integer(56));

       // System.out.println(new Integer(56) + new ArrayList<>()); // This will not work since there is no String type data
        System.out.println(new Integer(56) + "" + new ArrayList<>()); //This will work
    }
}
