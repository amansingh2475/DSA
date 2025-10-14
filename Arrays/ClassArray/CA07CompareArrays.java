package Arrays.ClassArray;

import java.util.Arrays;
public class CA07CompareArrays {
    public static void main(String[] args) {
        int intArr1[][] = { { 10, 20, 15, 22, 35} }; 
        int intArr2[][] = { { 10, 15, 22} };
        int intArr3[][] = { { 10, 20, 15, 22, 35} };
        System.out.println("Integer Arrays on Comparison: " + Arrays.deepEquals(intArr1, intArr2));
        System.out.println("Integer Arrays on Comparison: " + Arrays.deepEquals(intArr1, intArr3));
    }
}
