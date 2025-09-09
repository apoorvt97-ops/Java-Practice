public class Main {
    public static void main(String[] args) {
        //Q: Store a roll number
        int R = 19;
        //Q: Store a name
        String N = "Apoorv";

        // Syntax
        // datatype[] Variable_name = new Datatype[Size];
        // Strore 5 roll nos

//        int[] rnos = new int[5];
//        // or directly
//        int[] rnos = {23, 45, 35, 44};

        int[] rnos; // Declaration of array. rnos is getting defined in the stack;
        rnos = new int[5]; // Initialisation: actually here object is being created in the heap
    }
}