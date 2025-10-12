package Arrays.ClassArray;

public class CA16TraversalSublist {
    public static void main(String[] args) {
        int intArr[] = { 30, 20, 15, 22, 35 };
        //System.out.println("Integer Array: "+Arrays.split(intArr, 1, 3));
        // To sort the array using normal sort
        java.util.Arrays.sort(intArr, 1, 3);
        System.out.println("Integer Array: "+java.util.Arrays.toString(intArr));
    }
}