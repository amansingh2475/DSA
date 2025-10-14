package Arrays.ClassArray;

import java.util.Arrays;

public class CA09InsertiontoArrays {
    public static void main(String[] args) {
        int intArr[] = { 10, 20, 15, 22, 35};
        int intKey= 22;
        Arrays.fill(intArr, intKey);
        // To fill the arrays
        System.out.println("Integer Array after Insertion: " + Arrays.toString(intArr));
    }
}
