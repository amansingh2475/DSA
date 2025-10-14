package Arrays.ClassArray;

public class CA08ArraysOfHashcode {
    public static void main(String[] args) {
        int intArr[][] = { { 10, 20, 15, 22, 35} };
        System.out.println("Integer Array Hashcode: " + intArr.hashCode());
        System.out.println("Integer Array Deep Hashcode: " + java.util.Arrays.deepHashCode(intArr));
    }
}
